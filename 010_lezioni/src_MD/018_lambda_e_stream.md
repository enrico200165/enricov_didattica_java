# 018 - Lambda e Stream

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare che cos'è un'interfaccia funzionale;  
- scrivere espressioni lambda e riferimenti a metodo;  
- usare le principali interfacce funzionali della libreria;  
- elaborare collezioni con gli Stream;  
- usare `Optional`;  
- scegliere tra uno stream e un ciclo.  

## Prerequisiti

- Lezioni 008, 011 e 012.  

## 1. Il problema: passare un comportamento

Si vogliono selezionare alcuni elementi di una lista secondo criteri diversi. Il ciclo è sempre lo stesso: cambia **la condizione**. Con le interfacce (lezione 008) la condizione si può passare come parametro.

```java
// File: PassareComportamento.java
import java.util.ArrayList;
import java.util.List;

public class PassareComportamento {

    interface Condizione {
        boolean verifica(int n);
    }

    static List<Integer> seleziona(List<Integer> numeri, Condizione c) {
        List<Integer> risultato = new ArrayList<>();
        for (int n : numeri) {
            if (c.verifica(n)) {
                risultato.add(n);
            }
        }
        return risultato;
    }

    static class Pari implements Condizione {
        @Override
        public boolean verifica(int n) {
            return n % 2 == 0;
        }
    }

    public static void main(String[] args) {
        List<Integer> numeri = List.of(1, 2, 3, 4, 5, 6);

        // 1. classe con nome
        System.out.println(seleziona(numeri, new Pari()));

        // 2. classe anonima: dichiarata e istanziata nello stesso punto
        System.out.println(seleziona(numeri, new Condizione() {
            @Override
            public boolean verifica(int n) {
                return n > 3;
            }
        }));

        // 3. espressione lambda
        System.out.println(seleziona(numeri, n -> n > 3));
        System.out.println(seleziona(numeri, n -> n % 3 == 0));
    }
}
```

Output:

```text
[2, 4, 6]
[4, 5, 6]
[4, 5, 6]
[3, 6]
```

La **lambda** `n -> n > 3` dice solo ciò che conta: "dato `n`, restituisci `n > 3`".

## 2. Interfacce funzionali

Un'**interfaccia funzionale** ha **un solo metodo astratto** (può avere metodi `default` e `static`). Una lambda è un'implementazione di quel metodo: può essere usata dove si richiede un'interfaccia funzionale.

L'annotazione `@FunctionalInterface` è facoltativa e chiede al compilatore di controllare che il metodo astratto sia uno solo.

```java
// File: Operazioni.java
public class Operazioni {

    @FunctionalInterface
    interface Operazione {
        int calcola(int a, int b);
    }

    static void mostra(String nome, Operazione op) {
        System.out.println(nome + ": " + op.calcola(12, 4));
    }

    public static void main(String[] args) {
        Operazione somma = (a, b) -> a + b;
        System.out.println(somma.calcola(2, 3));       // 5

        mostra("differenza", (a, b) -> a - b);         // 8
        mostra("quoziente", (a, b) -> a / b);          // 3
    }
}
```

## 3. La sintassi

```text
(parametri) -> espressione
(parametri) -> { istruzioni; }
```

| Forma | Esempio |
|---|---|
| nessun parametro | `() -> System.out.println("ciao")` |
| un parametro | `x -> x * x` |
| più parametri | `(a, b) -> a + b` |
| tipi esplicitati | `(int a, int b) -> a + b` |
| corpo con più istruzioni | `x -> { int y = x * 2; return y + 1; }` |

- I tipi dei parametri sono di norma ricavati dall'interfaccia richiesta.  
- Senza parentesi graffe il corpo è **un'espressione**, il cui valore è il risultato: non si scrive `return`.  
- Con le graffe si scrivono istruzioni complete e, se serve un risultato, `return`.  

### Variabili esterne

Una lambda può leggere le variabili locali del metodo che la contiene solo se sono **`final` o di fatto finali**, cioè mai riassegnate.

