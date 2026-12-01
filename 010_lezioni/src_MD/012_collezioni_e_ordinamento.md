# 012 - Collezioni e ordinamento

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- scegliere tra lista, insieme, mappa, coda e pila;  
- usare `ArrayList`, `LinkedList`, `HashSet`, `TreeSet`, `HashMap`, `TreeMap` e `ArrayDeque`;  
- scorrere e modificare in modo corretto una collezione;  
- ordinare e cercare con `Comparable` e `Comparator`;  
- spiegare il ruolo di `equals`, `hashCode` e `compareTo` nelle collezioni.  

## Prerequisiti

- Lezioni 008, 009 e 011.  

## 1. Perché non bastano gli array

Un array ha lunghezza fissa. Per aggiungere elementi, toglierli, evitare duplicati o cercare in base a una chiave bisogna scrivere codice ogni volta.

Il **Java Collections Framework**, nel package `java.util`, offre strutture pronte, generiche e collaudate.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    class Collection {
        <<interface>>
    }
    class List {
        <<interface>>
    }
    class Set {
        <<interface>>
    }
    class Queue {
        <<interface>>
    }
    class Deque {
        <<interface>>
    }
    class Map {
        <<interface>>
    }
    Collection <|-- List
    Collection <|-- Set
    Collection <|-- Queue
    Queue <|-- Deque
    List <|.. ArrayList
    List <|.. LinkedList
    Set <|.. HashSet
    Set <|.. LinkedHashSet
    Set <|.. TreeSet
    Deque <|.. ArrayDeque
    Deque <|.. LinkedList
    Map <|.. HashMap
    Map <|.. LinkedHashMap
    Map <|.. TreeMap
```

Lo schema è semplificato. `Map` **non** estende `Collection`.

| Interfaccia | Che cosa rappresenta | Duplicati | Accesso |
|---|---|---|---|
| `List<E>` | sequenza ordinata | sì | per posizione |
| `Set<E>` | insieme | no | per appartenenza |
| `Map<K,V>` | associazioni chiave-valore | chiavi uniche, valori ripetibili | per chiave |
| `Queue<E>`, `Deque<E>` | coda, coda a due estremità | sì | dagli estremi |

Si usa l'**interfaccia** come tipo della variabile e la classe solo con `new`:

```text
List<String> nomi = new ArrayList<>();
```

## 2. Liste

### Operazioni principali di `ArrayList`

```java
// File: ListaBase.java
import java.util.ArrayList;
import java.util.List;

public class ListaBase {
    public static void main(String[] args) {
        List<String> nomi = new ArrayList<>();
        System.out.println(nomi.isEmpty());       // true

        nomi.add("Anna");                         // in coda
        nomi.add("Sara");
        nomi.add(1, "Luca");                      // in posizione 1
        System.out.println(nomi);                 // [Anna, Luca, Sara]

        System.out.println(nomi.size());          // 3
        System.out.println(nomi.get(0));          // Anna
        nomi.set(0, "Marco");                     // sostituisce
        System.out.println(nomi.contains("Sara"));   // true
        System.out.println(nomi.indexOf("Sara"));    // 2
        System.out.println(nomi.indexOf("Elena"));   // -1

        nomi.remove("Luca");                      // per valore
        nomi.remove(0);                           // per posizione
        System.out.println(nomi);                 // [Sara]

        nomi.clear();
        System.out.println(nomi.size());          // 0
    }
}
```

| Operazione | Array | `ArrayList` |
|---|---|---|
| leggere | `a[i]` | `lista.get(i)` |
| scrivere | `a[i] = x` | `lista.set(i, x)` |
| aggiungere | non possibile | `lista.add(x)` |
| dimensione | `a.length` | `lista.size()` |

### La trappola di `remove` con gli interi

`List` ha due metodi: `remove(int indice)` e `remove(Object valore)`.

```java
// File: RimuoviInteri.java
import java.util.ArrayList;
import java.util.List;

