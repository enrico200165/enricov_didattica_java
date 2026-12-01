# 008 - Interfacce: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Un'interfaccia non si può istanziare: i suoi metodi astratti non hanno codice.  
2. La compilazione fallisce, a meno che la classe sia dichiarata `abstract`.  
3. Non hanno dati né codice in comune: condividono solo una capacità.  
4. No: il tipo statico `Ridimensionabile` non dichiara `area()`. L'oggetto la possiede, ma serve un riferimento di tipo `Cerchio` o `Forma`.  
5. Offrono un comportamento comune basato sui metodi astratti e permettono di aggiungere metodi a un'interfaccia senza rompere le classi esistenti.  
6. Implementare `Comparable` con un `compareTo` coerente.  
7. `Comparable` è l'ordine naturale definito dal tipo stesso; `Comparator` è un criterio esterno, e se ne possono avere diversi.  
8. Quando le classi sono strettamente imparentate e condividono attributi e codice.  

## E008.1 e E008.3

In un progetto si aggiunge `Quadrato.java` ai file della lezione. Qui i tipi necessari sono annidati in un solo file.

```java
// File: EsercizioQuadrato.java
import java.util.Arrays;

public class EsercizioQuadrato {
    interface Forma extends Comparable<Forma> {
        double area();

        default String descrizione() {
            return getClass().getSimpleName() + " " + area();
        }

        @Override
        default int compareTo(Forma altra) {
            return Double.compare(area(), altra.area());
        }
    }

    interface Ridimensionabile {
        void scala(double fattore);
    }

    static class Quadrato implements Forma, Ridimensionabile {
        private double lato;

        Quadrato(double lato) {
            this.lato = lato;
        }

        @Override
        public double area() {
            return lato * lato;
        }

        @Override
        public void scala(double fattore) {
            lato *= fattore;
        }
    }

    static class Cerchio implements Forma {
        private final double raggio;

        Cerchio(double raggio) {
            this.raggio = raggio;
        }

        @Override
        public double area() {
            return Math.PI * raggio * raggio;
        }

        @Override
        public String descrizione() {
            return Forma.super.descrizione() + " (raggio " + raggio + ")";
        }
    }

    public static void main(String[] args) {
        Forma[] forme = {new Quadrato(3), new Cerchio(1), new Quadrato(1)};
        Arrays.sort(forme);
        for (Forma f : forme) {
            System.out.println(f.descrizione());
        }
    }
}
```

Per `Cerchio` viene eseguita la sua versione di `descrizione()`; `Forma.super.descrizione()` riusa quella `default`.

## E008.2

```java
// File: EsercizioTriangolo.java
public class EsercizioTriangolo {
    interface Forma {
        double area();

        double perimetro();
    }

    static class Triangolo implements Forma {
        private final double a;
        private final double b;
        private final double c;

        Triangolo(double a, double b, double c) {
            if (a <= 0 || b <= 0 || c <= 0 || a + b <= c || a + c <= b || b + c <= a) {
                throw new IllegalArgumentException("lati non validi");
            }
            this.a = a;
            this.b = b;
            this.c = c;
        }

        @Override
        public double perimetro() {
            return a + b + c;
        }

        @Override
        public double area() {
            double p = perimetro() / 2;
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }
    }

    public static void main(String[] args) {
        System.out.println(new Triangolo(3, 4, 5).area());   // 6.0
    }
}
```

## E008.4

```java
// File: EsercizioPagabile.java
public class EsercizioPagabile {
    interface Pagabile {
        double importo();
    }

    static class Fattura implements Pagabile {
        private final double imponibile;

        Fattura(double imponibile) {
            this.imponibile = imponibile;
        }

        @Override
        public double importo() {
            return imponibile * 1.22;
        }
    }

    static class Stipendio implements Pagabile {
        private final double netto;

        Stipendio(double netto) {
            this.netto = netto;
        }

        @Override
        public double importo() {
            return netto;
        }
    }

    static double totale(Pagabile[] voci) {
        double somma = 0;
        for (Pagabile v : voci) {
            somma += v.importo();
        }
        return somma;
    }

    public static void main(String[] args) {
        System.out.println(totale(new Pagabile[] {new Fattura(100), new Stipendio(1500)}));
    }
}
```

## E008.5

```java
// File: EsercizioLibri.java
import java.util.Arrays;

public class EsercizioLibri {
    static class Libro implements Comparable<Libro> {
        private final String titolo;

        Libro(String titolo) {
            this.titolo = titolo;
        }

        @Override
        public int compareTo(Libro altro) {
            return titolo.compareToIgnoreCase(altro.titolo);
        }

        @Override
        public String toString() {
            return titolo;
        }
    }

    public static void main(String[] args) {
        Libro[] libri = {new Libro("Zanna Bianca"), new Libro("emma"), new Libro("Iliade")};
        Arrays.sort(libri);
        System.out.println(Arrays.toString(libri));   // [emma, Iliade, Zanna Bianca]
    }
}
```

## E008.6

Funziona perché `Comparator` è un'interfaccia funzionale: ha un solo metodo astratto, `compare`, e la lambda ne è l'implementazione. `Arrays.sort` con due argomenti usa il comparatore ricevuto al posto di `compareTo`.

## E008.7

```java
// File: EsercizioClassifica.java
import java.util.Arrays;
import java.util.Comparator;

public class EsercizioClassifica {
    static class Alunno {
        final String nome;
        final double media;

        Alunno(String nome, double media) {
            this.nome = nome;
            this.media = media;
        }

        @Override
        public String toString() {
            return nome + " " + media;
        }
    }

    static class Classifica implements Comparator<Alunno> {
        @Override
        public int compare(Alunno a, Alunno b) {
            int perMedia = Double.compare(b.media, a.media);   // invertiti: decrescente
            return perMedia != 0 ? perMedia : a.nome.compareTo(b.nome);
        }
    }

    public static void main(String[] args) {
        Alunno[] v = {new Alunno("Sara", 7), new Alunno("Luca", 8), new Alunno("Anna", 7)};
        Arrays.sort(v, new Classifica());
        System.out.println(Arrays.toString(v));   // [Luca 8.0, Anna 7.0, Sara 7.0]
    }
}
```

## E008.8

```java
// File: EsercizioNotifiche.java
public class EsercizioNotifiche {
    interface Notificatore {
        void invia(String messaggio);
    }

    static class Email implements Notificatore {
        @Override
        public void invia(String messaggio) {
            System.out.println("[e-mail] " + messaggio);
        }
    }

    static class Sms implements Notificatore {
        @Override
        public void invia(String messaggio) {
            System.out.println("[SMS] " + messaggio);
        }
    }

    static class Registro {
        private final Notificatore notificatore;

        Registro(Notificatore notificatore) {
            this.notificatore = notificatore;
        }

        void inserisci(String alunno, int voto) {
            if (voto < 6) {
                notificatore.invia(alunno + ": insufficienza (" + voto + ")");
            }
        }
    }

    public static void main(String[] args) {
        Registro r = new Registro(new Email());
        r.inserisci("Anna", 8);
        r.inserisci("Luca", 4);
        new Registro(new Sms()).inserisci("Sara", 5);
    }
}
```

Per le prove si può passare a `Registro` un notificatore che si limita a memorizzare i messaggi, così da controllare che cosa sarebbe stato inviato senza inviare nulla. `Registro` non cambia.
