# 013 - File e input/output

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- rappresentare percorsi con `Path`;  
- creare, controllare, copiare ed eliminare file e cartelle;  
- scrivere e leggere file di testo, interi o riga per riga;  
- chiudere correttamente le risorse e gestire gli errori di input/output;  
- salvare e ricaricare oggetti in un file di testo strutturato (CSV semplice);  
- distinguere file di testo e file binari.  

## Prerequisiti

- Lezioni 010 e 012.  

## 1. Concetti di base

I dati nelle variabili si perdono quando il programma termina. Per conservarli (**persistenza**) si possono usare i file.

L'input/output è organizzato in **flussi** (*stream*): sequenze di dati che entrano nel programma o ne escono.

| | Testo | Binario |
|---|---|---|
| contenuto | caratteri | byte |
| classi di base | `Reader`, `Writer` | `InputStream`, `OutputStream` |
| leggibile con un editor | sì | in genere no |
| esempi | `.txt`, `.csv`, `.java` | immagini, file `.class` |

Per trasformare caratteri in byte serve una **codifica**. La codifica più usata è **UTF-8**. In Java 21 è quella predefinita per la lettura e la scrittura dei file; indicarla in modo esplicito rende comunque chiara l'intenzione. Se un file è stato scritto con una codifica e viene letto con un'altra, le lettere accentate risultano errate o la lettura fallisce.

> Gli *stream* di questa lezione (flussi di input/output) non vanno confusi con la *Stream API* della lezione 018.

## 2. Percorsi: `Path`

La classe `java.nio.file.Path` rappresenta un percorso. Si crea con `Path.of`. Un `Path` può riferirsi a qualcosa che **non esiste**.

```java
// File: Percorsi.java
import java.nio.file.Path;

public class Percorsi {
    public static void main(String[] args) {
        Path p = Path.of("dati", "classi", "quarta.txt");

        System.out.println(p.getFileName());         // quarta.txt
        System.out.println(p.getParent());           // dati/classi (in Windows con \)
        System.out.println(p.isAbsolute());          // false
        System.out.println(p.toAbsolutePath());      // dipende dalla cartella di lavoro

        Path cartella = Path.of("dati");
        System.out.println(cartella.resolve("voti.csv"));   // dati/voti.csv
    }
}
```

- Un percorso **assoluto** parte dalla radice del file system.  
- Un percorso **relativo** è interpretato rispetto alla **cartella di lavoro**, cioè di norma la cartella da cui si avvia il programma. Con un IDE spesso è la cartella del progetto.  

Passando a `Path.of` i nomi separati, non si scrivono a mano i separatori e il programma resta portabile. Evitare percorsi come `C:\\Utenti\\...` scritti nel codice.

La vecchia classe `java.io.File` si incontra ancora in molto codice. `file.toPath()` e `path.toFile()` convertono da una all'altra.

## 3. Operazioni con `Files`

La classe di utilità `java.nio.file.Files` contiene metodi statici per lavorare con file e cartelle. Quasi tutti possono generare `IOException`.

```java
// File: Gestione.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class Gestione {
    public static void main(String[] args) throws IOException {
        Path cartella = Path.of("prova", "interna");
        Files.createDirectories(cartella);                  // crea anche le cartelle mancanti
        System.out.println(Files.isDirectory(cartella));    // true

        Path file = cartella.resolve("note.txt");
        Files.writeString(file, "prima riga\n");
        System.out.println(Files.exists(file));             // true
        System.out.println(Files.size(file));               // 11 byte

        Path copia = cartella.resolve("copia.txt");
        Files.copy(file, copia, StandardCopyOption.REPLACE_EXISTING);

        Path spostato = cartella.resolve("archivio.txt");
        Files.move(copia, spostato, StandardCopyOption.REPLACE_EXISTING);
        System.out.println(Files.exists(copia));            // false

        Files.delete(spostato);
        Files.delete(file);
        System.out.println(Files.deleteIfExists(file));     // false: già eliminato
        Files.delete(cartella);                             // deve essere vuota
        Files.delete(cartella.getParent());
    }
}
```

Qui `main` dichiara `throws IOException` per tenere breve l'esempio. In un programma per un utente l'errore va gestito.

**Attenzione:** `delete` elimina davvero, senza passare dal cestino.

### Elencare una cartella