```java
// File: Cattura.java
import java.util.function.IntPredicate;

public class Cattura {
    public static void main(String[] args) {
        int soglia = 6;                               // di fatto finale
        IntPredicate sufficiente = v -> v >= soglia;
        System.out.println(sufficiente.test(7));      // true
        // soglia = 8;   // se si riassegna, la lambda sopra non compila
    }
}
```

## 4. Le interfacce funzionali della libreria

Nel package `java.util.function` ci sono interfacce pronte.

| Interfaccia | Metodo | Da → a | Significato |
|---|---|---|---|
| `Predicate<T>` | `test` | `T` → `boolean` | condizione |
| `Function<T,R>` | `apply` | `T` → `R` | trasformazione |
| `Consumer<T>` | `accept` | `T` → niente | azione |
| `Supplier<T>` | `get` | niente → `T` | produttore |
| `UnaryOperator<T>` | `apply` | `T` → `T` | trasformazione sullo stesso tipo |
| `BinaryOperator<T>` | `apply` | `(T, T)` → `T` | combinazione |
| `BiFunction<T,U,R>` | `apply` | `(T, U)` → `R` | trasformazione con due parametri |

Esistono versioni per i primitivi, come `IntPredicate` e `ToDoubleFunction`. Da altri package vengono `Comparator<T>` e `Runnable` (metodo `run`, senza parametri né risultato).

```java
// File: InterfacceStandard.java
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class InterfacceStandard {
    public static void main(String[] args) {
        Predicate<String> lungo = s -> s.length() > 4;
        Function<String, Integer> lunghezza = s -> s.length();
        Consumer<String> stampa = s -> System.out.println("> " + s);
        Supplier<String> saluto = () -> "ciao";
        UnaryOperator<String> maiuscolo = s -> s.toUpperCase();
        BinaryOperator<Integer> piuGrande = (a, b) -> a > b ? a : b;

        System.out.println(lungo.test("banana"));      // true
        System.out.println(lunghezza.apply("uva"));    // 3
        stampa.accept(saluto.get());                   // > ciao
        System.out.println(maiuscolo.apply("uva"));    // UVA
        System.out.println(piuGrande.apply(3, 9));     // 9

        // composizione
        System.out.println(lungo.negate().test("uva"));                   // true
        System.out.println(lungo.and(s -> s.startsWith("b")).test("banana"));  // true
        System.out.println(maiuscolo.andThen(s -> s + "!").apply("ok"));  // OK!
    }
}
```

### Lambda nelle collezioni

```java
// File: LambdaCollezioni.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class LambdaCollezioni {
    public static void main(String[] args) {
        List<String> nomi = new ArrayList<>(List.of("luca", "anna", "elena", "ada"));

        nomi.removeIf(n -> n.length() < 4);
        nomi.replaceAll(n -> n.toUpperCase());
        nomi.sort((a, b) -> a.compareTo(b));
        nomi.forEach(n -> System.out.print(n + " "));     // ANNA ELENA LUCA
        System.out.println();

        Map<String, Integer> punti = new TreeMap<>();
        punti.merge("rossi", 3, (vecchio, nuovo) -> vecchio + nuovo);
        punti.merge("rossi", 2, (vecchio, nuovo) -> vecchio + nuovo);
        punti.forEach((squadra, p) -> System.out.println(squadra + " " + p));   // rossi 5
    }
}
```

## 5. Riferimenti a metodo

Quando una lambda si limita a chiamare un metodo esistente, si può usare un **riferimento a metodo**, con `::`.

| Forma | Esempio | Lambda equivalente |
|---|---|---|
| metodo statico | `Integer::parseInt` | `s -> Integer.parseInt(s)` |
| metodo di un oggetto preciso | `System.out::println` | `x -> System.out.println(x)` |
| metodo di istanza del primo argomento | `String::toUpperCase` | `s -> s.toUpperCase()` |
| costruttore | `ArrayList::new` | `() -> new ArrayList<>()` |

