# 019 - Progettazione e progetto finale

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- passare da un testo a requisiti, classi e responsabilità;  
- applicare alcuni principi di progettazione;  
- organizzare un'applicazione a strati;  
- realizzare un progetto Maven con persistenza, logging e test;  
- sviluppare un progetto per incrementi.  

## Prerequisiti

- Tutte le lezioni da 004 a 018.  

## 1. Le fasi dello sviluppo

| Fase | Domanda | Risultato |
|---|---|---|
| analisi | **che cosa** deve fare il programma? | requisiti |
| progettazione | **come** si organizza? | classi, responsabilità, relazioni |
| implementazione | scrivere il codice | programma |
| verifica | fa quello che deve? | test |
| manutenzione | correggere e modificare | nuove versioni |

Le fasi si ripetono: conviene procedere a **piccoli passi**, ottenendo presto un programma funzionante, anche se incompleto.

## 2. Analisi dei requisiti

Si parte da una richiesta, spesso vaga:

> La biblioteca della scuola vuole gestire i prestiti. Ci sono libri che gli studenti possono prendere in prestito e restituire.

Prima di scrivere codice si fanno domande: ci sono più copie dello stesso titolo? Quanti libri può avere uno studente? C'è una scadenza? I dati vanno conservati? Chi usa il programma?

| Tipo di requisito | Che cosa descrive | Esempio |
|---|---|---|
| funzionale | una funzione richiesta | "si può registrare un prestito" |
| non funzionale | una qualità o un vincolo | "i dati restano dopo la chiusura" |

Requisiti scelti per l'esempio:

1. si possono aggiungere libri, identificati da un codice univoco;  
2. si può prestare un libro disponibile a una persona;  
3. una persona può avere al massimo **3** libri;  
4. si può restituire un libro in prestito;  
5. si può vedere l'elenco dei libri con il loro stato;  
6. i dati si conservano in un file di testo;  
7. interfaccia testuale.  

Fuori dal progetto: più copie con lo stesso codice, scadenze, utenti con password. **Dichiarare che cosa non si fa** è parte dell'analisi.

Un requisito deve essere **verificabile**: da ciascuno dovrebbe nascere almeno un test.

## 3. Dai requisiti alle classi

Metodo di partenza:

- i **nomi** del testo suggeriscono classi o attributi (libro, codice, persona);  
- i **verbi** suggeriscono metodi (aggiungere, prestare, restituire);  
- le **regole** vanno assegnate a una classe che ne è responsabile.  

È solo un punto di partenza: non ogni nome diventa una classe.

### Responsabilità

Per ogni classe si scrive in una frase **di che cosa è responsabile**. Se la frase richiede molte "e", la classe fa troppe cose.

| Classe | Responsabilità |
|---|---|
| `Libro` | rappresentare un libro e il suo stato di prestito |
| `Biblioteca` | applicare le regole sull'insieme dei libri |
| `ArchivioLibri` | salvare e caricare i dati |
| `ArchivioCsv` | farlo su un file di testo |
| `Menu` | dialogare con l'utente |
| `App` | creare gli oggetti, collegarli e avviare |

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    class Libro {
        -String codice
        -String titolo
        -String prestatoA
        +isDisponibile() boolean
        +presta(String persona) void
        +restituisci() void
    }
    class Biblioteca {
        +aggiungi(Libro l) void
        +presta(String codice, String persona) void
        +restituisci(String codice) void
        +elenco() List~Libro~
    }
    class ArchivioLibri {
        <<interface>>
        +carica() List~Libro~
        +salva(List~Libro~ libri) void
    }
    class ArchivioCsv
    class Menu
    Biblioteca o-- Libro
    ArchivioLibri <|.. ArchivioCsv
    Menu --> Biblioteca
    Menu --> ArchivioLibri