```java
// File: Elenco.java
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Elenco {
    public static void main(String[] args) throws IOException {
        Path cartella = Files.createTempDirectory("lezione");
        Files.writeString(cartella.resolve("b.txt"), "b");
        Files.writeString(cartella.resolve("a.txt"), "a");
        Files.writeString(cartella.resolve("c.csv"), "c");

        List<String> nomi = new ArrayList<>();
        try (DirectoryStream<Path> voci = Files.newDirectoryStream(cartella, "*.txt")) {
            for (Path voce : voci) {
                nomi.add(voce.getFileName().toString());
            }
        }
        Collections.sort(nomi);          // l'ordine di elencazione non è garantito
        System.out.println(nomi);        // [a.txt, b.txt]
    }
}
```

`createTempDirectory` crea una cartella con un nome nuovo nell'area dei file temporanei: è utile per le prove.

## 4. File piccoli: tutto in una volta

```java
// File: TuttoInsieme.java
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TuttoInsieme {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("nomi.txt");

        // scrittura: crea il file o ne sostituisce il contenuto
        Files.write(file, List.of("Anna", "Luca", "Niccolò"), StandardCharsets.UTF_8);

        // lettura come elenco di righe
        List<String> righe = Files.readAllLines(file, StandardCharsets.UTF_8);
        System.out.println(righe.size());      // 3
        System.out.println(righe.get(2));      // Niccolò

        // lettura come un'unica stringa
        String tutto = Files.readString(file);
        System.out.print(tutto);
    }
}
```

| Metodo | Effetto |
|---|---|
| `Files.writeString(p, testo)` | scrive una stringa |
| `Files.write(p, righe)` | scrive un elenco di righe |
| `Files.readString(p)` | legge tutto in una stringa |
| `Files.readAllLines(p)` | legge tutte le righe in una lista |

Sono comodi per file **piccoli**: tutto il contenuto sta in memoria.

### Aggiungere in coda

Per impostazione predefinita la scrittura **cancella** il contenuto precedente. Le opzioni di apertura modificano questo comportamento.

```java
// File: InCoda.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class InCoda {
    public static void main(String[] args) throws IOException {
        Path registro = Path.of("registro.log");
        Files.deleteIfExists(registro);

        for (String evento : new String[] {"avvio", "salvataggio", "chiusura"}) {
            Files.writeString(registro, evento + System.lineSeparator(),
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        }
        System.out.println(Files.readAllLines(registro));   // [avvio, salvataggio, chiusura]
    }
}
```

`System.lineSeparator()` restituisce il separatore di riga del sistema.

## 5. Riga per riga: `BufferedReader` e `BufferedWriter`

Per file grandi, o quando le righe si elaborano una alla volta, si usa un flusso con **buffer**, cioè un'area di memoria che riduce il numero di accessi al disco.

```java
// File: RigaPerRiga.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class RigaPerRiga {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("quadrati.txt");

        try (BufferedWriter out = Files.newBufferedWriter(file)) {
            for (int i = 1; i <= 100; i++) {
                out.write(Integer.toString(i * i));
                out.newLine();
            }
        }                                           // qui il file viene chiuso

        long somma = 0;
        int righe = 0;
        try (BufferedReader in = Files.newBufferedReader(file)) {
            String riga;
            while ((riga = in.readLine()) != null) {   // null: fine del file
                somma += Long.parseLong(riga);
                righe++;
            }
        }
        System.out.println(righe + " righe, somma " + somma);   // 100 righe, somma 338350
    }
}
```

- `readLine` restituisce la riga **senza** il terminatore, oppure `null` alla fine del file.  
- La condizione `(riga = in.readLine()) != null` assegna e controlla nello stesso punto.  
- **Usare sempre `try-with-resources`.** In scrittura, senza chiusura una parte dei dati può restare nel buffer e non arrivare nel file.  

### `PrintWriter`: scrivere con `println` e `printf`

```java
// File: ConPrintWriter.java
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

public class ConPrintWriter {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("listino.txt");

        try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(file))) {
            out.println("LISTINO");
            out.printf(Locale.ROOT, "%-10s %6.2f%n", "Penna", 1.5);
            out.printf(Locale.ROOT, "%-10s %6.2f%n", "Quaderno", 2.0);
            if (out.checkError()) {
                throw new IOException("scrittura non riuscita");
            }
        }
        System.out.print(Files.readString(file));
    }
}
```

`PrintWriter` **non lancia eccezioni** durante la scrittura: per sapere se qualcosa è andato storto si usa `checkError`. Il significato di `Locale.ROOT` è spiegato nella sezione 7.

## 6. Leggere con `Scanner`

`Scanner` può leggere anche da un file ed è comodo quando il file contiene parole o numeri separati da spazi.