```java
// File: Riferimenti.java
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

public class Riferimenti {
    public static void main(String[] args) {
        Function<String, Integer> converti = Integer::parseInt;
        Function<String, String> maiuscolo = String::toUpperCase;
        Supplier<List<String>> nuovaLista = ArrayList::new;

        System.out.println(converti.apply("41") + 1);   // 42
        System.out.println(maiuscolo.apply("ada"));     // ADA

        List<String> lista = nuovaLista.get();
        lista.add("x");
        lista.forEach(System.out::println);             // x
    }
}
```

Usare la forma più **leggibile**: se il riferimento non è chiaro, scrivere la lambda.

## 6. Gli Stream

Uno **Stream** è una sequenza di elementi su cui si applica una catena di operazioni. Permette di descrivere **che cosa** si vuole ottenere, invece di scrivere ogni passo del ciclo.

> Questi Stream non hanno relazione con i flussi di input/output (`InputStream`) della lezione 013.

### Dal ciclo allo stream

```java
// File: CicloEStream.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CicloEStream {
    public static void main(String[] args) {
        List<String> nomi = List.of("luca", "anna", "elena", "ada");

        // con un ciclo
        List<String> risultato = new ArrayList<>();
        for (String n : nomi) {
            if (n.length() == 4) {
                risultato.add(n.toUpperCase());
            }
        }
        Collections.sort(risultato);
        System.out.println(risultato);

        // con uno stream
        List<String> conStream = nomi.stream()
                .filter(n -> n.length() == 4)
                .map(String::toUpperCase)
                .sorted()
                .toList();
        System.out.println(conStream);
        System.out.println(nomi);                  // la sorgente non è cambiata
    }
}
```

Output:

```text
[ANNA, LUCA]
[ANNA, LUCA]
[luca, anna, elena, ada]
```

### La pipeline

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    S[sorgente] --> F[filter] --> M[map] --> O[sorted] --> T[operazione terminale]
```

1. una **sorgente** (collezione, array, file, intervallo);  
2. zero o più **operazioni intermedie**, che restituiscono un altro stream;  
3. una **operazione terminale**, che produce il risultato o esegue un'azione.  

Tre proprietà importanti:

- uno stream **non è una struttura dati**: di per sé non memorizza i risultati;  
- le operazioni intermedie sono **pigre** (*lazy*): non fanno niente finché non c'è l'operazione terminale;  
- uno stream **si usa una volta sola**.  

```java
// File: Pigrizia.java
import java.util.List;
import java.util.stream.Stream;

public class Pigrizia {
    public static void main(String[] args) {
        Stream<Integer> s = List.of(1, 2, 3, 4).stream()
                .filter(n -> {
                    System.out.println("controllo " + n);
                    return n % 2 == 0;
                });
        System.out.println("ancora niente");

        System.out.println("primo pari: " + s.findFirst().orElse(-1));

        try {
            s.count();
        } catch (IllegalStateException e) {
            System.out.println("stream già usato");
        }
    }
}
```

Output:

```text
ancora niente
controllo 1
controllo 2
primo pari: 2
stream già usato
```

Gli elementi 3 e 4 non vengono neppure controllati.

### Creare uno stream

```java
// File: Sorgenti.java
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Sorgenti {
    public static void main(String[] args) {
        System.out.println(Stream.of("a", "b").toList());                    // [a, b]
        System.out.println(Arrays.stream(new int[] {3, 1, 2}).sum());        // 6
        System.out.println(IntStream.range(1, 5).boxed().toList());          // [1, 2, 3, 4]
        System.out.println(IntStream.rangeClosed(1, 5).sum());               // 15
        System.out.println(Stream.iterate(1, n -> n * 2).limit(6).toList()); // [1, 2, 4, 8, 16, 32]
        System.out.println("ciao".chars().filter(c -> c == 'c').count());    // 1
    }
}
```

`iterate` genera una sequenza senza fine: serve un'operazione come `limit` per fermarla.

## 7. Operazioni intermedie

| Operazione | Effetto |
|---|---|
| `filter(predicato)` | tiene gli elementi che soddisfano la condizione |
| `map(funzione)` | trasforma ogni elemento |
| `flatMap(funzione)` | trasforma ogni elemento in uno stream e unisce i risultati |
| `distinct()` | elimina i duplicati (usa `equals`) |
| `sorted()`, `sorted(comparatore)` | ordina |
| `limit(n)`, `skip(n)` | prende o salta i primi `n` |
| `takeWhile(p)`, `dropWhile(p)` | prende o scarta finché la condizione è vera |
| `peek(azione)` | osserva gli elementi; utile solo per cercare errori |
| `mapToInt`, `mapToDouble` | passa a uno stream di primitivi |

```java
// File: Intermedie.java
import java.util.List;

