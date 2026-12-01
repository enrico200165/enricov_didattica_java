# 018 - Lambda e Stream: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Un'interfaccia con un solo metodo astratto.  
2. Quando il corpo è una sola espressione senza graffe.  
3. Quelle `final` o di fatto finali.  
4. `Predicate`, `Function`, `Consumer`.  
5. Alla lambda `s -> s.toUpperCase()`.  
6. Le intermedie restituiscono un altro stream; la terminale produce il risultato e avvia l'elaborazione.  
7. Le operazioni intermedie sono eseguite solo quando serve all'operazione terminale.  
8. `map` trasforma ogni elemento; `filter` seleziona.  
9. Per rappresentare in modo esplicito un risultato che può mancare.  
10. Quando la logica richiede più modifiche, indici, uscite anticipate, eccezioni controllate, o lo stream risulta poco leggibile.  

## E018.1, E018.2 e E018.3

```java
// File: EsercizioBase.java
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Predicate;
import java.util.function.UnaryOperator;
import java.util.stream.IntStream;

public class EsercizioBase {
    public static void main(String[] args) {
        UnaryOperator<Integer> quadrato = x -> x * x;
        Predicate<String> vuota = String::isEmpty;
        BinaryOperator<String> unisci = (a, b) -> a + " " + b;

        System.out.println(quadrato.apply(7));
        System.out.println(vuota.test(""));
        System.out.println(unisci.apply("buon", "giorno"));

        System.out.println(List.of(1, 2, 3, 4).stream()
                .filter(n -> n % 2 == 0)
                .map(quadrato)
                .toList());                                    // [4, 16]

        System.out.println(IntStream.rangeClosed(1, 100).sum());   // 5050
    }
}
```

## E018.4, E018.6 e E018.7

```java
// File: EsercizioParole.java
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class EsercizioParole {
    public static void main(String[] args) {
        String frase = "Il gatto e il cane: il topo corre.";

        List<String> parole = Arrays.stream(frase.toLowerCase().split("[^\\p{L}]+"))
                .filter(p -> !p.isEmpty())
                .toList();

        System.out.println(parole.stream().distinct().sorted().toList());

        System.out.println(List.of(2, 3, 4).stream().reduce(1, (a, b) -> a * b));   // 24

        Map<Character, Long> perIniziale = parole.stream().collect(Collectors.groupingBy(
                p -> p.charAt(0), TreeMap::new, Collectors.counting()));
        System.out.println(perIniziale);                        // {c=2, e=1, g=1, i=3, t=1}
    }
}
```

Il conteggio di E018.7 comprende le parole ripetute. Per contare ogni parola una volta sola si aggiunge `distinct()`. Il prodotto di E018.6 non controlla l'overflow.

## E018.5

```java
// File: EsercizioProdotti.java
import java.util.Comparator;
import java.util.List;

public class EsercizioProdotti {
    record Prodotto(String nome, String categoria, double prezzo) {
    }

    public static void main(String[] args) {
        List<Prodotto> p = List.of(
                new Prodotto("penna", "scuola", 1.5),
                new Prodotto("zaino", "scuola", 30),
                new Prodotto("lampada", "casa", 20));

        System.out.println(p.stream()
                .max(Comparator.comparingDouble(Prodotto::prezzo))
                .map(Prodotto::nome)
                .orElse("nessun prodotto"));                    // zaino

        System.out.println(p.stream()
                .filter(x -> x.categoria().equals("scuola"))
                .mapToDouble(Prodotto::prezzo)
                .sum());                                        // 31.5
    }
}
```

## E018.8

```java
// File: EsercizioFiltra.java
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class EsercizioFiltra {
    static <T> List<T> filtra(List<T> lista, Predicate<? super T> condizione) {
        List<T> risultato = new ArrayList<>();
        for (T x : lista) {
            if (condizione.test(x)) {
                risultato.add(x);
            }
        }
        return risultato;
    }

    public static void main(String[] args) {
        Predicate<Object> corto = o -> o.toString().length() < 4;
        System.out.println(filtra(List.of("uva", "banana", "ace"), corto));   // [uva, ace]
    }
}
```

Con `? super T` si può usare anche una condizione definita per un tipo più generale, come `Object`.

## E018.9

```java
// File: EsercizioClassifica.java
import java.util.Comparator;
import java.util.List;

public class EsercizioClassifica {
    record Studente(String nome, List<Integer> voti) {
    }

    record Posizione(String nome, double media) {
    }

    public static void main(String[] args) {
        List<Studente> studenti = List.of(
                new Studente("Luca", List.of(6, 7)),
                new Studente("Anna", List.of(9, 8)),
                new Studente("Ugo", List.of()),
                new Studente("Sara", List.of(7, 6)));

        Comparator<Posizione> perMedia = Comparator.comparingDouble(Posizione::media);

        studenti.stream()
                .filter(s -> !s.voti().isEmpty())
                .map(s -> new Posizione(s.nome(),
                        s.voti().stream().mapToInt(v -> v).average().orElseThrow()))
                .sorted(perMedia.reversed().thenComparing(Posizione::nome))
                .forEach(System.out::println);
    }
}
```
