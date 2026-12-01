# 012 - Collezioni e ordinamento: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. `List`: sequenza con posizioni e duplicati; `Set`: senza duplicati; `Map`: associazioni da chiavi uniche a valori.  
2. Il codice dipende solo dal contratto e l'implementazione si può cambiare in un punto.  
3. Quando servono molte operazioni alle estremità o tramite un iteratore già posizionato. Per una coda o una pila di solito è comunque adatto `ArrayDeque`.  
4. Con `Iterator.remove` o con `removeIf`.  
5. Il primo crea una copia non modificabile; il secondo una vista che mostra le modifiche all'originale.  
6. `HashSet` con `hashCode` ed `equals`; `TreeSet` con il risultato zero del confronto.  
7. `null`.  
8. La coda estrae il primo inserito, la pila l'ultimo.  
9. A stabilire l'ordine tra elementi equivalenti per il criterio precedente.  

## E012.1

```java
// File: EsercizioVoti.java
import java.util.Collections;
import java.util.List;

public class EsercizioVoti {
    static void analizza(List<Integer> voti) {
        if (voti.isEmpty()) {
            System.out.println("nessun voto");
            return;
        }
        int somma = 0;
        for (int v : voti) {
            somma += v;
        }
        System.out.println("media " + (double) somma / voti.size()
                + ", min " + Collections.min(voti) + ", max " + Collections.max(voti));
    }

    public static void main(String[] args) {
        analizza(List.of(6, 9, 5, 8));
        analizza(List.of());
    }
}
```

## E012.2, E012.3 e E012.4

```java
// File: EsercizioPrimi.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

public class EsercizioPrimi {
    public static void main(String[] args) {
        System.out.println(new TreeSet<>(List.of("Sara", "Anna", "Sara", "Luca")));

        List<String> testi = new ArrayList<>(List.of("a", "", "  ", "b"));
        testi.removeIf(String::isBlank);
        System.out.println(testi);                              // [a, b]

        Map<String, String> capitali = Map.of(
                "Italia", "Roma", "Francia", "Parigi", "Spagna", "Madrid");
        System.out.println(capitali.get("Italia"));             // Roma
        System.out.println(capitali.getOrDefault("Cile", "non presente"));
    }
}
```

`Map.of` crea una mappa non modificabile.

## E012.5

```java
// File: EsercizioCaratteri.java
import java.util.Map;
import java.util.TreeMap;

public class EsercizioCaratteri {
    public static void main(String[] args) {
        Map<Character, Integer> conta = new TreeMap<>();
        for (char c : "anna e sara".toCharArray()) {
            if (!Character.isWhitespace(c)) {
                conta.merge(c, 1, Integer::sum);
            }
        }
        System.out.println(conta);   // {a=4, e=1, n=2, r=1, s=1}
    }
}
```

`merge` inserisce 1 se la chiave manca; altrimenti somma 1 al valore presente.

## E012.6

```java
// File: EsercizioAnnulla.java
import java.util.ArrayDeque;
import java.util.Deque;

public class EsercizioAnnulla {
    static class Editor {
        private String testo = "";
        private final Deque<String> precedenti = new ArrayDeque<>();

        void scrivi(String s) {
            precedenti.push(testo);
            testo += s;
        }

        boolean annulla() {
            if (precedenti.isEmpty()) {
                return false;
            }
            testo = precedenti.pop();
            return true;
        }
    }

    public static void main(String[] args) {
        Editor e = new Editor();
        e.scrivi("Ciao");
        e.scrivi(" mondo");
        e.annulla();
        System.out.println(e.testo);       // Ciao
        e.annulla();
        System.out.println(e.annulla());   // false
    }
}
```

Poiché le stringhe sono immutabili, basta conservare i riferimenti alle versioni precedenti.

## E012.7

```java
// File: EsercizioComuni.java
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class EsercizioComuni {
    static <T> List<T> comuni(List<T> a, List<T> b) {
        Set<T> risultato = new LinkedHashSet<>(a);
        risultato.retainAll(new HashSet<>(b));
        return new ArrayList<>(risultato);
    }

    public static void main(String[] args) {
        System.out.println(comuni(List.of(5, 3, 5, 1, 9), List.of(9, 5, 7)));   // [5, 9]
    }
}
```