```java
// File: ConScanner.java
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class ConScanner {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("numeri.txt");
        Files.writeString(file, "10 20 30\n40 fine\n");

        int somma = 0;
        try (Scanner in = new Scanner(file, StandardCharsets.UTF_8)) {
            while (in.hasNext()) {
                if (in.hasNextInt()) {
                    somma += in.nextInt();
                } else {
                    System.out.println("ignorato: " + in.next());
                }
            }
        }
        System.out.println("somma: " + somma);   // 100
    }
}
```

Si usa `new Scanner(percorso, ...)`, con un `Path`. La scrittura `new Scanner("dati.txt")` **non apre il file**: analizza la stringa `"dati.txt"`.

## 7. File CSV

Un file **CSV** (*Comma-Separated Values*) contiene un record per riga, con i campi separati da un carattere. Nei paesi che usano la virgola per i decimali è frequente il `;`.

```text
nome;classe;media
Anna;4A;7.5
Luca;4B;6.0
```

Per salvare un oggetto bisogna decidere:

1. quale **separatore** usare, e che cosa fare se compare in un dato;  
2. in che formato scrivere i numeri;  
3. se c'è una riga di intestazione;  
4. che cosa fare con le righe errate.  

I numeri vanno scritti in un formato **indipendente dalle impostazioni del computer**. La concatenazione di un `double` e `Double.parseDouble` usano sempre il punto. `printf` e `String.format` senza `Locale` seguono invece le impostazioni locali: in italiano scriverebbero `7,5`, che `parseDouble` non accetta.

```java
// File: Studente.java
public record Studente(String nome, String classe, double media) {

    public Studente {
        controllaTesto(nome);
        controllaTesto(classe);
        if (media < 0 || media > 10) {
            throw new IllegalArgumentException("media non valida: " + media);
        }
    }

    private static void controllaTesto(String s) {
        if (s == null || s.isBlank() || s.contains(";")
                || s.contains("\n") || s.contains("\r")) {
            throw new IllegalArgumentException("testo non ammesso: " + s);
        }
    }

    public String inCsv() {
        return nome + ";" + classe + ";" + media;
    }

    public static Studente daCsv(String riga) {
        String[] campi = riga.split(";", -1);
        if (campi.length != 3) {
            throw new IllegalArgumentException("servono 3 campi: " + riga);
        }
        return new Studente(campi[0], campi[1], Double.parseDouble(campi[2]));
    }
}
```

```java
// File: ArchivioStudenti.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ArchivioStudenti {
    private static final String INTESTAZIONE = "nome;classe;media";

    private final Path file;

    public ArchivioStudenti(Path file) {
        this.file = file;
    }

    public void salva(List<Studente> studenti) throws IOException {
        try (BufferedWriter out = Files.newBufferedWriter(file)) {
            out.write(INTESTAZIONE);
            out.newLine();
            for (Studente s : studenti) {
                out.write(s.inCsv());
                out.newLine();
            }
        }
    }

    /** Se il file non esiste restituisce un elenco vuoto. */
    public List<Studente> carica() throws IOException {
        List<Studente> risultato = new ArrayList<>();
        try (BufferedReader in = Files.newBufferedReader(file)) {
            if (!INTESTAZIONE.equals(in.readLine())) {
                throw new IOException("intestazione mancante o errata");
            }
            String riga;
            int numero = 1;
            while ((riga = in.readLine()) != null) {
                numero++;
                try {
                    risultato.add(Studente.daCsv(riga));
                } catch (IllegalArgumentException e) {
                    throw new IOException("riga " + numero + " non valida", e);
                }
            }
        } catch (NoSuchFileException e) {
            return new ArrayList<>();
        }
        return risultato;
    }
}
```

```java
// File: ProvaArchivio.java
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class ProvaArchivio {
    public static void main(String[] args) {
        ArchivioStudenti archivio = new ArchivioStudenti(Path.of("studenti.csv"));
        try {
            archivio.salva(List.of(
                    new Studente("Anna", "4A", 7.5), new Studente("Luca", "4B", 6.0)));
            archivio.carica().forEach(System.out::println);
        } catch (IOException e) {
            System.out.println("Errore di accesso ai dati: " + e.getMessage());
        }
    }
}
```

Scelte di progetto da notare:

- il **modello** (`Studente`) sa convertirsi da e verso una riga; l'**archivio** si occupa del file; il `main` informa l'utente;  
- una riga errata **interrompe** il caricamento e ne indica il numero. In altri programmi può essere preferibile saltarla e segnalarlo: l'importante è non perdere dati **in silenzio**;  
- il file mancante è un caso normale al primo avvio.  