public class RimuoviInteri {
    public static void main(String[] args) {
        List<Integer> numeri = new ArrayList<>(List.of(10, 20, 30, 1));

        numeri.remove(1);                        // posizione 1: toglie 20
        System.out.println(numeri);              // [10, 30, 1]

        numeri.remove(Integer.valueOf(1));       // valore 1
        System.out.println(numeri);              // [10, 30]
    }
}
```

### `ArrayList` e `LinkedList`

`ArrayList` memorizza gli elementi in un array che viene ingrandito quando serve. `LinkedList` è una **lista concatenata**: ogni nodo ha il riferimento al precedente e al successivo.

| Operazione | `ArrayList` | `LinkedList` |
|---|---|---|
| leggere l'elemento `i` | immediato | richiede di percorrere i nodi |
| aggiungere in coda | di norma immediato | immediato |
| inserire o togliere in testa | sposta gli elementi | immediato |
| inserire in mezzo, partendo dall'indice | sposta gli elementi | percorre i nodi |
| memoria | più compatta | un oggetto nodo per elemento |

**Nella maggior parte dei casi `ArrayList` è la scelta giusta.**

Usando il tipo `List`, per cambiare implementazione basta modificare il punto in cui si usa `new`.

```java
// File: StessaInterfaccia.java
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class StessaInterfaccia {
    static void riempi(List<Integer> lista) {
        for (int i = 1; i <= 5; i++) {
            lista.add(i * i);
        }
        System.out.println(lista.getClass().getSimpleName() + " " + lista);
    }

    public static void main(String[] args) {
        riempi(new ArrayList<>());
        riempi(new LinkedList<>());
    }
}
```

## 3. Scorrere una collezione

```java
// File: Scorrere.java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Scorrere {
    public static void main(String[] args) {
        List<String> nomi = new ArrayList<>(List.of("Anna", "Luca", "Sara"));

        for (String n : nomi) {                       // for-each
            System.out.print(n + " ");
        }
        System.out.println();

        for (int i = 0; i < nomi.size(); i++) {       // con indice: solo per le liste
            System.out.print(i + ":" + nomi.get(i) + " ");
        }
        System.out.println();

        Iterator<String> it = nomi.iterator();        // iteratore
        while (it.hasNext()) {
            System.out.print(it.next() + " ");
        }
        System.out.println();

        nomi.forEach(n -> System.out.print(n + " ")); // con una lambda (lezione 018)
        System.out.println();
    }
}
```

Un **iteratore** è un oggetto che percorre una collezione: `hasNext()` dice se ci sono altri elementi, `next()` restituisce il successivo. Il `for-each` usa un iteratore.

### Rimuovere durante la scansione

Modificare la collezione con i suoi metodi mentre la si scorre con un `for-each` è un errore: spesso genera `ConcurrentModificationException`, ma il controllo non è garantito.

```text
for (String n : nomi) {
    if (n.startsWith("L")) {
        nomi.remove(n);          // ERRORE
    }
}
```

Le soluzioni corrette:

```java
// File: Rimozione.java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Rimozione {
    public static void main(String[] args) {
        List<Integer> a = new ArrayList<>(List.of(1, 2, 4, 5, 6));
        Iterator<Integer> it = a.iterator();
        while (it.hasNext()) {
            if (it.next() % 2 == 0) {
                it.remove();                      // rimozione tramite l'iteratore
            }
        }
        System.out.println(a);                    // [1, 5]

        List<Integer> b = new ArrayList<>(List.of(1, 2, 4, 5, 6));
        b.removeIf(n -> n % 2 == 0);              // più breve
        System.out.println(b);                    // [1, 5]
    }
}
```

## 4. Liste non modificabili e copie

```java
// File: NonModificabili.java
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class NonModificabili {
    public static void main(String[] args) {
        List<String> fissa = List.of("a", "b");
        try {
            fissa.add("c");
        } catch (UnsupportedOperationException e) {
            System.out.println("List.of non è modificabile");
        }

        List<String> originale = new ArrayList<>(fissa);
        List<String> copia = List.copyOf(originale);                     // copia non modificabile
        List<String> vista = Collections.unmodifiableList(originale);    // vista in sola lettura
        originale.add("c");
        System.out.println(copia);        // [a, b]
        System.out.println(vista);        // [a, b, c]

        List<String> daArray = Arrays.asList("x", "y");    // dimensione fissa
        daArray.set(0, "z");                               // permesso
        System.out.println(daArray);                       // [z, y]
    }
}
```

| Creazione | Modificabile? |
|---|---|
| `new ArrayList<>(altra)` | sì; è una nuova lista con gli stessi riferimenti |
| `List.of(...)` | no; non accetta `null` |
| `List.copyOf(c)` | no; non risente delle modifiche successive a `c` |
| `Collections.unmodifiableList(l)` | no tramite la vista, che però mostra le modifiche a `l` |
| `Arrays.asList(...)` | si può sostituire, non aggiungere né togliere |

Le copie sono **superficiali**: copiano i riferimenti, non gli oggetti.

Per proteggere una collezione interna a una classe si restituisce `List.copyOf(lista)`.

## 5. Insiemi

Un `Set` non contiene duplicati. `add` restituisce `false` se l'elemento c'è già.

```java
// File: InsiemeBase.java
import java.util.HashSet;
import java.util.Set;