## E012.8

```java
// File: EsercizioProdotti.java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EsercizioProdotti {
    record Prodotto(String categoria, String nome, double prezzo) {
    }

    public static void main(String[] args) {
        List<Prodotto> p = new ArrayList<>(List.of(
                new Prodotto("scuola", "penna", 1.0),
                new Prodotto("casa", "lampada", 20.0),
                new Prodotto("scuola", "zaino", 30.0),
                new Prodotto("scuola", "matita", 1.0)));

        Comparator<Prodotto> perCategoria = Comparator.comparing(Prodotto::categoria);
        Comparator<Prodotto> perPrezzoDecrescente =
                Comparator.comparingDouble(Prodotto::prezzo).reversed();

        p.sort(perCategoria.thenComparing(perPrezzoDecrescente)
                           .thenComparing(Prodotto::nome));
        p.forEach(System.out::println);
    }
}
```

Costruire separatamente il criterio decrescente evita che `reversed()` inverta anche la categoria.

## E012.9

```java
// File: EsercizioCatalogo.java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EsercizioCatalogo {
    record Libro(String isbn, String titolo, String autore) {
    }

    static class Catalogo {
        private final Map<String, Libro> perIsbn = new HashMap<>();

        boolean aggiungi(Libro l) {
            return perIsbn.putIfAbsent(l.isbn(), l) == null;
        }

        Libro cerca(String isbn) {
            return perIsbn.get(isbn);
        }

        boolean rimuovi(String isbn) {
            return perIsbn.remove(isbn) != null;
        }

        List<Libro> perTitolo() {
            List<Libro> elenco = new ArrayList<>(perIsbn.values());
            elenco.sort(Comparator.comparing(Libro::titolo).thenComparing(Libro::isbn));
            return elenco;
        }

        Map<String, List<Libro>> perAutore() {
            Map<String, List<Libro>> gruppi = new TreeMap<>();
            for (Libro l : perTitolo()) {
                gruppi.computeIfAbsent(l.autore(), a -> new ArrayList<>()).add(l);
            }
            return gruppi;
        }
    }

    public static void main(String[] args) {
        Catalogo c = new Catalogo();
        c.aggiungi(new Libro("X1", "Emma", "Austen"));
        c.aggiungi(new Libro("X2", "Iliade", "Omero"));
        c.aggiungi(new Libro("X3", "Persuasione", "Austen"));
        System.out.println(c.aggiungi(new Libro("X1", "Altro", "Altro")));   // false
        System.out.println(c.cerca("X2").titolo());                          // Iliade
        c.perTitolo().forEach(l -> System.out.println(l.titolo()));
        System.out.println(c.perAutore().keySet());                          // [Austen, Omero]
        System.out.println(c.rimuovi("X9"));                                 // false
    }
}
```

I codici ISBN dell'esempio sono segnaposto. La mappa è indicizzata per l'operazione più frequente, la ricerca per codice.

## E012.10

```java
// File: EsercizioTopTre.java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EsercizioTopTre {
    static List<String> piuFrequenti(String testo, int quante) {
        Map<String, Integer> conta = new HashMap<>();
        for (String parola : testo.toLowerCase().split("[^\\p{L}]+")) {
            if (!parola.isEmpty()) {
                conta.merge(parola, 1, Integer::sum);
            }
        }

        List<Map.Entry<String, Integer>> voci = new ArrayList<>(conta.entrySet());
        Comparator<Map.Entry<String, Integer>> perFrequenza =
                (a, b) -> Integer.compare(b.getValue(), a.getValue());
        voci.sort(perFrequenza.thenComparing(
                (a, b) -> a.getKey().compareTo(b.getKey())));

        List<String> risultato = new ArrayList<>();
        for (int i = 0; i < Math.min(quante, voci.size()); i++) {
            risultato.add(voci.get(i).getKey());
        }
        return risultato;
    }

    public static void main(String[] args) {
        String testo = "Il cane e il gatto. Il topo, il cane e basta.";
        System.out.println(piuFrequenti(testo, 3));   // [il, cane, e]
    }
}
```

L'espressione `[^\p{L}]+` separa il testo dove compaiono caratteri che non sono lettere.
