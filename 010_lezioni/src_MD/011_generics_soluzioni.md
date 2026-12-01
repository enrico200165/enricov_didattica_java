# 011 - Generics: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Servono cast, si possono inserire tipi sbagliati e gli errori compaiono solo in esecuzione.  
2. Il parametro è il nome nella dichiarazione (`T`); l'argomento è il tipo indicato nell'uso (`String`).  
3. Gli argomenti di tipo devono essere tipi riferimento.  
4. Tra i modificatori e il tipo restituito.  
5. Ad accettare solo tipi i cui oggetti si possono confrontare tra loro, permettendo di chiamare `compareTo`.  
6. No: altrimenti si potrebbe inserire un oggetto qualsiasi in una lista di stringhe.  
7. `? extends` quando si leggono valori, `? super` quando si scrivono.  
8. Un tipo generico usato senza argomenti di tipo.  

## E011.1, E011.2 e E011.3

```java
// File: EsercizioBase.java
import java.util.Objects;

public class EsercizioBase {
    static final class Contenitore<T> {
        private final T valore;

        Contenitore(T valore) {
            this.valore = Objects.requireNonNull(valore);
        }

        T getValore() {
            return valore;
        }

        @Override
        public String toString() {
            return "Contenitore(" + valore + ")";
        }
    }

    static <T> void stampa(T[] array) {
        for (T x : array) {
            System.out.println(x);
        }
    }

    static <T> T primo(T[] array) {
        return array.length == 0 ? null : array[0];
    }

    public static void main(String[] args) {
        System.out.println(new Contenitore<>("testo"));
        System.out.println(new Contenitore<>(3.5).getValore());
        stampa(new Integer[] {1, 2});
        System.out.println(primo(new String[0]));
    }
}
```

## E011.4 e E011.5

```java
// File: EsercizioArray.java
import java.util.Arrays;

public class EsercizioArray {
    static <T> void inverti(T[] a) {
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            T temp = a[i];
            a[i] = a[j];
            a[j] = temp;
        }
    }

    static <T extends Comparable<T>> T minimo(T[] a) {
        if (a.length == 0) {
            throw new IllegalArgumentException("array vuoto");
        }
        T min = a[0];
        for (T x : a) {
            if (x.compareTo(min) < 0) {
                min = x;
            }
        }
        return min;
    }

    public static void main(String[] args) {
        String[] parole = {"pera", "mela", "uva"};
        inverti(parole);
        System.out.println(Arrays.toString(parole));   // [uva, mela, pera]
        System.out.println(minimo(parole));            // mela
    }
}
```

## E011.6

```java
// File: EsercizioMassimo.java
import java.util.List;

public class EsercizioMassimo {
    static double massimo(List<? extends Number> lista) {
        if (lista.isEmpty()) {
            throw new IllegalArgumentException("lista vuota");
        }
        double max = lista.get(0).doubleValue();
        for (Number n : lista) {
            max = Math.max(max, n.doubleValue());
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(massimo(List.of(-5, -2, -9)));   // -2.0
        System.out.println(massimo(List.of(1.5, 7.25)));    // 7.25
    }
}
```

La conversione in `double` può perdere precisione con valori `long` molto grandi.

## E011.7

```java
// File: EsercizioCoda.java
public class EsercizioCoda {
    static class Coda<E> {
        private final Object[] dati;
        private int testa;
        private int quanti;

        Coda(int capacita) {
            if (capacita <= 0) {
                throw new IllegalArgumentException("capacità non positiva");
            }
            dati = new Object[capacita];
        }

        boolean aggiungi(E e) {
            if (quanti == dati.length) {
                return false;
            }
            dati[(testa + quanti) % dati.length] = e;
            quanti++;
            return true;
        }

        @SuppressWarnings("unchecked")   // entrano solo oggetti di tipo E
        E estrai() {
            if (quanti == 0) {
                throw new IllegalStateException("coda vuota");
            }
            E e = (E) dati[testa];
            dati[testa] = null;
            testa = (testa + 1) % dati.length;
            quanti--;
            return e;
        }
    }

    public static void main(String[] args) {
        Coda<String> c = new Coda<>(2);
        c.aggiungi("a");
        c.aggiungi("b");
        System.out.println(c.aggiungi("c"));   // false
        System.out.println(c.estrai());        // a
        c.aggiungi("c");
        System.out.println(c.estrai() + c.estrai());   // bc
    }
}
```

L'operatore `%` riporta l'indice all'inizio dell'array quando supera l'ultima posizione.

## E011.8

```java
// File: EsercizioCopia.java
import java.util.ArrayList;
import java.util.List;

public class EsercizioCopia {
    static <T> void copia(List<? extends T> sorgente, List<? super T> destinazione) {
        for (T elemento : sorgente) {
            destinazione.add(elemento);
        }
    }

    public static void main(String[] args) {
        List<Integer> interi = List.of(1, 2);
        List<Number> numeri = new ArrayList<>();
        copia(interi, numeri);
        System.out.println(numeri);
    }
}
```

La sorgente **fornisce** valori (`extends`); la destinazione li **riceve** (`super`).

## E011.9

```java
// File: EsercizioTrasforma.java
import java.util.ArrayList;
import java.util.List;

public class EsercizioTrasforma {
    interface Trasformazione<A, B> {
        B applica(A valore);
    }

    static <A, B> List<B> trasforma(List<A> ingresso, Trasformazione<A, B> t) {
        List<B> uscita = new ArrayList<>();
        for (A a : ingresso) {
            uscita.add(t.applica(a));
        }
        return uscita;
    }

    static class Lunghezza implements Trasformazione<String, Integer> {
        @Override
        public Integer applica(String s) {
            return s.length();
        }
    }

    public static void main(String[] args) {
        System.out.println(trasforma(List.of("uva", "banana"), new Lunghezza()));   // [3, 6]
    }
}
```