Questo formato è volutamente **semplice**: il separatore è vietato nei campi. Il CSV completo prevede campi tra virgolette; per gestirlo nei programmi reali si usa una libreria.

### Salvare senza rischiare il file precedente

Se il programma si interrompe durante la scrittura, il file può restare incompleto. Una tecnica comune è scrivere un file temporaneo e poi sostituire quello vecchio.

```java
// File: SalvaSicuro.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;

public class SalvaSicuro {
    static void salva(Path destinazione, List<String> righe) throws IOException {
        Path cartella = destinazione.toAbsolutePath().getParent();
        Path temporaneo = Files.createTempFile(cartella, "tmp", ".part");
        try {
            Files.write(temporaneo, righe);
            Files.move(temporaneo, destinazione, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temporaneo);
        }
    }

    public static void main(String[] args) throws IOException {
        Path file = Path.of("dati.txt");
        salva(file, List.of("uno", "due"));
        System.out.println(Files.readAllLines(file));
    }
}
```

La tecnica riduce il rischio, ma da sola non lo elimina in ogni situazione; `StandardCopyOption.ATOMIC_MOVE` richiede una sostituzione in un solo passo, quando il file system la supporta.

## 8. Gestire gli errori di input/output

| Eccezione | Situazione tipica |
|---|---|
| `NoSuchFileException` | il file o una cartella del percorso non esiste |
| `FileAlreadyExistsException` | si vuole creare qualcosa che c'è già |
| `DirectoryNotEmptyException` | si vuole eliminare una cartella non vuota |
| `AccessDeniedException` | mancano i permessi |
| `MalformedInputException` | i byte non corrispondono alla codifica indicata |
| `IOException` | superclasse delle precedenti |

```java
// File: ErroriFile.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class ErroriFile {
    static void mostra(Path p) {
        try {
            System.out.println(Files.readString(p));
        } catch (NoSuchFileException e) {
            System.out.println("Il file non esiste: " + p);
        } catch (IOException e) {
            System.out.println("Errore di lettura: " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        mostra(Path.of("mancante.txt"));
        mostra(Path.of("."));            // è una cartella, non un file di testo
    }
}
```

Controllare prima con `Files.exists` **non basta** a evitare l'eccezione: tra il controllo e l'apertura il file può cambiare, e possono esserci altri problemi. La gestione dell'eccezione è comunque necessaria.

Se un percorso arriva dall'utente, controllare che il programma non possa leggere o sovrascrivere file indesiderati.

## 9. Lo stile con `java.io`

In molto codice, e in molti libri, si trovano le classi di `java.io` combinate tra loro.

```java
// File: StileClassico.java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class StileClassico {
    public static void main(String[] args) {
        try (BufferedWriter out = new BufferedWriter(
                new FileWriter("classico.txt", StandardCharsets.UTF_8))) {
            out.write("riga uno");
            out.newLine();
        } catch (IOException e) {
            System.out.println("scrittura fallita");
        }

        try (BufferedReader in = new BufferedReader(
                new FileReader("classico.txt", StandardCharsets.UTF_8))) {
            System.out.println(in.readLine());       // riga uno
        } catch (IOException e) {
            System.out.println("lettura fallita");
        }
    }
}
```

`new FileWriter(nome, charset, true)` apre il file per aggiungere in coda. Ogni classe "avvolge" la precedente aggiungendo una funzione: `FileReader` legge i caratteri dal file, `BufferedReader` aggiunge il buffer e `readLine`.

## 10. File binari e serializzazione

Un file binario memorizza byte. Con `DataOutputStream` e `DataInputStream` si scrivono e leggono valori primitivi; **si deve leggere nello stesso ordine in cui si è scritto**.

```java
// File: Binario.java
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Binario {
    public static void main(String[] args) throws IOException {
        Path file = Path.of("record.bin");

        try (DataOutputStream out = new DataOutputStream(Files.newOutputStream(file))) {
            out.writeInt(17);
            out.writeDouble(7.5);
            out.writeUTF("Anna");
        }

        try (DataInputStream in = new DataInputStream(Files.newInputStream(file))) {
            System.out.println(in.readInt());       // 17
            System.out.println(in.readDouble());    // 7.5
            System.out.println(in.readUTF());       // Anna
        }
        System.out.println(Files.size(file));       // 18 byte
    }
}
```

`writeUTF` usa un formato proprio di Java, con la lunghezza seguita dai byte: va riletto con `readUTF`.

