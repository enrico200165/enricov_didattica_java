# 013 - File e input/output: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Il primo è interpretato come sequenza di caratteri con una codifica; il secondo è una sequenza di byte con un formato proprio.  
2. La regola che trasforma caratteri in byte e viceversa.  
3. Alla cartella di lavoro del programma.  
4. `readAllLines` per file piccoli; `BufferedReader` per file grandi o elaborazione riga per riga.  
5. `null`.  
6. I dati nel buffer potrebbero non arrivare nel file, e la risorsa resta occupata.  
7. Con le opzioni `CREATE` e `APPEND`, o con un `FileWriter` aperto in modalità di aggiunta.  
8. Il file potrebbe non essere leggibile su un computer configurato diversamente, o non essere accettato da `parseDouble`.  
9. La situazione può cambiare dopo il controllo, e possono verificarsi altri errori.  
10. Dipendenza dalle classi e rischi di sicurezza con dati non affidabili.  

## E013.1

```java
// File: EsercizioNumeri.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EsercizioNumeri {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("numeri.txt");
        List<String> righe = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            righe.add(Integer.toString(i));
        }
        Files.write(file, righe);

        int somma = 0;
        for (String r : Files.readAllLines(file)) {
            somma += Integer.parseInt(r);
        }
        System.out.println(somma);   // 210
    }
}
```

## E013.2

```java
// File: EsercizioConta.java
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EsercizioConta {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("testo.txt");
        Files.writeString(file, "uno due tre\n\nquattro  cinque\n");

        int righe = 0;
        int parole = 0;
        int caratteri = 0;
        try (BufferedReader in = Files.newBufferedReader(file)) {
            String riga;
            while ((riga = in.readLine()) != null) {
                righe++;
                caratteri += riga.length();
                if (!riga.isBlank()) {
                    parole += riga.strip().split("\\s+").length;
                }
            }
        }
        System.out.println(righe + " " + parole + " " + caratteri);   // 3 5 26
    }
}
```

`length` conta le unità `char`: per i simboli fuori dal piano Unicode di base, come molte emoji, il conteggio è 2.

## E013.3

```java
// File: EsercizioFiltro.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EsercizioFiltro {
    static void filtra(Path origine, Path destinazione, String parola) throws IOException {
        if (Files.exists(destinazione) && Files.isSameFile(origine, destinazione)) {
            throw new IllegalArgumentException("origine e destinazione coincidono");
        }
        try (BufferedReader in = Files.newBufferedReader(origine);
             BufferedWriter out = Files.newBufferedWriter(destinazione)) {
            String riga;
            while ((riga = in.readLine()) != null) {
                if (riga.contains(parola)) {
                    out.write(riga);
                    out.newLine();
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path a = Path.of("log.txt");
        Path b = Path.of("errori.txt");
        Files.writeString(a, "ok\nERRORE disco\nok\nERRORE rete\n");
        filtra(a, b, "ERRORE");
        System.out.println(Files.readAllLines(b));
    }
}
```

La ricerca trova la sequenza di caratteri anche all'interno di una parola più lunga.

## E013.4

```java
// File: EsercizioDiario.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class EsercizioDiario {
    static class Diario {
        private final Path file;

        Diario(Path file) {
            this.file = file;
        }

        void aggiungi(String messaggio) throws IOException {
            if (messaggio.contains("\n") || messaggio.contains("\r")) {
                throw new IllegalArgumentException("un messaggio sta su una riga");
            }
            Files.writeString(file, messaggio + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }

        List<String> ultimi(int quanti) throws IOException {
            if (!Files.exists(file)) {
                return List.of();
            }
            List<String> righe = Files.readAllLines(file);
            return righe.subList(Math.max(0, righe.size() - quanti), righe.size());
        }
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("diario.txt");
        Files.deleteIfExists(file);
        Diario d = new Diario(file);
        for (String m : List.of("a", "b", "c", "d")) {
            d.aggiungi(m);
        }
        System.out.println(d.ultimi(3));   // [b, c, d]
    }
}
```

`subList(da, a)` restituisce la parte della lista dall'indice `da` incluso ad `a` escluso. Per un diario molto grande converrebbe non caricare tutte le righe.

## E013.5

```java
// File: EsercizioVotiFile.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EsercizioVotiFile {
    static List<Integer> leggi(Path file) throws IOException {
        List<Integer> voti = new ArrayList<>();
        List<String> righe = Files.readAllLines(file);
        for (int i = 0; i < righe.size(); i++) {
            String testo = righe.get(i).strip();
            if (testo.isEmpty()) {
                continue;
            }
            try {
                int v = Integer.parseInt(testo);
                if (v < 1 || v > 10) {
                    System.out.println("riga " + (i + 1) + ": fuori intervallo");
                } else {
                    voti.add(v);
                }
            } catch (NumberFormatException e) {
                System.out.println("riga " + (i + 1) + ": non è un intero");
            }
        }
        return voti;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("voti.txt");
        Files.writeString(file, "7\n\notto\n12\n9\n");
        System.out.println(leggi(file));   // [7, 9]
    }
}
```