public class Intermedie {
    public static void main(String[] args) {
        List<Integer> n = List.of(5, 2, 8, 2, 9, 1);

        System.out.println(n.stream().filter(x -> x > 2).toList());      // [5, 8, 9]
        System.out.println(n.stream().map(x -> x * 10).toList());        // [50, 20, 80, 20, 90, 10]
        System.out.println(n.stream().distinct().sorted().toList());     // [1, 2, 5, 8, 9]
        System.out.println(n.stream().skip(1).limit(3).toList());        // [2, 8, 2]
        System.out.println(n.stream().takeWhile(x -> x != 9).toList());  // [5, 2, 8, 2]

        List<List<String>> gruppi = List.of(List.of("a", "b"), List.of(), List.of("c"));
        System.out.println(gruppi.stream().flatMap(List::stream).toList());   // [a, b, c]
    }
}
```

## 8. Operazioni terminali

| Operazione | Risultato |
|---|---|
| `forEach(azione)` | esegue un'azione su ogni elemento |
| `toList()` | lista **non modificabile** |
| `collect(collettore)` | raccoglie in un risultato di altro tipo |
| `count()` | numero di elementi |
| `anyMatch`, `allMatch`, `noneMatch` | `boolean` |
| `findFirst()`, `findAny()` | un `Optional` |
| `min`, `max` (con comparatore) | un `Optional` |
| `reduce` | combina tutti gli elementi |

```java
// File: Terminali.java
import java.util.Comparator;
import java.util.List;

public class Terminali {
    public static void main(String[] args) {
        List<String> nomi = List.of("luca", "anna", "elena");

        System.out.println(nomi.stream().count());                              // 3
        System.out.println(nomi.stream().anyMatch(s -> s.startsWith("a")));     // true
        System.out.println(nomi.stream().allMatch(s -> s.length() > 4));        // false
        System.out.println(nomi.stream().noneMatch(String::isEmpty));           // true
        System.out.println(nomi.stream().max(Comparator.comparingInt(String::length)).get());  // elena

        int totale = nomi.stream()
                .map(String::length)
                .reduce(0, Integer::sum);
        System.out.println(totale);                                             // 13
    }
}
```

`reduce(identità, operazione)` parte dal valore **identità** (0 per la somma, 1 per il prodotto) e combina gli elementi uno alla volta.

Su uno stream vuoto `allMatch` e `noneMatch` restituiscono `true`, `anyMatch` `false`.

### Stream di primitivi

`IntStream`, `LongStream` e `DoubleStream` evitano il boxing e offrono operazioni numeriche.

```java
// File: Numerici.java
import java.util.IntSummaryStatistics;
import java.util.List;

public class Numerici {
    public static void main(String[] args) {
        List<Integer> voti = List.of(6, 8, 5, 9);

        System.out.println(voti.stream().mapToInt(Integer::intValue).sum());               // 28
        System.out.println(voti.stream().mapToInt(v -> v).average().orElse(0));            // 7.0

        IntSummaryStatistics s = voti.stream().mapToInt(v -> v).summaryStatistics();
        System.out.println(s.getMin() + " " + s.getMax() + " " + s.getAverage());          // 5 9 7.0
    }
}
```

## 9. `Optional`

Alcune operazioni potrebbero non avere un risultato (il massimo di uno stream vuoto). Restituiscono un **`Optional<T>`**: un contenitore che ha un valore oppure è vuoto. Obbliga chi chiama a considerare il caso mancante.

```java
// File: Opzionali.java
import java.util.List;
import java.util.Optional;

