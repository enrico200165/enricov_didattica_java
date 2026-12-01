# 011 - Generics (tipi generici)

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare quale problema risolvono i tipi generici;  
- usare classi e interfacce generiche della libreria;  
- scrivere classi, interfacce e metodi generici;  
- imporre vincoli sui parametri di tipo;  
- leggere e usare le *wildcard* nei casi comuni;  
- conoscere i principali limiti dei generics.  

## Prerequisiti

- Lezioni 006-008, in particolare `Comparable`.  

## 1. Il problema

Serve una classe "scatola" che contenga un valore di un tipo qualsiasi. Una soluzione usa `Object`, superclasse di tutte le classi.

```java
// File: SenzaGenerics.java
public class SenzaGenerics {

    static class Scatola {
        private Object contenuto;

        void metti(Object o) {
            contenuto = o;
        }

        Object prendi() {
            return contenuto;
        }
    }

    public static void main(String[] args) {
        Scatola s = new Scatola();
        s.metti("ciao");
        String testo = (String) s.prendi();          // serve il cast
        System.out.println(testo);

        s.metti(42);                                 // permesso
        try {
            String altro = (String) s.prendi();      // compila, ma fallisce
            System.out.println(altro);
        } catch (ClassCastException e) {
            System.out.println("errore solo in esecuzione");
        }
    }
}
```

Problemi:

- ogni lettura richiede un **cast**;  
- nulla impedisce di inserire un tipo sbagliato;  
- l'errore si scopre **solo in esecuzione**.  

Un'alternativa sarebbe scrivere `ScatolaDiStringhe`, `ScatolaDiInteri` e così via, duplicando il codice.

## 2. Una classe generica

Si introduce un **parametro di tipo**, scritto tra parentesi angolari. Al posto di `T` si indicherà un tipo vero quando la classe viene usata.

```java
// File: Scatola.java
public class Scatola<T> {
    private T contenuto;

    public void metti(T valore) {
        contenuto = valore;
    }

    public T prendi() {
        return contenuto;
    }

    public boolean isVuota() {
        return contenuto == null;
    }
}
```

```java
// File: ProvaScatola.java
public class ProvaScatola {
    public static void main(String[] args) {
        Scatola<String> testi = new Scatola<>();
        testi.metti("ciao");
        String s = testi.prendi();                 // nessun cast
        System.out.println(s.toUpperCase());       // CIAO

        Scatola<Integer> numeri = new Scatola<>();
        System.out.println(numeri.isVuota());      // true
        numeri.metti(41);
        System.out.println(numeri.prendi() + 1);   // 42

        // numeri.metti("testo");   // non compila: errore scoperto subito
    }
}
```

| Termine | Esempio |
|---|---|
| tipo generico | `Scatola<T>` |
| parametro di tipo | `T` |
| argomento di tipo | `String` in `Scatola<String>` |
| tipo parametrizzato | `Scatola<String>` |

L'operatore `<>`, detto **diamond**, evita di ripetere l'argomento a destra: il compilatore lo ricava dal contesto.

### Nomi dei parametri di tipo

Per convenzione si usa una lettera maiuscola:

| Lettera | Uso tipico |
|---|---|
| `T` | tipo generico |
| `E` | elemento di una collezione |
| `K`, `V` | chiave e valore |
| `R` | risultato |

### Tipi primitivi e wrapper

Un argomento di tipo deve essere un **tipo riferimento**: `Scatola<int>` non compila. Si usano le classi wrapper.

| Primitivo | Wrapper |
|---|---|
| `int` | `Integer` |
| `long` | `Long` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |

La conversione automatica da primitivo a wrapper si chiama **autoboxing**, quella inversa **unboxing**.

```java
// File: Boxing.java
public class Boxing {
    public static void main(String[] args) {
        Integer a = 5;                // boxing
        int b = a + 1;                // unboxing
        System.out.println(b);        // 6

        Integer mancante = null;
        try {
            int c = mancante;         // unboxing di null
            System.out.println(c);
        } catch (NullPointerException e) {
            System.out.println("un wrapper null non diventa un int");
        }
    }
}
```

## 3. Più parametri di tipo

```java
// File: Coppie.java
public class Coppie {

    static final class Coppia<K, V> {
        private final K chiave;
        private final V valore;

        Coppia(K chiave, V valore) {
            this.chiave = chiave;
            this.valore = valore;
        }

        K getChiave() {
            return chiave;
        }

        V getValore() {
            return valore;
        }

        @Override
        public String toString() {
            return chiave + " -> " + valore;
        }
    }

    public static void main(String[] args) {
        Coppia<String, Integer> voto = new Coppia<>("Anna", 8);
        Coppia<Integer, String> aula = new Coppia<>(12, "Laboratorio");
        System.out.println(voto);
        System.out.println(aula);
        int doppio = voto.getValore() * 2;
        System.out.println(doppio);     // 16
    }
}
```