## E013.6

```java
// File: EsercizioRubrica.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EsercizioRubrica {
    static void salva(Path file, Map<String, String> rubrica) throws IOException {
        List<String> righe = new ArrayList<>();
        for (Map.Entry<String, String> e : rubrica.entrySet()) {
            controlla(e.getKey());
            controlla(e.getValue());
            righe.add(e.getKey() + ";" + e.getValue());
        }
        Files.write(file, righe);
    }

    private static void controlla(String s) {
        if (s.contains(";") || s.contains("\n") || s.contains("\r")) {
            throw new IllegalArgumentException("carattere non ammesso in: " + s);
        }
    }

    static Map<String, String> carica(Path file) throws IOException {
        Map<String, String> rubrica = new TreeMap<>();
        for (String riga : Files.readAllLines(file)) {
            String[] campi = riga.split(";", -1);
            if (campi.length != 2 || rubrica.put(campi[0], campi[1]) != null) {
                throw new IOException("riga errata o nome ripetuto: " + riga);
            }
        }
        return rubrica;
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("rubrica.csv");
        salva(file, new TreeMap<>(Map.of("Luca", "222", "Anna", "111")));
        System.out.println(carica(file));   // {Anna=111, Luca=222}
    }
}
```

## E013.7

La soluzione è autonoma: usa un record ridotto, con nome e media.

```java
// File: EsercizioTollerante.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class EsercizioTollerante {
    record Studente(String nome, double media) {
    }

    record Esito(List<Studente> studenti, List<String> errori) {
    }

    static Esito carica(Path file) throws IOException {
        List<Studente> studenti = new ArrayList<>();
        List<String> errori = new ArrayList<>();
        List<String> righe = Files.readAllLines(file);
        for (int i = 0; i < righe.size(); i++) {
            String[] campi = righe.get(i).split(";", -1);
            try {
                if (campi.length != 2 || campi[0].isBlank()) {
                    throw new IllegalArgumentException("formato errato");
                }
                studenti.add(new Studente(campi[0], Double.parseDouble(campi[1])));
            } catch (IllegalArgumentException e) {
                errori.add("riga " + (i + 1) + ": " + righe.get(i));
            }
        }
        return new Esito(studenti, errori);
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("studenti.csv");
        Files.writeString(file, "Anna;7.5\nLuca\nSara;otto\nElena;6.0\n");
        Esito esito = carica(file);
        System.out.println(esito.studenti());
        esito.errori().forEach(System.out::println);
    }
}
```

Chi usa `carica` riceve sia i dati validi sia gli errori, e non può confondere un caricamento parziale con uno completo se controlla l'elenco. Attenzione: salvando solo i dati validi sullo stesso file, le righe errate andrebbero perse.

## E013.8

```java
// File: EsercizioVendite.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class EsercizioVendite {
    record Totale(String prodotto, int quantita) {
    }

    static void riepiloga(Path origine, Path destinazione) throws IOException {
        Map<String, Integer> somme = new TreeMap<>();
        for (String riga : Files.readAllLines(origine)) {
            String[] campi = riga.split(";", -1);
            if (campi.length != 2) {
                throw new IOException("riga errata: " + riga);
            }
            try {
                somme.merge(campi[0], Integer.parseInt(campi[1].strip()), Integer::sum);
            } catch (NumberFormatException e) {
                throw new IOException("quantità errata: " + riga, e);
            }
        }

        List<Totale> totali = new ArrayList<>();
        somme.forEach((prodotto, q) -> totali.add(new Totale(prodotto, q)));
        totali.sort((a, b) -> Integer.compare(b.quantita(), a.quantita()));

        List<String> righe = new ArrayList<>();
        for (Totale t : totali) {
            righe.add(t.prodotto() + ";" + t.quantita());
        }
        Files.write(destinazione, righe);
    }

    public static void main(String[] args) throws IOException {
        Path vendite = Path.of("vendite.csv");
        Path report = Path.of("totali.csv");
        Files.writeString(vendite, "penna;5\nzaino;1\npenna;7\nquaderno;9\n");
        riepiloga(vendite, report);
        System.out.println(Files.readAllLines(report));   // [penna;12, quaderno;9, zaino;1]
    }
}
```

L'ordinamento di `List.sort` è **stabile**: a parità di quantità resta l'ordine alfabetico stabilito dalla `TreeMap`.