public class Opzionali {

    static Optional<String> cercaIniziale(List<String> nomi, char iniziale) {
        return nomi.stream()
                .filter(n -> !n.isEmpty() && n.charAt(0) == iniziale)
                .findFirst();
    }

    public static void main(String[] args) {
        List<String> nomi = List.of("luca", "anna");

        Optional<String> trovato = cercaIniziale(nomi, 'a');
        Optional<String> assente = cercaIniziale(nomi, 'z');

        System.out.println(trovato.isPresent());                          // true
        System.out.println(trovato.orElse("nessuno"));                    // anna
        System.out.println(assente.orElse("nessuno"));                    // nessuno
        System.out.println(trovato.map(String::toUpperCase).orElse("-")); // ANNA
        assente.ifPresent(System.out::println);                           // niente
        System.out.println(assente);                                      // Optional.empty

        try {
            assente.orElseThrow();
        } catch (java.util.NoSuchElementException e) {
            System.out.println("nessun valore");
        }
    }
}
```

- Evitare `get()` senza controllo: preferire `orElse`, `orElseThrow`, `map`, `ifPresent`.  
- `Optional` è pensato soprattutto come **tipo restituito**, non per attributi o parametri.  
- Un metodo che restituisce un `Optional` non deve mai restituire `null`.  
- `orElse(x)` calcola sempre `x`; `orElseGet(() -> ...)` calcola l'alternativa solo se serve.  

## 10. I collettori

La classe `Collectors` fornisce molti modi di raccogliere i risultati.

```java
// File: Raccolte.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.stream.Collectors;

public class Raccolte {
    record Studente(String nome, String classe, double media) {
    }

    public static void main(String[] args) {
        List<Studente> s = List.of(
                new Studente("Anna", "4A", 8.0), new Studente("Luca", "4B", 5.5),
                new Studente("Sara", "4A", 6.0), new Studente("Elena", "4B", 7.0));

        String elenco = s.stream().map(Studente::nome).collect(Collectors.joining(", "));
        System.out.println(elenco);                     // Anna, Luca, Sara, Elena

        Set<String> classi = s.stream().map(Studente::classe)
                .collect(Collectors.toCollection(TreeSet::new));
        System.out.println(classi);                     // [4A, 4B]

        List<String> modificabile = s.stream().map(Studente::nome)
                .collect(Collectors.toCollection(ArrayList::new));
        modificabile.add("Ugo");
        System.out.println(modificabile.size());        // 5

        // raggruppamento
        Map<String, List<Studente>> perClasse = s.stream()
                .collect(Collectors.groupingBy(Studente::classe, TreeMap::new, Collectors.toList()));
        perClasse.forEach((c, lista) -> System.out.println(c + " " + lista.size()));

        Map<String, Double> medie = s.stream().collect(Collectors.groupingBy(
                Studente::classe, TreeMap::new, Collectors.averagingDouble(Studente::media)));
        System.out.println(medie);                      // {4A=7.0, 4B=6.25}

        // divisione in due gruppi
        Map<Boolean, List<String>> esito = s.stream().collect(Collectors.partitioningBy(
                x -> x.media() >= 6,
                Collectors.mapping(Studente::nome, Collectors.toList())));
        System.out.println(esito);                      // {false=[Luca], true=[Anna, Sara, Elena]}

        Map<String, Double> perNome = s.stream()
                .collect(Collectors.toMap(Studente::nome, Studente::media));
        System.out.println(perNome.get("Sara"));        // 6.0
    }
}
```

`toMap` genera `IllegalStateException` se due elementi producono la stessa chiave: in quel caso si passa un terzo argomento che dice come combinare i valori.

## 11. Stream e file

```java
// File: StreamFile.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

public class StreamFile {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("voti.csv");
        Files.write(file, List.of("Anna;8", "Luca;5", "", "Sara;7"));