Anche un `record` può essere generico:

```java
// File: RecordGenerico.java
public class RecordGenerico {
    record Coppia<A, B>(A primo, B secondo) {
    }

    public static void main(String[] args) {
        Coppia<String, Double> c = new Coppia<>("media", 7.5);
        System.out.println(c);                       // Coppia[primo=media, secondo=7.5]
        System.out.println(c.primo().length());      // 5
    }
}
```

## 4. Una struttura dati generica

I generics sono adatti alle strutture dati, che funzionano allo stesso modo per qualsiasi tipo di elemento.

```java
// File: Pila.java
public class Pila<E> {
    private Object[] elementi = new Object[4];
    private int quanti;

    public void push(E elemento) {
        if (quanti == elementi.length) {
            elementi = java.util.Arrays.copyOf(elementi, quanti * 2);
        }
        elementi[quanti++] = elemento;
    }

    @SuppressWarnings("unchecked")   // nell'array entrano solo oggetti di tipo E, tramite push
    public E pop() {
        if (isVuota()) {
            throw new IllegalStateException("pila vuota");
        }
        E cima = (E) elementi[--quanti];
        elementi[quanti] = null;
        return cima;
    }

    public boolean isVuota() {
        return quanti == 0;
    }
}
```

```java
// File: ProvaPila.java
public class ProvaPila {
    public static void main(String[] args) {
        Pila<Character> pila = new Pila<>();
        for (char c : "Java".toCharArray()) {
            pila.push(c);
        }
        while (!pila.isVuota()) {
            System.out.print(pila.pop());       // avaJ
        }
        System.out.println();
    }
}
```

`new E[10]` non è permesso (vedi la sezione 8), quindi si usa un array di `Object` con un cast controllato dal progetto della classe. `@SuppressWarnings("unchecked")` va usata solo quando si è in grado di spiegare perché il cast è sicuro. Nei programmi reali per una pila si usa `ArrayDeque` (lezione 012).

## 5. Metodi generici

Un metodo può avere propri parametri di tipo, anche in una classe non generica. Il parametro va scritto **prima del tipo restituito**.

```java
// File: MetodiGenerici.java
public class MetodiGenerici {

    static <T> void stampaTutti(T[] array) {
        for (T elemento : array) {
            System.out.print(elemento + " ");
        }
        System.out.println();
    }

    static <T> T ultimo(T[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("array vuoto");
        }
        return array[array.length - 1];
    }

    static <T> void scambia(T[] array, int i, int j) {
        T temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    static <T> int conta(T[] array, T cercato) {
        int totale = 0;
        for (T elemento : array) {
            if (java.util.Objects.equals(elemento, cercato)) {
                totale++;
            }
        }
        return totale;
    }

    public static void main(String[] args) {
        String[] nomi = {"Anna", "Luca", "Anna"};
        Integer[] numeri = {1, 2, 3};

        stampaTutti(nomi);
        stampaTutti(numeri);

        String ultimoNome = ultimo(nomi);          // T è String
        int ultimoNumero = ultimo(numeri);         // T è Integer
        System.out.println(ultimoNome + " " + ultimoNumero);

        scambia(numeri, 0, 2);
        stampaTutti(numeri);                       // 3 2 1

        System.out.println(conta(nomi, "Anna"));   // 2
    }
}
```

Il compilatore deduce `T` dagli argomenti (**inferenza di tipo**). I metodi per array richiedono array di riferimenti: un `int[]` non è accettato al posto di `T[]`.

## 6. Parametri di tipo con vincoli

Dentro `class Scatola<T>`, di un valore di tipo `T` si possono usare solo i metodi di `Object`, perché `T` può essere qualsiasi cosa. Con un **vincolo** (*bound*) si restringono i tipi ammessi e si possono usare i metodi del tipo indicato.

La parola è sempre `extends`, sia per le classi sia per le interfacce.

### Vincolo con una classe

```java
// File: SoloNumeri.java
public class SoloNumeri {

    static class Statistiche<T extends Number> {
        private final T[] valori;

        Statistiche(T[] valori) {
            this.valori = valori.clone();
        }

        double media() {
            if (valori.length == 0) {
                throw new IllegalStateException("nessun valore");
            }
            double somma = 0;
            for (T v : valori) {
                somma += v.doubleValue();       // metodo di Number
            }
            return somma / valori.length;
        }
    }

    public static void main(String[] args) {
        Integer[] voti = {6, 7, 8};
        Double[] prezzi = {1.5, 2.5};
        System.out.println(new Statistiche<>(voti).media());     // 7.0
        System.out.println(new Statistiche<>(prezzi).media());   // 2.0
        // new Statistiche<>(new String[] {"a"});   // non compila
    }
}
```