Per copiare un file di qualsiasi tipo basta `Files.copy`.

### Serializzazione

Java può trasformare un oggetto in byte (**serializzazione**) con `ObjectOutputStream`, se la classe implementa l'interfaccia `Serializable`, che non dichiara metodi.

```java
// File: Serializzazione.java
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Path;

public class Serializzazione {
    record Punto(int x, int y) implements Serializable {
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path file = Path.of("punto.ser");
        try (ObjectOutputStream out = new ObjectOutputStream(Files.newOutputStream(file))) {
            out.writeObject(new Punto(3, 4));
        }
        try (ObjectInputStream in = new ObjectInputStream(Files.newInputStream(file))) {
            Punto p = (Punto) in.readObject();
            System.out.println(p);                 // Punto[x=3, y=4]
        }
    }
}
```

La serializzazione è comoda, ma ha limiti importanti:

- il file è legato alle classi Java: modificandole si può non riuscire più a rileggerlo;  
- **non si devono mai deserializzare dati di provenienza non affidabile**, perché è un grave rischio di sicurezza.  

Per dati da conservare nel tempo o scambiare con altri programmi sono preferibili formati testuali ben definiti (CSV, JSON, XML) o una base di dati.

Documentazione: The Java Tutorials, Basic I/O: <https://docs.oracle.com/javase/tutorial/essential/io/>.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| non chiudere un file in scrittura | dati mancanti, risorsa occupata | `try-with-resources` |
| credere che il percorso relativo parta dalla cartella del sorgente | file non trovato | controllare la cartella di lavoro con `Path.of("").toAbsolutePath()` |
| scrivere senza `APPEND` volendo aggiungere | il contenuto precedente è perso | usare le opzioni di apertura |
| `new Scanner("dati.txt")` per leggere il file | analizza il nome, non il file | `new Scanner(Path.of("dati.txt"), ...)` |
| numeri scritti con `printf` e riletti con `parseDouble` | `NumberFormatException` con la virgola | `Locale.ROOT`, o concatenazione |
| non controllare il numero di campi | `ArrayIndexOutOfBoundsException` | controllare `length` |
| `split(";")` con ultimi campi vuoti | i campi vuoti finali sono eliminati | `split(";", -1)` |
| separatore presente nei dati | colonne sbagliate | vietarlo o usare una libreria CSV |
| percorsi assoluti scritti nel codice | il programma funziona su un solo computer | percorsi relativi o forniti dall'utente |
| `catch` vuoto per `IOException` | perdita di dati silenziosa | gestire o propagare |

## Domande di verifica

1. Qual è la differenza tra file di testo e file binario?  
2. Che cos'è una codifica?  
3. Rispetto a quale cartella è interpretato un percorso relativo?  
4. Quando è ragionevole usare `readAllLines` e quando `BufferedReader`?  
5. Che cosa restituisce `readLine` alla fine del file?  
6. Perché è importante chiudere un flusso in scrittura?  
7. Come si aggiunge testo in fondo a un file?  
8. Perché non conviene scrivere i numeri di un CSV con le impostazioni locali?  
9. Perché `Files.exists` non sostituisce la gestione delle eccezioni?  
10. Quali rischi ha la serializzazione di Java?  

## Esercizi

Le soluzioni sono in `013_file_e_input_output_soluzioni.md`.

Negli esercizi che leggono un file, il programma può prima crearlo, così si può provare da solo.

### Base

- **E013.1** Scrivere in un file i numeri da 1 a 20, uno per riga, poi rileggerli e calcolarne la somma.  
- **E013.2** Contare righe, parole e caratteri (esclusi i terminatori di riga) di un file di testo.  
- **E013.3** Copiare in un secondo file solo le righe che contengono una parola data.  

### Intermedio

- **E013.4** Realizzare un diario che aggiunge in coda un messaggio per volta e sa mostrare gli ultimi tre.  
- **E013.5** Leggere un file di voti, uno per riga, ignorando le righe vuote e segnalando con il numero di riga quelle errate.  
- **E013.6** Salvare e ricaricare una rubrica (`Map<String,String>`) in formato `nome;telefono`.  

### Avanzato

- **E013.7** Aggiungere ad `ArchivioStudenti` la possibilità di caricare saltando le righe errate e restituendo anche l'elenco degli errori.  
- **E013.8** Leggere un CSV di vendite `prodotto;quantità`, sommare le quantità per prodotto e scrivere un secondo file ordinato per quantità decrescente.  