        try (Stream<String> righe = Files.lines(file)) {      // va chiuso
            double media = righe.filter(r -> !r.isBlank())
                    .mapToInt(r -> Integer.parseInt(r.split(";")[1]))
                    .average()
                    .orElse(0);
            System.out.printf(java.util.Locale.ROOT, "%.2f%n", media);   // 6.67
        }
    }
}
```

Lo stream di `Files.lines` tiene aperto il file: va usato in `try-with-resources`.

## 12. Stream o ciclo?

Gli stream sono adatti a **filtrare, trasformare, raccogliere, riassumere**. Un ciclo è spesso preferibile quando:

- si modificano più cose insieme;  
- servono indici, `break` o logiche con più uscite;  
- si gestiscono eccezioni controllate;  
- la catena di operazioni diventa difficile da leggere.  

### Evitare gli effetti collaterali

```text
// da evitare: si modifica una lista esterna
List<String> out = new ArrayList<>();
nomi.stream().filter(n -> n.length() > 3).forEach(out::add);

// corretto
List<String> out = nomi.stream().filter(n -> n.length() > 3).toList();
```

Le lambda usate in uno stream non devono modificare la sorgente.

### Stream paralleli

`parallelStream()` distribuisce il lavoro su più processori. **Non è automaticamente più veloce**: per pochi dati o operazioni semplici può essere più lento, e con effetti collaterali produce risultati errati. In questo corso non si usano.

Documentazione: package java.util.stream: <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/stream/package-summary.html>.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| manca l'operazione terminale | non succede niente | aggiungerla |
| riusare uno stream | `IllegalStateException` | crearne uno nuovo |
| `return` in una lambda senza graffe | errore di compilazione | togliere `return` o aggiungere le graffe |
| modificare una variabile locale dentro la lambda | errore di compilazione | usare un'operazione come `sum`, `count`, `reduce` |
| `get()` su un `Optional` vuoto | `NoSuchElementException` | `orElse` o `orElseThrow` con motivo |
| aggiungere elementi al risultato di `toList()` | `UnsupportedOperationException` | `Collectors.toCollection(ArrayList::new)` |
| `map` quando si voleva `filter` | si ottiene uno stream di `boolean` | usare `filter` |
| `toMap` con chiavi ripetute | `IllegalStateException` | funzione di unione o `groupingBy` |
| `Files.lines` senza chiusura | file lasciato aperto | `try-with-resources` |

## Domande di verifica

1. Che cos'è un'interfaccia funzionale?  
2. Quando si può omettere `return` in una lambda?  
3. Quali variabili locali può usare una lambda?  
4. Quali interfacce rappresentano una condizione, una trasformazione e un'azione?  
5. A che cosa equivale `String::toUpperCase`?  
6. Qual è la differenza tra operazioni intermedie e terminali?  
7. Che cosa significa che gli stream sono pigri?  
8. Qual è la differenza tra `map` e `filter`?  
9. Perché esiste `Optional`?  
10. Quando è preferibile un ciclo?  

## Esercizi

Le soluzioni sono in `018_lambda_e_stream_soluzioni.md`.

### Base

- **E018.1** Scrivere lambda per: il quadrato di un intero; dire se una stringa è vuota; unire due stringhe con uno spazio.  
- **E018.2** Da una lista di interi ottenere i quadrati dei numeri pari.  
- **E018.3** Sommare i numeri da 1 a 100 con `IntStream`.  

### Intermedio

- **E018.4** Da una frase ottenere le parole distinte, in minuscolo e in ordine alfabetico.  
- **E018.5** Dato un elenco di prodotti, trovare il più costoso e il costo totale di quelli di una categoria.  
- **E018.6** Calcolare il prodotto di una lista di interi con `reduce`.  
- **E018.7** Contare quante parole iniziano con ciascuna lettera.  

### Avanzato

- **E018.8** Scrivere `static <T> List<T> filtra(List<T> l, Predicate<? super T> p)` senza stream.  
- **E018.9** Data una lista di studenti con più voti, produrre la classifica per media decrescente, escludendo chi non ha voti.  