```

## 4. Principi di progettazione

### Responsabilità singola

Ogni classe dovrebbe avere **un solo motivo per cambiare**. Se cambia il formato del file si modifica l'archivio, non la biblioteca.

### Non ripetersi (DRY)

Ogni regola va scritta **in un solo punto**. Il limite di 3 libri è una costante in `Biblioteca`, non un numero ripetuto nel menu e altrove. Non vanno però uniti pezzi di codice simili solo per caso, che hanno motivi diversi per cambiare.

### Semplicità (KISS) e niente anticipi (YAGNI)

Scegliere la soluzione più semplice che soddisfa i requisiti, senza aggiungere funzioni "che forse serviranno".

### Basso accoppiamento, alta coesione

- **Coesione:** gli elementi di una classe lavorano allo stesso compito.  
- **Accoppiamento:** quanto una classe dipende dai dettagli di un'altra. Meno dipende, più è facile modificarla.  

### Dipendere dalle astrazioni

Chi usa l'archivio conosce l'**interfaccia** `ArchivioLibri`. Si potrà sostituire il file con una base di dati, e nei test usare un archivio in memoria (lezioni 008 e 017).

I principi sono **guide**, non regole meccaniche.

## 5. Architettura a strati

| Strato (package) | Contenuto | Può usare |
|---|---|---|
| `modello` | entità e loro regole | solo la libreria standard |
| `servizio` | regole che coinvolgono più oggetti | `modello` |
| `archivio` | persistenza | `modello` |
| `ui` | interazione con l'utente | gli altri |
| `app` | avvio e collegamento degli oggetti | tutti |

Regole:

- il modello e il servizio **non leggono da tastiera e non stampano**;  
- l'interfaccia utente **non contiene regole**;  
- le dipendenze vanno in una sola direzione, senza cicli.  

Così si può sostituire l'interfaccia testuale con una grafica senza toccare le regole.

### Errori ed eccezioni

| Dove | Che cosa fa |
|---|---|
| modello e servizio | rifiutano le operazioni non valide lanciando eccezioni con messaggi chiari |
| archivio | segnala `IOException`, conservando la causa |
| interfaccia utente | intercetta, informa l'utente e registra nel log se serve |

## 6. Il progetto completo

```text
biblioteca/
    pom.xml
    src/main/java/it/scuola/biblioteca/
        app/App.java
        modello/Libro.java
        servizio/Biblioteca.java
        archivio/ArchivioLibri.java
        archivio/ArchivioCsv.java
        ui/Menu.java
    src/main/resources/logback.xml
    src/test/java/it/scuola/biblioteca/
        servizio/BibliotecaTest.java
        archivio/ArchivioCsvTest.java
```

### La build

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>biblioteca</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>2.0.20</version>
        </dependency>
        <dependency>
            <groupId>ch.qos.logback</groupId>
            <artifactId>logback-classic</artifactId>
            <version>1.6.8</version>
            <scope>runtime</scope>
        </dependency>
        <dependency>
            <groupId>org.junit.jupiter</groupId>
            <artifactId>junit-jupiter</artifactId>
            <version>6.1.3</version>
            <scope>test</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-surefire-plugin</artifactId>
                <version>3.6.1</version>
            </plugin>
            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.8.0</version>
                <configuration>
                    <mainClass>it.scuola.biblioteca.app.App</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

```xml
<!-- File: src/main/resources/logback.xml -->
<configuration>
    <appender name="FILE" class="ch.qos.logback.core.FileAppender">
        <file>biblioteca.log</file>
        <encoder>
            <charset>UTF-8</charset>
            <pattern>%d %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>
    <root level="INFO">
        <appender-ref ref="FILE"/>
    </root>
</configuration>
```

In un'applicazione con un menu testuale i log vanno nel file, per non mescolarsi con il dialogo.

### Il modello

```java
// File: src/main/java/it/scuola/biblioteca/modello/Libro.java
package it.scuola.biblioteca.modello;

import java.util.Objects;