public class InsiemeBase {
    public static void main(String[] args) {
        Set<String> iscritti = new HashSet<>();
        System.out.println(iscritti.add("Anna"));        // true
        System.out.println(iscritti.add("Luca"));        // true
        System.out.println(iscritti.add("Anna"));        // false
        System.out.println(iscritti.size());             // 2
        System.out.println(iscritti.contains("Luca"));   // true
        iscritti.remove("Luca");
        System.out.println(iscritti);                    // [Anna]
    }
}
```

### Le tre implementazioni

```java
// File: TreInsiemi.java
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TreeSet;

public class TreInsiemi {
    public static void main(String[] args) {
        List<String> dati = List.of("pera", "mela", "uva", "mela", "kiwi");

        System.out.println(new HashSet<>(dati));        // ordine non garantito
        System.out.println(new LinkedHashSet<>(dati));  // [pera, mela, uva, kiwi]
        System.out.println(new TreeSet<>(dati));        // [kiwi, mela, pera, uva]
    }
}
```

| Classe | Ordine di scansione | Quando usarla |
|---|---|---|
| `HashSet` | non garantito | scelta ordinaria |
| `LinkedHashSet` | ordine di inserimento | serve conservare l'ordine |
| `TreeSet` | ordine crescente | servono gli elementi ordinati |

`Set` non ha il metodo `get(i)`.

### Operazioni tra insiemi

```java
// File: Operazioni.java
import java.util.Set;
import java.util.TreeSet;

public class Operazioni {
    public static void main(String[] args) {
        Set<String> calcio = Set.of("Anna", "Luca", "Sara");
        Set<String> teatro = Set.of("Sara", "Elena");

        Set<String> unione = new TreeSet<>(calcio);
        unione.addAll(teatro);
        System.out.println(unione);          // [Anna, Elena, Luca, Sara]

        Set<String> intersezione = new TreeSet<>(calcio);
        intersezione.retainAll(teatro);
        System.out.println(intersezione);    // [Sara]

        Set<String> differenza = new TreeSet<>(calcio);
        differenza.removeAll(teatro);
        System.out.println(differenza);      // [Anna, Luca]
    }
}
```

Queste operazioni modificano l'insieme su cui sono chiamate, quindi prima se ne fa una copia.

### Il ruolo di `equals` e `hashCode`

`HashSet` riconosce i duplicati con `hashCode` ed `equals` (lezione 009). Un `record` li possiede già.

```java
// File: DuplicatiOggetti.java
import java.util.HashSet;
import java.util.Set;

