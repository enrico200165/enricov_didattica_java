# 004 - Classi, oggetti, costruttori e riferimenti: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

Per tenere ogni soluzione in un solo file, le classi di supporto sono **annidate** e dichiarate `static`. In un progetto ognuna starebbe nel proprio file.

## Risposte alle domande di verifica

1. La classe descrive un tipo; l'oggetto è un'istanza concreta, con un proprio stato.  
2. Solo se nella classe non è dichiarato alcun costruttore.  
3. `this.attributo` indica l'attributo dell'oggetto corrente; `this(...)` chiama un altro costruttore della stessa classe.  
4. Nessuno: crea un array con dieci riferimenti `null`.  
5. Un solo oggetto, con due riferimenti.  
6. Il riferimento non indica alcun oggetto.  
7. Assegna un nuovo oggetto alla propria copia del riferimento.  
8. Gli attributi hanno un valore iniziale automatico; le variabili locali vanno inizializzate prima di leggerle.  

## E004.1

```java
// File: EsercizioPersona.java
public class EsercizioPersona {
    static class Persona {
        String nome;
        int eta;

        Persona(String nome, int eta) {
            this.nome = nome;
            this.eta = eta;
        }

        @Override
        public String toString() {
            return nome + " (" + eta + " anni)";
        }
    }

    public static void main(String[] args) {
        System.out.println(new Persona("Mario", 45));
        System.out.println(new Persona("Anna", 16));
    }
}
```

## E004.2 e E004.3

```java
// File: EsercizioRettangolo.java
public class EsercizioRettangolo {
    static class Rettangolo {
        double base;
        double altezza;

        Rettangolo(double base, double altezza) {
            if (base <= 0 || altezza <= 0) {
                throw new IllegalArgumentException("misure non positive");
            }
            this.base = base;
            this.altezza = altezza;
        }

        Rettangolo(double lato) {
            this(lato, lato);
        }

        double area() {
            return base * altezza;
        }

        double perimetro() {
            return 2 * (base + altezza);
        }
    }

    public static void main(String[] args) {
        Rettangolo r = new Rettangolo(3, 4);
        Rettangolo q = new Rettangolo(5);
        System.out.println(r.area() + " " + r.perimetro());   // 12.0 14.0
        System.out.println(q.area() + " " + q.perimetro());   // 25.0 20.0
    }
}
```

## E004.4

```java
// File: EsercizioLampadina.java
public class EsercizioLampadina {
    static class Lampadina {
        final int massimoAccensioni;
        int accensioni;
        boolean accesa;
        boolean rotta;

        Lampadina(int massimoAccensioni) {
            if (massimoAccensioni < 0) {
                throw new IllegalArgumentException("massimo negativo");
            }
            this.massimoAccensioni = massimoAccensioni;
        }

        void click() {
            if (rotta) {
                return;
            }
            if (accesa) {
                accesa = false;
            } else if (accensioni == massimoAccensioni) {
                rotta = true;
            } else {
                accensioni++;
                accesa = true;
            }
        }

        String stato() {
            if (rotta) {
                return "rotta";
            }
            return accesa ? "accesa" : "spenta";
        }
    }

    public static void main(String[] args) {
        Lampadina l = new Lampadina(2);
        for (int i = 0; i < 6; i++) {
            l.click();
            System.out.println(l.stato());
        }
    }
}
```

L'attributo `final` può essere assegnato una sola volta, nel costruttore.

## E004.5

```java
// File: EsercizioPunto.java
public class EsercizioPunto {
    static class Punto {
        final double x;
        final double y;

        Punto(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double distanzaDa(Punto altro) {
            double dx = x - altro.x;
            double dy = y - altro.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        Punto spostato(double dx, double dy) {
            return new Punto(x + dx, y + dy);
        }

        @Override
        public String toString() {
            return "(" + x + ", " + y + ")";
        }
    }

    public static void main(String[] args) {
        Punto origine = new Punto(0, 0);
        Punto p = origine.spostato(3, 4);
        System.out.println(p);                       // (3.0, 4.0)
        System.out.println(origine);                 // (0.0, 0.0)
        System.out.println(origine.distanzaDa(p));   // 5.0
    }
}
```

## E004.6