public class Libro {
    private final String codice;
    private final String titolo;
    private String prestatoA;                 // null se disponibile

    public Libro(String codice, String titolo) {
        this.codice = richiesto(codice, "codice");
        this.titolo = richiesto(titolo, "titolo");
    }

    /** Controlla un testo obbligatorio che finirà in un file con il separatore ';'. */
    private static String richiesto(String testo, String campo) {
        if (testo == null || testo.isBlank()) {
            throw new IllegalArgumentException(campo + " mancante");
        }
        if (testo.contains(";") || testo.contains("\n") || testo.contains("\r")) {
            throw new IllegalArgumentException(campo + " contiene caratteri non ammessi");
        }
        return testo.strip();
    }

    public String getCodice() {
        return codice;
    }

    public String getTitolo() {
        return titolo;
    }

    /** Restituisce il nome di chi ha il libro, oppure null se è disponibile. */
    public String getPrestatoA() {
        return prestatoA;
    }

    public boolean isDisponibile() {
        return prestatoA == null;
    }

    public void presta(String persona) {
        if (!isDisponibile()) {
            throw new IllegalStateException("libro già in prestito: " + codice);
        }
        prestatoA = richiesto(persona, "nome");
    }

    public void restituisci() {
        if (isDisponibile()) {
            throw new IllegalStateException("libro non in prestito: " + codice);
        }
        prestatoA = null;
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Libro altro && codice.equals(altro.codice);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codice);
    }

    @Override
    public String toString() {
        return codice + " - " + titolo
                + (isDisponibile() ? " (disponibile)" : " (a " + prestatoA + ")");
    }
}
```

### Il servizio

```java
// File: src/main/java/it/scuola/biblioteca/servizio/Biblioteca.java
package it.scuola.biblioteca.servizio;

import it.scuola.biblioteca.modello.Libro;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Biblioteca {
    public static final int MASSIMO_PRESTITI = 3;

    private static final Logger log = LoggerFactory.getLogger(Biblioteca.class);

    private final Map<String, Libro> libri = new LinkedHashMap<>();

    public Biblioteca() {
    }

    public Biblioteca(List<Libro> iniziali) {
        iniziali.forEach(this::aggiungiSenzaLog);
    }

    public void aggiungi(Libro libro) {
        aggiungiSenzaLog(libro);
        log.info("aggiunto il libro {}", libro.getCodice());
    }

    private void aggiungiSenzaLog(Libro libro) {
        if (libri.putIfAbsent(libro.getCodice(), libro) != null) {
            throw new IllegalArgumentException("codice già presente: " + libro.getCodice());
        }
    }

    public void presta(String codice, String persona) {
        Libro libro = trova(codice);
        if (persona != null && prestitiDi(persona.strip()) >= MASSIMO_PRESTITI) {
            throw new IllegalStateException("limite di prestiti raggiunto");
        }
        libro.presta(persona);
        log.info("prestato il libro {}", codice);       // il nome non viene registrato
    }

    public void restituisci(String codice) {
        trova(codice).restituisci();
        log.info("restituito il libro {}", codice);
    }

    public long prestitiDi(String persona) {
        return libri.values().stream()
                .filter(l -> persona.equalsIgnoreCase(l.getPrestatoA()))
                .count();
    }

    public List<Libro> elenco() {
        return new ArrayList<>(libri.values());
    }

    private Libro trova(String codice) {
        Libro libro = libri.get(codice);
        if (libro == null) {
            throw new IllegalArgumentException("codice sconosciuto: " + codice);
        }
        return libro;
    }
}
```

`elenco` restituisce una copia della lista, ma gli oggetti `Libro` sono gli stessi: chi riceve l'elenco potrebbe chiamare `presta` direttamente, aggirando il limite. Per questo programma è accettato; l'esercizio E019.4 chiede di eliminare il problema.

L'identificazione delle persone tramite il nome è una **semplificazione**: due omonimi sarebbero considerati la stessa persona.

### La persistenza

```java
// File: src/main/java/it/scuola/biblioteca/archivio/ArchivioLibri.java
package it.scuola.biblioteca.archivio;