public class DuplicatiOggetti {

    static class SenzaEquals {
        final int x;

        SenzaEquals(int x) {
            this.x = x;
        }
    }

    record ConEquals(int x) {
    }

    public static void main(String[] args) {
        Set<SenzaEquals> a = new HashSet<>();
        a.add(new SenzaEquals(1));
        a.add(new SenzaEquals(1));
        System.out.println(a.size());      // 2

        Set<ConEquals> b = new HashSet<>();
        b.add(new ConEquals(1));
        b.add(new ConEquals(1));
        System.out.println(b.size());      // 1
    }
}
```

## 6. Mappe

Una `Map<K,V>` associa a ogni **chiave** un **valore**: matricola → studente, parola → numero di occorrenze.

```java
// File: MappaBase.java
import java.util.HashMap;
import java.util.Map;

public class MappaBase {
    public static void main(String[] args) {
        Map<String, Integer> eta = new HashMap<>();
        eta.put("Anna", 17);
        eta.put("Luca", 16);
        eta.put("Anna", 18);                       // sostituisce il valore

        System.out.println(eta.size());                  // 2
        System.out.println(eta.get("Anna"));             // 18
        System.out.println(eta.get("Sara"));             // null: chiave assente
        System.out.println(eta.getOrDefault("Sara", 0)); // 0
        System.out.println(eta.containsKey("Luca"));     // true
        System.out.println(eta.containsValue(18));       // true

        eta.putIfAbsent("Luca", 99);               // non sostituisce
        System.out.println(eta.get("Luca"));       // 16

        eta.remove("Luca");
        System.out.println(eta);                   // {Anna=18}
    }
}
```

`int x = eta.get("Sara");` genera `NullPointerException`: la chiave manca e l'unboxing di `null` non è possibile.

### Scorrere una mappa

Si scorre una delle sue **viste**: le chiavi, i valori o le coppie (`Map.Entry`). Usiamo `TreeMap`, che tiene le chiavi ordinate.

```java
// File: ScorrereMappa.java
import java.util.Map;
import java.util.TreeMap;

public class ScorrereMappa {
    public static void main(String[] args) {
        Map<String, Integer> voti = new TreeMap<>();
        voti.put("Sara", 9);
        voti.put("Anna", 7);
        voti.put("Luca", 5);

        for (String nome : voti.keySet()) {
            System.out.print(nome + " ");
        }
        System.out.println();

        int somma = 0;
        for (int v : voti.values()) {
            somma += v;
        }
        System.out.println(somma);                       // 21

        for (Map.Entry<String, Integer> coppia : voti.entrySet()) {
            System.out.println(coppia.getKey() + ": " + coppia.getValue());
        }
    }
}
```

Se servono chiave e valore, usare `entrySet` evita una ricerca per ogni chiave.

### Contare le occorrenze

```java
// File: Frequenze.java
import java.util.Map;
import java.util.TreeMap;

public class Frequenze {
    public static void main(String[] args) {
        String testo = "il gatto e il cane e il topo";
        Map<String, Integer> conta = new TreeMap<>();

        for (String parola : testo.split(" ")) {
            conta.put(parola, conta.getOrDefault(parola, 0) + 1);
        }
        System.out.println(conta);    // {cane=1, e=2, gatto=1, il=3, topo=1}
    }
}
```

La stessa operazione si può scrivere con `conta.merge(parola, 1, Integer::sum);`.

### Raggruppare

Un valore può essere a sua volta una collezione. `computeIfAbsent` crea la lista la prima volta che compare una chiave.

```java
// File: Raggruppa.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Raggruppa {
    record Studente(String nome, String classe) {
    }

    public static void main(String[] args) {
        List<Studente> tutti = List.of(
                new Studente("Anna", "4A"), new Studente("Luca", "4B"),
                new Studente("Sara", "4A"));

        Map<String, List<String>> perClasse = new TreeMap<>();
        for (Studente s : tutti) {
            perClasse.computeIfAbsent(s.classe(), c -> new ArrayList<>()).add(s.nome());
        }
        System.out.println(perClasse);    // {4A=[Anna, Sara], 4B=[Luca]}
    }
}
```

`HashMap`, `LinkedHashMap` e `TreeMap` si differenziano per l'ordine, come i corrispondenti insiemi.

## 7. Code e pile

`ArrayDeque` è una coda a due estremità e si può usare come **coda** o come **pila**. Non accetta `null`.

| Struttura | Regola | Operazioni |
|---|---|---|
| coda (FIFO) | primo entrato, primo uscito | `offer` (aggiunge), `poll` (estrae), `peek` (guarda) |
| pila (LIFO) | ultimo entrato, primo uscito | `push`, `pop`, `peek` |

```java
// File: CodaSportello.java
import java.util.ArrayDeque;
import java.util.Queue;

