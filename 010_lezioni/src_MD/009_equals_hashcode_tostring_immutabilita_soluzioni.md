# 009 - toString, equals, hashCode e oggetti immutabili: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Quando un oggetto viene passato a `println` (o a `String.valueOf`) o concatenato a una stringa.  
2. L'identità riguarda l'essere lo stesso oggetto; l'uguaglianza il rappresentare lo stesso valore secondo la classe.  
3. È un overload: le librerie chiamano `equals(Object)`.  
4. Riflessività, simmetria, transitività, consistenza, e risultato `false` con `null`.  
5. No: possono esserci collisioni.  
6. Se cambiano mentre l'oggetto è in una struttura basata su hash, l'oggetto può non essere più trovato.  
7. Classe `final`, attributo `private final`, copia dell'array in ingresso e in uscita, nessun metodo che modifichi lo stato.  
8. Costruttore, metodi di accesso, `equals`, `hashCode` e `toString`.  

## E009.1, E009.2 e E009.3

```java
// File: EsercizioLibro.java
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class EsercizioLibro {
    static final class Libro {
        private final String isbn;
        private final String titolo;
        private final String autore;
        private final int anno;

        Libro(String isbn, String titolo, String autore, int anno) {
            this.isbn = Objects.requireNonNull(isbn);
            this.titolo = titolo;
            this.autore = autore;
            this.anno = anno;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Libro altro && isbn.equals(altro.isbn);
        }

        @Override
        public int hashCode() {
            return isbn.hashCode();
        }

        @Override
        public String toString() {
            return titolo + " di " + autore + " (" + anno + "), ISBN " + isbn;
        }
    }

    public static void main(String[] args) {
        Set<Libro> catalogo = new HashSet<>();
        System.out.println(catalogo.add(new Libro("X1", "Emma", "J. Austen", 1815)));   // true
        System.out.println(catalogo.add(new Libro("X1", "Emma", "J. Austen", 1815)));   // false
        System.out.println(catalogo.size());                                            // 1
        System.out.println(catalogo);
    }
}
```

I codici ISBN dell'esempio sono segnaposto. `Objects.requireNonNull` genera un'eccezione se il valore è `null`.

## E009.4

```java
// File: EsercizioDenaro.java
import java.util.Objects;

public class EsercizioDenaro {
    static final class Denaro {
        private final long centesimi;
        private final String valuta;

        Denaro(long centesimi, String valuta) {
            if (valuta == null || valuta.isBlank()) {
                throw new IllegalArgumentException("valuta mancante");
            }
            this.centesimi = centesimi;
            this.valuta = valuta;
        }

        Denaro piu(Denaro altro) {
            controllaValuta(altro);
            return new Denaro(Math.addExact(centesimi, altro.centesimi), valuta);
        }

        Denaro meno(Denaro altro) {
            controllaValuta(altro);
            return new Denaro(Math.subtractExact(centesimi, altro.centesimi), valuta);
        }

        private void controllaValuta(Denaro altro) {
            if (!valuta.equals(altro.valuta)) {
                throw new IllegalArgumentException("valute diverse");
            }
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Denaro d && centesimi == d.centesimi && valuta.equals(d.valuta);
        }

        @Override
        public int hashCode() {
            return Objects.hash(centesimi, valuta);
        }

        @Override
        public String toString() {
            return centesimi + " centesimi " + valuta;
        }
    }

    public static void main(String[] args) {
        Denaro a = new Denaro(1000, "EUR");
        Denaro b = a.piu(new Denaro(250, "EUR"));
        System.out.println(a);
        System.out.println(b);
    }
}
```

`Math.addExact` e `Math.subtractExact` generano un'eccezione in caso di overflow, invece di produrre un risultato sbagliato. Importi negativi sono ammessi (rappresentano un debito).

## E009.5