```java
// File: EsercizioCarrello.java
public class EsercizioCarrello {
    static class Prodotto {
        String nome;
        double prezzo;
        int quantita;

        Prodotto(String nome, double prezzo, int quantita) {
            this.nome = nome;
            this.prezzo = prezzo;
            this.quantita = quantita;
        }

        double totale() {
            return prezzo * quantita;
        }
    }

    static class Carrello {
        Prodotto[] prodotti;
        int quanti;

        Carrello(int capienza) {
            prodotti = new Prodotto[capienza];
        }

        boolean aggiungi(Prodotto p) {
            if (p == null || quanti == prodotti.length) {
                return false;
            }
            prodotti[quanti++] = p;
            return true;
        }

        double totale() {
            double somma = 0;
            for (int i = 0; i < quanti; i++) {
                somma += prodotti[i].totale();
            }
            return somma;
        }
    }

    public static void main(String[] args) {
        Carrello c = new Carrello(2);
        System.out.println(c.aggiungi(new Prodotto("Quaderno", 1.5, 4)));   // true
        System.out.println(c.aggiungi(new Prodotto("Penna", 0.5, 10)));     // true
        System.out.println(c.aggiungi(new Prodotto("Zaino", 30, 1)));       // false
        System.out.println(c.totale());                                     // 11.0
    }
}
```

## E004.7

Il programma stampa `10 20`. `s.n = 10` modifica l'oggetto di `a`. Poi `s = t` fa indicare alla variabile locale `s` l'oggetto di `b`, quindi `s.n = 20` modifica `b`. Le variabili `a` e `b` del `main` non cambiano.

## E004.8

```java
// File: EsercizioBiblioteca.java
public class EsercizioBiblioteca {
    static class Libro {
        String titolo;
        String autore;
        boolean disponibile = true;

        Libro(String titolo, String autore) {
            this.titolo = titolo;
            this.autore = autore;
        }
    }

    static class Biblioteca {
        Libro[] libri = new Libro[100];
        int quanti;

        boolean aggiungi(Libro libro) {
            if (libro == null || quanti == libri.length) {
                return false;
            }
            libri[quanti++] = libro;
            return true;
        }

        Libro cerca(String titolo) {
            for (int i = 0; i < quanti; i++) {
                if (libri[i].titolo.equalsIgnoreCase(titolo)) {
                    return libri[i];
                }
            }
            return null;
        }

        boolean presta(String titolo) {
            Libro libro = cerca(titolo);
            if (libro == null || !libro.disponibile) {
                return false;
            }
            libro.disponibile = false;
            return true;
        }

        boolean restituisci(String titolo) {
            Libro libro = cerca(titolo);
            if (libro == null || libro.disponibile) {
                return false;
            }
            libro.disponibile = true;
            return true;
        }
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        b.aggiungi(new Libro("Il barone rampante", "Italo Calvino"));
        System.out.println(b.presta("il barone rampante"));        // true
        System.out.println(b.presta("Il barone rampante"));        // false
        System.out.println(b.restituisci("Il barone rampante"));   // true
        System.out.println(b.presta("Titolo assente"));            // false
    }
}
```

Questa soluzione suppone che i titoli siano diversi. Con più copie dello stesso titolo servirebbe un codice che identifichi la singola copia.

## E004.9

```java
// File: EsercizioElencoVoti.java
public class EsercizioElencoVoti {
    static class ElencoVoti {
        int[] voti = new int[100];
        int quanti;

        boolean aggiungi(int voto) {
            if (quanti == voti.length || voto < 1 || voto > 10) {
                return false;
            }
            voti[quanti++] = voto;
            return true;
        }

        boolean rimuovi(int voto) {
            for (int i = 0; i < quanti; i++) {
                if (voti[i] == voto) {
                    for (int j = i; j < quanti - 1; j++) {
                        voti[j] = voti[j + 1];
                    }
                    quanti--;
                    return true;
                }
            }
            return false;
        }

        double media() {
            if (quanti == 0) {
                return 0;
            }
            int somma = 0;
            for (int i = 0; i < quanti; i++) {
                somma += voti[i];
            }
            return (double) somma / quanti;
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < quanti; i++) {
                sb.append(voti[i]).append(' ');
            }
            return sb.toString().strip();
        }
    }

    public static void main(String[] args) {
        ElencoVoti elenco = new ElencoVoti();
        elenco.aggiungi(7);
        elenco.aggiungi(4);
        elenco.aggiungi(9);
        elenco.rimuovi(4);
        System.out.println(elenco);           // 7 9
        System.out.println(elenco.media());   // 8.0
    }
}
```

Rispetto a E003.12 array e contatore non vanno passati a ogni metodo e non possono essere separati per errore. I metodi possono aggiornare il contatore, quindi sono liberi di restituire un `boolean` che indica l'esito.