public class CodaSportello {
    public static void main(String[] args) {
        Queue<String> coda = new ArrayDeque<>();
        coda.offer("Anna");
        coda.offer("Luca");
        coda.offer("Sara");

        System.out.println("prossimo: " + coda.peek());   // Anna

        while (!coda.isEmpty()) {
            System.out.println("servo " + coda.poll());
        }
        System.out.println(coda.poll());                  // null: coda vuota
    }
}
```

```java
// File: Parentesi.java
import java.util.ArrayDeque;
import java.util.Deque;

public class Parentesi {

    static boolean bilanciate(String s) {
        Deque<Character> pila = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(' || c == '[') {
                pila.push(c);
            } else if (c == ')' || c == ']') {
                char attesa = c == ')' ? '(' : '[';
                if (pila.isEmpty() || pila.pop() != attesa) {
                    return false;
                }
            }
        }
        return pila.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(bilanciate("a[(b)]"));   // true
        System.out.println(bilanciate("([)]"));     // false
        System.out.println(bilanciate("(("));       // false
    }
}
```

Per una pila è preferibile `ArrayDeque` alla vecchia classe `Stack`.

`PriorityQueue` estrae sempre l'elemento **minore** secondo l'ordinamento:

```java
// File: Priorita.java
import java.util.PriorityQueue;