`Number` è la superclasse astratta di `Integer`, `Long`, `Double` e degli altri wrapper numerici.

### Vincolo con un'interfaccia

Per trovare il massimo, gli elementi devono essere confrontabili.

```java
// File: Massimo.java
public class Massimo {

    static <T extends Comparable<T>> T massimo(T[] array) {
        if (array.length == 0) {
            throw new IllegalArgumentException("array vuoto");
        }
        T migliore = array[0];
        for (T elemento : array) {
            if (elemento.compareTo(migliore) > 0) {
                migliore = elemento;
            }
        }
        return migliore;
    }

    public static void main(String[] args) {
        System.out.println(massimo(new Integer[] {3, 9, 2}));              // 9
        System.out.println(massimo(new String[] {"mela", "pera", "uva"})); // uva
    }
}
```

Si può trovare anche la forma più flessibile `<T extends Comparable<? super T>>`, che accetta un tipo il cui confronto è definito in una sua superclasse.

È possibile richiedere più vincoli con `&`, indicando l'eventuale classe per prima: `<T extends Number & Comparable<T>>`.

## 7. Interfacce generiche

```java
// File: Condizioni.java
public class Condizioni {

    interface Condizione<T> {
        boolean verifica(T valore);
    }

    static class Pari implements Condizione<Integer> {
        @Override
        public boolean verifica(Integer n) {
            return n % 2 == 0;
        }
    }

    static class Lunga implements Condizione<String> {
        @Override
        public boolean verifica(String s) {
            return s.length() > 4;
        }
    }

    static <T> int contaSeVere(T[] elementi, Condizione<T> condizione) {
        int totale = 0;
        for (T e : elementi) {
            if (condizione.verifica(e)) {
                totale++;
            }
        }
        return totale;
    }

    public static void main(String[] args) {
        System.out.println(contaSeVere(new Integer[] {1, 2, 4}, new Pari()));          // 2
        System.out.println(contaSeVere(new String[] {"uva", "banana"}, new Lunga()));  // 1
    }
}
```

La logica di conteggio è scritta una sola volta; cambiano il tipo e il criterio. `Comparable<T>` e `Comparator<T>` sono interfacce generiche della libreria. La libreria offre anche interfacce come `Predicate<T>`, simile a `Condizione<T>` (lezione 018).

## 8. Wildcard

### I tipi generici sono invarianti

Anche se `Integer` è un sottotipo di `Number`, **`List<Integer>` non è un sottotipo di `List<Number>`**.

```text
List<Integer> interi = new ArrayList<>();
List<Number> numeri = interi;      // non compila
```

Se fosse permesso, tramite `numeri` si potrebbe inserire un `Double` in una lista di interi.

Le liste sono studiate nella lezione 012. Qui bastano `add(x)` per aggiungere, `get(i)` per leggere e `List.of(...)` per creare una lista di valori fissi.

La *wildcard* `?` indica un argomento di tipo **non noto**.

### `? extends T`: per leggere

`List<? extends Number>` significa: una lista di `Number` **o di un suo sottotipo**. Si può leggere ogni elemento come `Number`; non si possono aggiungere elementi (a parte `null`), perché non si sa quale sia il tipo esatto.

```java
// File: Leggere.java
import java.util.List;

public class Leggere {

    static double somma(List<? extends Number> lista) {
        double totale = 0;
        for (Number n : lista) {
            totale += n.doubleValue();
        }
        return totale;
    }

    public static void main(String[] args) {
        System.out.println(somma(List.of(1, 2, 3)));       // 6.0
        System.out.println(somma(List.of(1.5, 2.5)));      // 4.0
    }
}
```

### `? super T`: per scrivere

`List<? super Integer>` significa: una lista di `Integer` **o di un suo supertipo**. Si possono aggiungere `Integer`; leggendo si ha solo la garanzia di ottenere un `Object`.

```java
// File: Scrivere.java
import java.util.ArrayList;
import java.util.List;

public class Scrivere {

    static void riempi(List<? super Integer> destinazione, int quanti) {
        for (int i = 1; i <= quanti; i++) {
            destinazione.add(i);
        }
    }

    public static void main(String[] args) {
        List<Number> numeri = new ArrayList<>();
        riempi(numeri, 3);
        System.out.println(numeri);      // [1, 2, 3]

        List<Object> oggetti = new ArrayList<>();
        riempi(oggetti, 2);
        System.out.println(oggetti);     // [1, 2]
    }
}
```

### La regola pratica

| La struttura serve a... | Si usa | Ricordare |
|---|---|---|
| **fornire** valori (si legge) | `? extends T` | *producer extends* |
| **ricevere** valori (si scrive) | `? super T` | *consumer super* |
| entrambe le cose | `T` senza wildcard | |

