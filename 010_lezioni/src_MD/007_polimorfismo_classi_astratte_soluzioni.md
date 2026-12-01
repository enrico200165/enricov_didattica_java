# 007 - Polimorfismo e classi astratte: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Statico `Persona`, dinamico `Studente`.  
2. Il tipo statico decide che cosa compila; il tipo dinamico decide quale implementazione viene eseguita.  
3. La chiamata a un metodo di istanza è risolta in esecuzione partendo dalla classe dell'oggetto.  
4. Quando l'oggetto non è compatibile con il tipo richiesto.  
5. `false`.  
6. Attributi, metodi `static` e `private`. Anche la scelta tra overload avviene in compilazione.  
7. La classe astratta non si può istanziare e può avere metodi senza corpo.  
8. Per inizializzare la parte comune degli oggetti delle sottoclassi, che lo chiamano con `super(...)`.  

## E007.1

Output: `ciao da Derivata`, `true`, `false`. `saluta` è ereditato, ma la chiamata a `chi()` al suo interno è risolta sull'oggetto reale.

## E007.2

```java
// File: EsercizioArrayPersone.java
public class EsercizioArrayPersone {
    static class Persona {
        private final String nome;

        Persona(String nome) {
            this.nome = nome;
        }

        String descrivi() {
            return "Nome: " + nome;
        }
    }

    static class Studente extends Persona {
        private final double media;

        Studente(String nome, double media) {
            super(nome);
            this.media = media;
        }

        @Override
        String descrivi() {
            return super.descrivi() + ", media: " + media;
        }

        boolean isPromosso() {
            return media >= 6;
        }
    }

    public static void main(String[] args) {
        Persona[] elenco = {
            new Persona("Mario"), new Studente("Anna", 7.5), new Studente("Luca", 5.2)
        };
        for (Persona p : elenco) {
            System.out.println(p.descrivi());
            if (p instanceof Studente s) {
                System.out.println("Promosso: " + s.isPromosso());
            }
        }
    }
}
```

Qui `instanceof` è ragionevole perché la promozione ha senso solo per gli studenti.

## E007.3 e E007.5

```java
// File: EsercizioFigure.java
public class EsercizioFigure {
    abstract static class Figura {
        abstract double area();

        String descrivi() {
            return getClass().getSimpleName() + " " + area();
        }
    }

    static class Quadrato extends Figura {
        private final double lato;

        Quadrato(double lato) {
            this.lato = lato;
        }

        @Override
        double area() {
            return lato * lato;
        }
    }

    static class TriangoloRettangolo extends Figura {
        private final double cateto1;
        private final double cateto2;

        TriangoloRettangolo(double cateto1, double cateto2) {
            this.cateto1 = cateto1;
            this.cateto2 = cateto2;
        }

        @Override
        double area() {
            return cateto1 * cateto2 / 2;
        }
    }

    /** Restituisce null se l'array è vuoto. */
    static Figura massima(Figura[] figure) {
        Figura migliore = null;
        for (Figura f : figure) {
            if (migliore == null || f.area() > migliore.area()) {
                migliore = f;
            }
        }
        return migliore;
    }

    public static void main(String[] args) {
        Figura[] figure = {new Quadrato(2), new TriangoloRettangolo(3, 4)};
        System.out.println(massima(figure).descrivi());   // TriangoloRettangolo 6.0
        System.out.println(massima(new Figura[0]));       // null
    }
}
```

## E007.4

```java
// File: EsercizioStipendi.java
public class EsercizioStipendi {
    abstract static class Dipendente {
        abstract double stipendio();
    }

    static class Fisso extends Dipendente {
        private final double mensile;

        Fisso(double mensile) {
            this.mensile = mensile;
        }

        @Override
        double stipendio() {
            return mensile;
        }
    }

    static class AOre extends Dipendente {
        private final int ore;
        private final double paga;

        AOre(int ore, double paga) {
            this.ore = ore;
            this.paga = paga;
        }

        @Override
        double stipendio() {
            return ore * paga;
        }
    }

    static double totale(Dipendente[] tutti) {
        double somma = 0;
        for (Dipendente d : tutti) {
            somma += d.stipendio();
        }
        return somma;
    }

    public static void main(String[] args) {
        System.out.println(totale(new Dipendente[] {new Fisso(1500), new AOre(80, 10)}));
    }
}
```

## E007.6

```java
// File: EsercizioSpedizioni.java
public class EsercizioSpedizioni {
    abstract static class Spedizione {
        abstract double costo(double chili);
    }

    static class Standard extends Spedizione {
        @Override
        double costo(double chili) {
            return 5 + chili;
        }
    }

    static class Espressa extends Spedizione {
        @Override
        double costo(double chili) {
            return 10 + 2 * chili;
        }
    }

    static class RitiroInSede extends Spedizione {
        @Override
        double costo(double chili) {
            return 0;
        }
    }

    public static void main(String[] args) {
        Spedizione[] opzioni = {new Standard(), new Espressa(), new RitiroInSede()};
        for (Spedizione s : opzioni) {
            System.out.println(s.getClass().getSimpleName() + ": " + s.costo(3));
        }
    }
}
```

Le tariffe sono inventate per l'esercizio. Un nuovo tipo di spedizione richiede solo una nuova classe.

## E007.7

```java
// File: EsercizioDocumenti.java
public class EsercizioDocumenti {
    abstract static class Documento {
        final void stampa() {
            System.out.println("=== ISTITUTO ===");
            System.out.println(corpo());
            System.out.println(piePagina());
        }

        protected abstract String corpo();

        protected String piePagina() {
            return "--- fine documento ---";
        }
    }

    static class Avviso extends Documento {
        @Override
        protected String corpo() {
            return "Domani l'ingresso è alle 9.";
        }
    }

    static class Lettera extends Documento {
        @Override
        protected String corpo() {
            return "Gentile famiglia, ...";
        }

        @Override
        protected String piePagina() {
            return "La segreteria";
        }
    }

    public static void main(String[] args) {
        new Avviso().stampa();
        new Lettera().stampa();
    }
}
```

## E007.8

```java
// File: EsercizioConteggio.java
public class EsercizioConteggio {
    abstract static class Forma {
    }

    static class Cerchio extends Forma {
    }

    static class Quadrato extends Forma {
    }

    static int quante(Forma[] forme, Class<?> tipo) {
        int totale = 0;
        for (Forma f : forme) {
            if (f.getClass() == tipo) {
                totale++;
            }
        }
        return totale;
    }

    public static void main(String[] args) {
        Forma[] forme = {new Cerchio(), new Quadrato(), new Cerchio()};
        System.out.println(quante(forme, Cerchio.class));    // 2
        System.out.println(quante(forme, Quadrato.class));   // 1
    }
}
```

Contare i tipi è un'operazione che riguarda la classe stessa, quindi un controllo sul tipo è accettabile. `Class<?>` rappresenta una classe qualsiasi: il metodo funziona anche con forme aggiunte in seguito. Una catena di `instanceof` con un contatore per tipo andrebbe invece modificata a ogni nuova forma.