import it.scuola.biblioteca.modello.Libro;
import java.io.IOException;
import java.util.List;

public interface ArchivioLibri {
    List<Libro> carica() throws IOException;

    void salva(List<Libro> libri) throws IOException;
}
```

```java
// File: src/main/java/it/scuola/biblioteca/archivio/ArchivioCsv.java
package it.scuola.biblioteca.archivio;

import it.scuola.biblioteca.modello.Libro;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

/** Formato di ogni riga: codice;titolo;persona (persona vuota se disponibile). */
public class ArchivioCsv implements ArchivioLibri {
    private final Path file;

    public ArchivioCsv(Path file) {
        this.file = file;
    }

    @Override
    public List<Libro> carica() throws IOException {
        List<Libro> libri = new ArrayList<>();
        if (Files.notExists(file)) {
            return libri;                       // primo avvio
        }
        List<String> righe = Files.readAllLines(file);
        for (int i = 0; i < righe.size(); i++) {
            String[] campi = righe.get(i).split(";", -1);
            if (campi.length != 3) {
                throw new IOException("riga " + (i + 1) + " non valida");
            }
            try {
                Libro libro = new Libro(campi[0], campi[1]);
                if (!campi[2].isEmpty()) {
                    libro.presta(campi[2]);
                }
                libri.add(libro);
            } catch (IllegalArgumentException e) {
                throw new IOException("riga " + (i + 1) + " non valida", e);
            }
        }
        return libri;
    }

    @Override
    public void salva(List<Libro> libri) throws IOException {
        List<String> righe = new ArrayList<>();
        for (Libro l : libri) {
            String persona = l.isDisponibile() ? "" : l.getPrestatoA();
            righe.add(l.getCodice() + ";" + l.getTitolo() + ";" + persona);
        }
        Path temporaneo = file.resolveSibling(file.getFileName() + ".tmp");
        Files.write(temporaneo, righe);
        Files.move(temporaneo, file, StandardCopyOption.REPLACE_EXISTING);
    }
}
```

### L'interfaccia utente e l'avvio

```java
// File: src/main/java/it/scuola/biblioteca/ui/Menu.java
package it.scuola.biblioteca.ui;

import it.scuola.biblioteca.archivio.ArchivioLibri;
import it.scuola.biblioteca.modello.Libro;
import it.scuola.biblioteca.servizio.Biblioteca;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Menu {
    private static final Logger log = LoggerFactory.getLogger(Menu.class);

    private final Biblioteca biblioteca;
    private final ArchivioLibri archivio;
    private final Scanner in;
    private final PrintStream out;

    public Menu(Biblioteca biblioteca, ArchivioLibri archivio, Scanner in, PrintStream out) {
        this.biblioteca = biblioteca;
        this.archivio = archivio;
        this.in = in;
        this.out = out;
    }

    public void esegui() {
        boolean continua = true;
        while (continua) {
            out.println();
            out.println("1) elenco  2) aggiungi  3) presta  4) restituisci  0) esci");
            switch (chiedi("Scelta")) {
                case "1" -> elenco();
                case "2" -> modifica(() ->
                        biblioteca.aggiungi(new Libro(chiedi("Codice"), chiedi("Titolo"))));
                case "3" -> modifica(() ->
                        biblioteca.presta(chiedi("Codice"), chiedi("Nome")));
                case "4" -> modifica(() -> biblioteca.restituisci(chiedi("Codice")));
                case "0" -> continua = false;
                default -> out.println("Scelta non valida");
            }
        }
        out.println("Arrivederci");
    }

    /** Se l'input termina, risponde "0" per le scelte e testo vuoto per il resto. */
    private String chiedi(String etichetta) {
        out.print(etichetta + ": ");
        if (!in.hasNextLine()) {
            return etichetta.equals("Scelta") ? "0" : "";
        }
        return in.nextLine().strip();
    }

    private void elenco() {
        if (biblioteca.elenco().isEmpty()) {
            out.println("Nessun libro");
        }
        biblioteca.elenco().forEach(out::println);
    }

    /** Esegue un'operazione, salva e gestisce in un solo punto gli errori. */
    private void modifica(Runnable operazione) {
        try {
            operazione.run();
        } catch (IllegalArgumentException | IllegalStateException e) {
            out.println("Operazione rifiutata: " + e.getMessage());
            return;
        }
        try {
            archivio.salva(biblioteca.elenco());
            out.println("Fatto");
        } catch (IOException e) {
            log.error("salvataggio non riuscito", e);
            out.println("Attenzione: la modifica non è stata salvata su file");
        }
    }
}
```

```java
// File: src/main/java/it/scuola/biblioteca/app/App.java
package it.scuola.biblioteca.app;