public class Priorita {
    public static void main(String[] args) {
        PriorityQueue<Integer> urgenze = new PriorityQueue<>();
        urgenze.add(5);
        urgenze.add(1);
        urgenze.add(3);
        while (!urgenze.isEmpty()) {
            System.out.print(urgenze.poll() + " ");    // 1 3 5
        }
        System.out.println();
    }
}
```

L'ordine è garantito estraendo con `poll`, non scorrendo la coda con un `for-each`.

## 8. Ordinare

### Ordine naturale

```java
// File: OrdinaBase.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrdinaBase {
    public static void main(String[] args) {
        List<Integer> n = new ArrayList<>(List.of(5, 2, 9, 1));
        Collections.sort(n);
        System.out.println(n);                           // [1, 2, 5, 9]
        System.out.println(Collections.max(n));          // 9
        System.out.println(Collections.binarySearch(n, 5));   // 2 (lista ordinata)
        Collections.reverse(n);
        System.out.println(n);                           // [9, 5, 2, 1]
        Collections.shuffle(n);                          // ordine casuale
        n.sort(null);                                    // null: ordine naturale
        System.out.println(n);                           // [1, 2, 5, 9]
    }
}
```

Per ordinare oggetti propri secondo l'ordine naturale, la classe implementa `Comparable` (lezione 008).

```java
// File: Persone.java
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Persone {
    record Persona(String cognome, String nome) implements Comparable<Persona> {
        @Override
        public int compareTo(Persona altra) {
            int c = cognome.compareTo(altra.cognome);
            return c != 0 ? c : nome.compareTo(altra.nome);
        }
    }

    public static void main(String[] args) {
        List<Persona> elenco = new ArrayList<>(List.of(
                new Persona("Rossi", "Luca"), new Persona("Bianchi", "Sara"),
                new Persona("Rossi", "Anna")));
        Collections.sort(elenco);
        elenco.forEach(System.out::println);
    }
}
```

`System.out::println` è un **riferimento a metodo**, spiegato nella lezione 018.

### Criteri con `Comparator`

`Comparator` offre metodi per costruire criteri senza scrivere una classe.

```java
// File: Criteri.java
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Criteri {
    record Alunno(String nome, String classe, double media) {
    }

    public static void main(String[] args) {
        List<Alunno> v = new ArrayList<>(List.of(
                new Alunno("Sara", "4B", 8.0), new Alunno("Anna", "4A", 7.0),
                new Alunno("Luca", "4A", 8.0)));

        v.sort(Comparator.comparing(Alunno::nome));
        System.out.println(nomi(v));                         // Anna Luca Sara

        v.sort(Comparator.comparingDouble(Alunno::media).reversed()
                         .thenComparing(Alunno::nome));
        System.out.println(nomi(v));                         // Luca Sara Anna

        v.sort(Comparator.comparing(Alunno::classe)
                         .thenComparing(Alunno::nome));
        System.out.println(nomi(v));                         // Anna Luca Sara
    }

    static String nomi(List<Alunno> v) {
        StringBuilder sb = new StringBuilder();
        for (Alunno a : v) {
            sb.append(a.nome()).append(' ');
        }
        return sb.toString().strip();
    }
}
```

`Alunno::nome` indica il metodo da usare per estrarre il dato da confrontare. `reversed()` inverte il criterio costruito **fino a quel punto**; `thenComparing` aggiunge un criterio per i casi di parità.

### `TreeSet` e `TreeMap` usano il confronto

Nelle strutture ordinate, due elementi sono considerati **lo stesso** se il confronto restituisce **zero**, indipendentemente da `equals`.

```java
// File: TrappolaTreeSet.java
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;