```java
// File: EsercizioDenaroRecord.java
public class EsercizioDenaroRecord {
    record Denaro(long centesimi, String valuta) {
        Denaro {
            if (valuta == null || valuta.isBlank()) {
                throw new IllegalArgumentException("valuta mancante");
            }
        }

        Denaro piu(Denaro altro) {
            if (!valuta.equals(altro.valuta)) {
                throw new IllegalArgumentException("valute diverse");
            }
            return new Denaro(Math.addExact(centesimi, altro.centesimi), valuta);
        }
    }

    public static void main(String[] args) {
        System.out.println(new Denaro(1000, "EUR").piu(new Denaro(250, "EUR")));
    }
}
```

Il metodo `meno` è analogo.

## E009.6

I problemi: chi ha creato l'array può modificarlo dopo; il metodo `giocatori()` espone l'array interno; `equals` e `hashCode` generati usano l'identità dell'array.

```java
// File: EsercizioSquadra.java
import java.util.Arrays;

public class EsercizioSquadra {
    record Squadra(String nome, String[] giocatori) {
        Squadra {
            giocatori = giocatori.clone();             // copia in ingresso
        }

        @Override
        public String[] giocatori() {
            return giocatori.clone();                  // copia in uscita
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Squadra s
                    && nome.equals(s.nome)
                    && Arrays.equals(giocatori, s.giocatori);
        }

        @Override
        public int hashCode() {
            return 31 * nome.hashCode() + Arrays.hashCode(giocatori);
        }

        @Override
        public String toString() {
            return nome + " " + Arrays.toString(giocatori);
        }
    }

    public static void main(String[] args) {
        String[] nomi = {"Anna", "Luca"};
        Squadra a = new Squadra("A", nomi);
        nomi[0] = "Altro";
        a.giocatori()[1] = "Altro";
        System.out.println(a);                                                  // A [Anna, Luca]
        System.out.println(a.equals(new Squadra("A", new String[] {"Anna", "Luca"})));   // true
    }
}
```

`clone()` su un array ne crea una copia. Le stringhe sono immutabili, quindi basta copiare l'array.

## E009.7

```java
// File: EsercizioContratto.java
public class EsercizioContratto {
    static class Punto {
        final int x;

        Punto(int x) {
            this.x = x;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof Punto p && x == p.x;
        }

        @Override
        public int hashCode() {
            return x;
        }
    }

    static class PuntoColorato extends Punto {
        final String colore;

        PuntoColorato(int x, String colore) {
            super(x);
            this.colore = colore;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof PuntoColorato p && super.equals(p) && colore.equals(p.colore);
        }

        @Override
        public int hashCode() {
            return super.hashCode();
        }
    }

    static void verifica(Object[] campioni) {
        for (int i = 0; i < campioni.length; i++) {
            Object a = campioni[i];
            if (!a.equals(a)) {
                System.out.println("non riflessivo: elemento " + i);
            }
            if (a.equals(null)) {
                System.out.println("uguale a null: elemento " + i);
            }
            for (int j = i + 1; j < campioni.length; j++) {
                if (a.equals(campioni[j]) != campioni[j].equals(a)) {
                    System.out.println("non simmetrico: elementi " + i + " e " + j);
                }
            }
        }
    }

    public static void main(String[] args) {
        verifica(new Object[] {new Punto(1), new PuntoColorato(1, "rosso")});
    }
}
```

Il programma segnala `non simmetrico: elementi 0 e 1`. Una prova di questo tipo può trovare violazioni sui campioni usati, ma non dimostra che il contratto sia sempre rispettato.

## E009.8

```java
// File: EsercizioComposizione.java
public class EsercizioComposizione {
    record Punto(int x, int y) {
    }

    record PuntoColorato(Punto posizione, String colore) {
    }

    public static void main(String[] args) {
        Punto p = new Punto(1, 2);
        PuntoColorato pc = new PuntoColorato(new Punto(1, 2), "rosso");
        System.out.println(p.equals(pc));              // false
        System.out.println(pc.equals(p));              // false
        System.out.println(p.equals(pc.posizione()));  // true
    }
}
```

I due tipi sono distinti e l'uguaglianza resta simmetrica. Il confronto delle sole posizioni si richiede in modo esplicito.