import it.scuola.biblioteca.archivio.ArchivioCsv;
import it.scuola.biblioteca.archivio.ArchivioLibri;
import it.scuola.biblioteca.servizio.Biblioteca;
import it.scuola.biblioteca.ui.Menu;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        ArchivioLibri archivio = new ArchivioCsv(Path.of("libri.csv"));
        Biblioteca biblioteca;
        try {
            biblioteca = new Biblioteca(archivio.carica());
        } catch (IOException | IllegalArgumentException e) {
            log.error("caricamento non riuscito", e);
            System.out.println("Impossibile leggere i dati: " + e.getMessage());
            return;                       // non si prosegue: si rischierebbe di sovrascriverli
        }
        new Menu(biblioteca, archivio, new Scanner(System.in), System.out).esegui();
    }
}
```

`App` è l'unico punto che sa **quale** archivio si usa: crea gli oggetti e li passa a chi ne ha bisogno (iniezione delle dipendenze).

### I test

```java
// File: src/test/java/it/scuola/biblioteca/servizio/BibliotecaTest.java
package it.scuola.biblioteca.servizio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import it.scuola.biblioteca.modello.Libro;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class BibliotecaTest {

    private Biblioteca biblioteca;

    @BeforeEach
    void prepara() {
        biblioteca = new Biblioteca();
        for (int i = 1; i <= 4; i++) {
            biblioteca.aggiungi(new Libro("L" + i, "Titolo " + i));
        }
    }

    private Libro libro(int posizione) {
        return biblioteca.elenco().get(posizione);
    }

    @Test
    void codiceDuplicatoRifiutato() {
        assertThrows(IllegalArgumentException.class,
                () -> biblioteca.aggiungi(new Libro("L1", "Altro")));
        assertEquals(4, biblioteca.elenco().size());
    }

    @Test
    void prestitoRendeIlLibroNonDisponibile() {
        biblioteca.presta("L1", "Anna");
        assertFalse(libro(0).isDisponibile());
    }

    @Test
    void libroGiaPrestatoNonSiPrestaDiNuovo() {
        biblioteca.presta("L1", "Anna");
        assertThrows(IllegalStateException.class, () -> biblioteca.presta("L1", "Luca"));
        assertEquals("Anna", libro(0).getPrestatoA());
    }

    @Test
    void quartoPrestitoRifiutato() {
        biblioteca.presta("L1", "Anna");
        biblioteca.presta("L2", "Anna");
        biblioteca.presta("L3", "Anna");

        assertThrows(IllegalStateException.class, () -> biblioteca.presta("L4", " anna "));
        assertTrue(libro(3).isDisponibile());
    }

    @Test
    void laRestituzioneLiberaUnPosto() {
        biblioteca.presta("L1", "Anna");
        biblioteca.presta("L2", "Anna");
        biblioteca.presta("L3", "Anna");
        biblioteca.restituisci("L1");

        biblioteca.presta("L4", "Anna");
        assertEquals(3, biblioteca.prestitiDi("Anna"));
    }

    @Test
    void restituzioneDiUnLibroDisponibileRifiutata() {
        assertThrows(IllegalStateException.class, () -> biblioteca.restituisci("L1"));
    }

    @Test
    void codiceSconosciutoRifiutato() {
        assertThrows(IllegalArgumentException.class, () -> biblioteca.presta("X", "Anna"));
    }
}
```

```java
// File: src/test/java/it/scuola/biblioteca/archivio/ArchivioCsvTest.java
package it.scuola.biblioteca.archivio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import it.scuola.biblioteca.modello.Libro;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ArchivioCsvTest {

    @TempDir
    Path cartella;

    @Test
    void senzaFileLElencoEVuoto() throws IOException {
        assertTrue(new ArchivioCsv(cartella.resolve("libri.csv")).carica().isEmpty());
    }

    @Test
    void salvaERicaricaAncheIPrestiti() throws IOException {
        ArchivioCsv archivio = new ArchivioCsv(cartella.resolve("libri.csv"));
        Libro prestato = new Libro("L1", "Emma");
        prestato.presta("Anna");

        archivio.salva(List.of(prestato, new Libro("L2", "Iliade")));
        List<Libro> letti = archivio.carica();

        assertEquals(2, letti.size());
        assertEquals("Anna", letti.get(0).getPrestatoA());
        assertTrue(letti.get(1).isDisponibile());
    }

    @Test
    void rigaErrataSegnalata() throws IOException {
        Path file = cartella.resolve("libri.csv");
        Files.writeString(file, "L1;manca un campo\n");

        assertThrows(IOException.class, () -> new ArchivioCsv(file).carica());
    }
}
```

### Eseguire

```text
mvn test
mvn -q compile exec:java
```

Esempio di dialogo:

```text
1) elenco  2) aggiungi  3) presta  4) restituisci  0) esci
Scelta: 2
Codice: L1
Titolo: Emma
Fatto
```

## 7. Sviluppare per incrementi

Il progetto non si scrive tutto insieme. A ogni passo il programma deve compilare e superare i test.

| Incremento | Contenuto |
|---|---|
| 1 | progetto Maven e classe `Libro` con i suoi test |
| 2 | `Biblioteca`: aggiunta ed elenco |
| 3 | prestito e restituzione, con tutti i casi di errore |
| 4 | menu testuale |
| 5 | persistenza |
| 6 | logging, documentazione, rifiniture |

### Lavorare in ordine

- usare il **controllo di versione** (per esempio Git) e salvare ogni passo funzionante;  
- scrivere un file `README` con: scopo, requisiti, come compilare, eseguire e provare;  
- usare nomi significativi; commentare i **perché**;  
- quando si **riorganizza** il codice senza cambiare il comportamento (*refactoring*), tenere i test come rete di sicurezza.  

### In gruppo

Concordare prima **interfacce** e responsabilità; dividere il lavoro per componenti; integrare spesso; far leggere il proprio codice a un'altra persona.

## 8. Alcuni schemi ricorrenti

I **design pattern** sono soluzioni note a problemi ricorrenti. Ne sono già stati incontrati alcuni:

| Pattern | Idea | Dove |
|---|---|---|
| Template Method | struttura nella superclasse, passi nelle sottoclassi | lezione 007 |
| Strategy | un comportamento intercambiabile dietro un'interfaccia | `Comparator`, `ArchivioLibri` |
| Iterator | percorrere una collezione senza conoscerne la struttura | lezione 012 |
| Repository / DAO | isolare l'accesso ai dati | `ArchivioLibri` |

Non vanno usati per forza: servono quando il problema che risolvono è presente.

## 9. Tracce per il progetto finale

Ogni progetto deve avere: analisi dei requisiti, diagramma delle classi, progetto Maven a strati, uso di collezioni, gestione degli errori, persistenza su file, logging, test JUnit delle regole principali e `README`.

| Traccia | Regole da realizzare e provare |
|---|---|
| **A. Gestione palestra** | iscrizioni ai corsi con capienza massima e lista di attesa |
| **B. Magazzino** | carico e scarico senza quantità negative, soglia di riordino |
| **C. Registro di classe** | voti per materia, medie, elenco delle insufficienze |
| **D. Prenotazione laboratori** | prenotazioni senza sovrapposizioni di orario |
| **E. Assistente personale** (avanzata) | obiettivi, diario e metriche con memoria tra le sessioni; analisi fornita da un componente dietro un'interfaccia |

La traccia E è descritta in dettaglio nel documento `601_progetto_ai_companion_traccia.md`. Per svolgerla senza servizi esterni, definire un'interfaccia per il componente di analisi e implementarne prima una versione **simulata**. L'eventuale collegamento a un servizio di intelligenza artificiale in rete è facoltativo e richiede l'autorizzazione del docente: servizi di questo tipo possono avere costi e limiti di età, e comportano l'invio di dati a terzi. **Usare solo dati inventati**, mai informazioni personali reali, in particolare su salute e stato d'animo. Le chiavi di accesso non vanno mai scritte nel codice (lezione 016).

### Criteri di valutazione suggeriti

| Aspetto | Che cosa si osserva |
|---|---|
| correttezza | i requisiti sono soddisfatti, anche nei casi limite |
| progettazione | responsabilità chiare, strati rispettati, incapsulamento |
| qualità del codice | nomi, semplicità, assenza di duplicazioni |
| robustezza | dati errati e problemi sui file gestiti |
| test | regole principali e casi di errore verificati |
| documentazione | `README`, diagramma, istruzioni riproducibili |
| comprensione | capacità di spiegare e modificare il proprio codice |

## Errori frequenti

| Errore | Conseguenza | Correzione |
|---|---|---|
| scrivere codice senza requisiti chiari | lavoro da rifare | chiarire e scrivere i requisiti |
| una classe che fa tutto | impossibile provarla e modificarla | separare le responsabilità |
| regole dentro il menu | duplicate e non provabili | spostarle nel modello o nel servizio |
| `Scanner` e stampe nel modello | riuso e test difficili | spostarli nell'interfaccia utente |
| progettare tutto in anticipo | complessità inutile | procedere per incrementi |
| sovrascrivere il file dopo un caricamento fallito | perdita dei dati | fermarsi e segnalare |
| lasciare test e documentazione alla fine | spesso non si fanno | farli a ogni incremento |

## Domande di verifica

1. Qual è la differenza tra requisito funzionale e non funzionale?  
2. Come si capisce se una classe ha troppe responsabilità?  
3. Che cosa sono coesione e accoppiamento?  
4. Perché il modello non deve leggere da tastiera?  
5. Quale vantaggio dà l'interfaccia `ArchivioLibri`?  
6. Perché `App` termina se il caricamento fallisce?  
7. Dove si trova la regola del limite di prestiti?  
8. Che cosa significa sviluppare per incrementi?  

## Esercizi

Le soluzioni sono in `019_progettazione_e_progetto_finale_soluzioni.md`.

### Base

- **E019.1** Eseguire il progetto, provare tutte le voci del menu e osservare `libri.csv` e il file di log.  
- **E019.2** Per ogni requisito della sezione 2 indicare dove è realizzato e quale test lo verifica; individuare quelli senza test.  

### Intermedio

- **E019.3** Aggiungere la rimozione di un libro, consentita solo se è disponibile, con i test.  
- **E019.4** Impedire che chi riceve `elenco()` possa modificare lo stato dei libri.  

### Avanzato

- **E019.5** Scrivere i test di `Menu` fornendo l'input da una stringa, catturando l'output e usando un archivio in memoria.  
- **E019.6** Svolgere una delle tracce della sezione 9.  