public class TrappolaTreeSet {
    public static void main(String[] args) {
        Set<String> perLunghezza = new TreeSet<>(Comparator.comparingInt(String::length));
        perLunghezza.add("uva");
        perLunghezza.add("noi");          // stessa lunghezza: considerato duplicato
        perLunghezza.add("pera");
        System.out.println(perLunghezza);   // [uva, pera]
    }
}
```

Per questo conviene che l'ordinamento sia **coerente con `equals`**. Qui si risolve con un secondo criterio: `.thenComparing(Comparator.naturalOrder())`.

## 9. Scegliere la collezione

| Esigenza | Scelta |
|---|---|
| elenco con ordine di inserimento e accesso per posizione | `ArrayList` |
| evitare duplicati, controllare spesso se un elemento c'è | `HashSet` |
| insieme sempre ordinato | `TreeSet` |
| cercare un dato a partire da una chiave | `HashMap` |
| mappa con chiavi ordinate | `TreeMap` |
| servire nell'ordine di arrivo | `ArrayDeque` come coda |
| annullare le ultime operazioni | `ArrayDeque` come pila |
| servire prima il più urgente | `PriorityQueue` |

In una `ArrayList`, `contains` controlla gli elementi uno per uno. In un `HashSet`, con un buon `hashCode`, la ricerca richiede in media un tempo che non cresce con il numero di elementi. Nelle strutture ad albero (`TreeSet`, `TreeMap`) il tempo cresce con il logaritmo del numero di elementi.

Documentazione: Collections Framework Overview: <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/util/doc-files/coll-overview.html>.

## 10. Un esempio completo

```java
// File: Rubrica.java
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Rubrica {
    private final Map<String, String> numeri = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public boolean aggiungi(String nome, String telefono) {
        return numeri.putIfAbsent(nome, telefono) == null;
    }

    public String cerca(String nome) {
        return numeri.get(nome);                       // null se assente
    }

    public boolean elimina(String nome) {
        return numeri.remove(nome) != null;
    }

    public List<String> nomiCheInizianoCon(String prefisso) {
        List<String> trovati = new ArrayList<>();
        for (String nome : numeri.keySet()) {
            if (nome.toLowerCase().startsWith(prefisso.toLowerCase())) {
                trovati.add(nome);
            }
        }
        return trovati;
    }

    public static void main(String[] args) {
        Rubrica r = new Rubrica();
        System.out.println(r.aggiungi("Luca", "333-222"));     // true
        System.out.println(r.aggiungi("anna", "333-111"));     // true
        System.out.println(r.aggiungi("Anna", "000-000"));     // false
        r.aggiungi("Alberto", "333-333");
        System.out.println(r.cerca("ANNA"));                   // 333-111
        System.out.println(r.nomiCheInizianoCon("a"));         // [Alberto, anna]
        System.out.println(r.elimina("Marco"));                // false
    }
}
```

I numeri di telefono sono inventati.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| modificare la collezione dentro un `for-each` | `ConcurrentModificationException` o risultati errati | `Iterator.remove` o `removeIf` |
| `remove(1)` su `List<Integer>` volendo togliere il valore | toglie per posizione | `remove(Integer.valueOf(1))` |
| `int x = mappa.get(chiave)` con chiave assente | `NullPointerException` | `getOrDefault` o controllo |
| modificare `List.of(...)` | `UnsupportedOperationException` | creare `new ArrayList<>(...)` |
| classe senza `equals` e `hashCode` in `HashSet` | duplicati non riconosciuti | ridefinirli |
| oggetto non confrontabile in `TreeSet` | `ClassCastException` | `Comparable` o `Comparator` |
| aspettarsi un ordine da `HashMap` | ordine non garantito | `LinkedHashMap` o `TreeMap` |
| modificare una chiave già inserita | la chiave non si trova più | chiavi immutabili |
| `lista.length` | errore di compilazione | `lista.size()` |

## Domande di verifica

1. Quali sono le differenze tra `List`, `Set` e `Map`?  
2. Perché conviene dichiarare una variabile come `List` e non come `ArrayList`?  
3. Quando `LinkedList` può essere preferibile?  
4. Come si rimuovono elementi durante una scansione?  
5. Che differenza c'è tra `List.copyOf` e `Collections.unmodifiableList`?  
6. Come fa un `HashSet` a riconoscere un duplicato? E un `TreeSet`?  
7. Che cosa restituisce `get` per una chiave assente?  
8. Qual è la differenza tra una coda e una pila?  
9. A che cosa serve `thenComparing`?  

## Esercizi

Le soluzioni sono in `012_collezioni_e_ordinamento_soluzioni.md`.

### Base

- **E012.1** Creare una lista di voti, calcolare media, minimo e massimo. Gestire la lista vuota.  
- **E012.2** Da una lista di nomi con ripetizioni ottenere i nomi distinti in ordine alfabetico.  
- **E012.3** Togliere da una lista di stringhe tutte quelle vuote o fatte solo di spazi.  
- **E012.4** Con una mappa associare tre capitali ai rispettivi Paesi e cercare un Paese presente e uno assente.  

### Intermedio

- **E012.5** Contare le occorrenze di ogni carattere non spazio in una frase.  
- **E012.6** Simulare la funzione "annulla" di un editor con una pila di stringhe.  
- **E012.7** Date due liste, produrre gli elementi comuni senza duplicati, conservando l'ordine della prima.  
- **E012.8** Ordinare prodotti per categoria, poi per prezzo decrescente, poi per nome.  

### Avanzato

- **E012.9** Realizzare un catalogo di libri con chiave ISBN: inserimento senza sovrascrittura, ricerca, rimozione, elenco ordinato per titolo e raggruppamento per autore.  
- **E012.10** Trovare le tre parole più frequenti in un testo, in ordine di frequenza decrescente e, a parità, alfabetico.  