### `?` senza vincoli

`List<?>` è una lista di tipo sconosciuto: si possono usare le operazioni che non dipendono dal tipo.

```java
// File: Qualsiasi.java
import java.util.List;

public class Qualsiasi {
    static void descrivi(List<?> lista) {
        System.out.println(lista.size() + " elementi: " + lista);
    }

    public static void main(String[] args) {
        descrivi(List.of("a", "b"));
        descrivi(List.of(1, 2, 3));
    }
}
```

Le wildcard servono soprattutto nei **parametri** dei metodi.

## 9. Limiti dei generics

In Java i tipi generici sono controllati dal compilatore, che poi **cancella** gran parte delle informazioni sui parametri di tipo (*type erasure*). Ne derivano alcuni limiti.

| Non permesso | Motivo o alternativa |
|---|---|
| `Scatola<int>` | usare `Scatola<Integer>` |
| `new T()` | passare l'oggetto già creato, o un oggetto che sappia crearlo |
| `new T[10]` | usare una lista, oppure un array di `Object` con le cautele della sezione 4 |
| attributo `static T valore;` | un membro statico è condiviso da tutti i tipi parametrizzati |
| `if (x instanceof List<String>)` con `x` di tipo `Object` | si può controllare `x instanceof List<?>` |
| `catch` di un parametro di tipo | non consentito |
| classe di eccezione generica | non consentita |

```java
// File: Cancellazione.java
import java.util.ArrayList;

public class Cancellazione {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        System.out.println(a.getClass() == b.getClass());   // true: stessa classe
    }
}
```

### I tipi *raw*

Scrivere `Scatola` senza argomento di tipo produce un tipo **raw**. È ammesso per compatibilità con il codice molto vecchio, ma fa perdere i controlli: il compilatore emette degli avvisi. **Nel codice nuovo non usare tipi raw.** Con `javac -Xlint:unchecked` si vedono i dettagli degli avvisi.

Documentazione: The Java Tutorials, Generics: <https://docs.oracle.com/javase/tutorial/java/generics/>.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| primitivo come argomento di tipo | `unexpected type` | usare il wrapper |
| omettere `<>` (`new Scatola()`) | tipo raw e avvisi | `new Scatola<>()` |
| manca `<T>` prima del tipo restituito in un metodo generico | `cannot find symbol` | `static <T> T metodo(...)` |
| usare `compareTo` su un `T` senza vincoli | `cannot find symbol` | `<T extends Comparable<T>>` |
| assegnare `List<Integer>` a `List<Number>` | `incompatible types` | usare una wildcard |
| aggiungere elementi a `List<? extends Number>` | errore di compilazione | usare `? super` o un parametro di tipo |
| usare `==` per confrontare valori `T` | confronta riferimenti | `equals` o `Objects.equals` |
| unboxing di un valore `null` | `NullPointerException` | controllare prima |
| ignorare gli avvisi `unchecked` | errori rimandati all'esecuzione | correggere i tipi |

## Domande di verifica

1. Quali problemi ha una scatola basata su `Object`?  
2. Qual è la differenza tra parametro di tipo e argomento di tipo?  
3. Perché `Scatola<int>` non è permesso?  
4. Dove si scrive il parametro di tipo di un metodo generico?  
5. A che cosa serve `<T extends Comparable<T>>`?  
6. `List<String>` è un sottotipo di `List<Object>`? Perché?  
7. Quando si usa `? extends` e quando `? super`?  
8. Che cos'è un tipo raw?  

## Esercizi

Le soluzioni sono in `011_generics_soluzioni.md`.

### Base

- **E011.1** Scrivere una classe generica `Contenitore<T>` con un valore obbligatorio, `getValore` e `toString`; usarla con due tipi diversi.  
- **E011.2** Scrivere il metodo generico `stampa` che stampa ogni elemento di un array su una riga.  
- **E011.3** Scrivere un metodo generico che restituisce il primo elemento di un array, o `null` se è vuoto.  

### Intermedio

- **E011.4** Scrivere il metodo generico che inverte un array **sul posto**.  
- **E011.5** Scrivere `minimo` per elementi confrontabili.  
- **E011.6** Scrivere `static double massimo(List<? extends Number> lista)`.  
- **E011.7** Realizzare la classe generica `Coda<E>` (primo entrato, primo uscito) con un array circolare di capacità fissa.  

### Avanzato

- **E011.8** Scrivere `copia(List<? extends T> sorgente, List<? super T> destinazione)` e spiegare le due wildcard.  
- **E011.9** Definire l'interfaccia `Trasformazione<A, B>` e un metodo che, data una lista di `A`, restituisce una nuova lista di `B`.  
