# 017 - Test automatici con JUnit

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare a che cosa servono i test automatici e quali limiti hanno;  
- scrivere ed eseguire test con JUnit in un progetto Maven;  
- usare le asserzioni, comprese quelle sulle eccezioni;  
- preparare i dati dei test ed eseguire test parametrici;  
- scegliere i casi di prova;  
- leggere un test fallito e correggere il difetto;  
- scrivere codice facile da provare.  

## Prerequisiti

- Lezioni 010, 012 e 015.  
- Le **lambda**, usate in alcune asserzioni, sono spiegate nella lezione 018. Qui basta sapere che `() -> istruzione` rappresenta un blocco di codice che verrà eseguito più tardi.  

## 1. Perché i test automatici

Finora i programmi sono stati provati con un `main` che stampa i risultati, controllati **a occhio**. Con molte classi questo non è più praticabile: bisogna ricontrollare tutto dopo ogni modifica.

Un **test automatico** è codice che esegue una parte del programma e **verifica da sé** il risultato.

Vantaggi:

- si ripetono tutti in pochi secondi;  
- scoprono le **regressioni**, cioè funzioni che smettono di funzionare dopo una modifica;  
- documentano con esempi il comportamento atteso;  
- permettono di modificare il codice con più sicurezza.  

Limite fondamentale: i test mostrano la presenza di errori **nei casi provati**, ma non dimostrano che il programma sia corretto in ogni caso.

| Tipo di test | Che cosa verifica |
|---|---|
| **unitario** | una piccola unità, di norma una classe o un metodo, isolata |
| di integrazione | più parti insieme, per esempio il codice e un file |
| di sistema | l'intero programma |

In questa lezione si scrivono soprattutto test unitari.

## 2. JUnit

**JUnit** è la libreria di test più usata in Java. Le versioni 5 e 6 usano le stesse annotazioni di base, con la parte per scrivere i test chiamata **JUnit Jupiter** (package `org.junit.jupiter`). Gli esempi usano **JUnit 6.1.3**, che richiede Java 17 o successivo.

In molti esempi e libri si trova **JUnit 4**, riconoscibile da `import org.junit.Test;` e dall'annotazione `@Before`. Non mescolare le due forme.

Documentazione: JUnit User Guide: <https://docs.junit.org/current/user-guide/>.

## 3. Progetto: la calcolatrice

```text
calcolatrice/
    pom.xml
    src/main/java/it/scuola/calc/Calcolatrice.java
    src/test/java/it/scuola/calc/CalcolatriceTest.java
```

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>calcolatrice</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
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
        </plugins>
    </build>
</project>
```

La dipendenza `junit-jupiter` comprende quanto serve per scrivere ed eseguire i test, compresi quelli parametrici. Lo scope è `test`. Il **surefire plugin** è quello che esegue i test: conviene fissarne una versione recente.

```java
// File: src/main/java/it/scuola/calc/Calcolatrice.java
package it.scuola.calc;

public class Calcolatrice {

    public int somma(int a, int b) {
        return Math.addExact(a, b);
    }

    public int dividi(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("divisore nullo");
        }
        return a / b;
    }
}
```

```java
// File: src/test/java/it/scuola/calc/CalcolatriceTest.java
package it.scuola.calc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class CalcolatriceTest {

    private final Calcolatrice calcolatrice = new Calcolatrice();

    @Test
    void sommaDueNumeriPositivi() {
        assertEquals(5, calcolatrice.somma(2, 3));
    }

    @Test
    void sommaConUnNumeroNegativo() {
        assertEquals(-1, calcolatrice.somma(2, -3));
    }

    @Test
    void sommaSegnalaOverflow() {
        assertThrows(ArithmeticException.class,
                () -> calcolatrice.somma(Integer.MAX_VALUE, 1));
    }

    @Test
    void divisioneInteraTroncaIlRisultato() {
        assertEquals(3, calcolatrice.dividi(7, 2));
    }

    @Test
    void divisionePerZeroRifiutata() {
        IllegalArgumentException errore = assertThrows(IllegalArgumentException.class,
                () -> calcolatrice.dividi(1, 0));
        assertEquals("divisore nullo", errore.getMessage());
    }
}
```

Si esegue con:

```text
mvn test
```

Output atteso (estratto):

```text
Tests run: 5, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

I rapporti dettagliati sono in `target/surefire-reports/`.

### Regole

- le classi di test stanno in `src/test/java`, di norma nello **stesso package** della classe provata;  
- il nome termina con `Test`: con la configurazione predefinita, il surefire plugin riconosce in questo modo le classi da eseguire;  
- un metodo di test ha `@Test`, restituisce `void` e non deve essere `private` o `static`;  
- in JUnit Jupiter classi e metodi di test non devono essere `public`;  
- il nome del test descrive **il comportamento** verificato.  

Un test **passa** se termina senza eccezioni, e **fallisce** se un'asserzione non è soddisfatta o se viene lanciata un'eccezione non prevista.

## 4. La struttura di un test

Un test chiaro ha tre parti, indicate come **Arrange, Act, Assert** (prepara, esegui, verifica).

```text
@Test
void prelievoRiduceIlSaldo() {
    // prepara
    Conto conto = new Conto();
    conto.versa(100);
    // esegui
    boolean riuscito = conto.preleva(30);
    // verifica
    assertTrue(riuscito);
    assertEquals(70, conto.saldo());
}
```

Ogni test verifica **un comportamento**. Più asserzioni vanno bene se riguardano lo stesso comportamento.

## 5. Le asserzioni

Si importano dalla classe `org.junit.jupiter.api.Assertions`.

| Asserzione | Verifica |
|---|---|
| `assertEquals(atteso, ottenuto)` | uguaglianza con `equals` (o dei valori primitivi) |
| `assertNotEquals(a, b)` | valori diversi |
| `assertTrue(c)`, `assertFalse(c)` | condizione |
| `assertNull(x)`, `assertNotNull(x)` | riferimento |
| `assertSame(a, b)` | **stesso oggetto** |
| `assertArrayEquals(a, b)` | contenuto di due array |
| `assertIterableEquals(a, b)` | stessi elementi nello stesso ordine |
| `assertThrows(Tipo.class, codice)` | il codice lancia quel tipo (o un sottotipo); restituisce l'eccezione |
| `assertDoesNotThrow(codice)` | il codice non lancia eccezioni |
| `assertAll(...)` | esegue tutte le verifiche e riporta tutti i fallimenti |

**L'ordine conta:** prima il valore **atteso**, poi quello **ottenuto**. Invertendoli il messaggio di errore è fuorviante.

### Numeri con la virgola

Per i `double` si indica una **tolleranza** come terzo argomento: `assertEquals(0.3, 0.1 + 0.2, 1e-9)`.

### Messaggi

L'ultimo parametro può essere un messaggio che aiuta a capire il fallimento: `assertEquals(5, quanti, "numero di iscritti")`.

## 6. Preparare i dati: il ciclo di vita

| Annotazione | Quando viene eseguito il metodo |
|---|---|
| `@BeforeEach` | prima di **ogni** test |
| `@AfterEach` | dopo ogni test |
| `@BeforeAll` | una volta, prima di tutti (metodo `static`) |
| `@AfterAll` | una volta, dopo tutti (metodo `static`) |

Per impostazione predefinita JUnit crea **una nuova istanza della classe di test per ogni metodo**.

I test devono essere **indipendenti**: ognuno deve funzionare da solo e in qualsiasi ordine. Attributi `static` modificabili, file condivisi e variabili globali rompono l'indipendenza. Non fare affidamento sull'ordine di esecuzione.

Il progetto seguente mostra ciclo di vita, test parametrici, test annidati e l'uso di file temporanei.

## 7. Progetto: il registro dei voti

```text
registro-test/
    pom.xml
    src/main/java/it/scuola/registro/Registro.java
    src/main/java/it/scuola/registro/Archivio.java
    src/test/java/it/scuola/registro/RegistroTest.java
    src/test/java/it/scuola/registro/ArchivioTest.java
```

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>registro-test</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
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
        </plugins>
    </build>
</project>
```

```java
// File: src/main/java/it/scuola/registro/Registro.java
package it.scuola.registro;

import java.util.ArrayList;
import java.util.List;

public class Registro {
    private final List<Integer> voti = new ArrayList<>();

    public void aggiungi(int voto) {
        if (voto < 1 || voto > 10) {
            throw new IllegalArgumentException("voto non valido: " + voto);
        }
        voti.add(voto);
    }

    public List<Integer> voti() {
        return List.copyOf(voti);
    }

    public double media() {
        if (voti.isEmpty()) {
            throw new IllegalStateException("nessun voto");
        }
        int somma = 0;
        for (int v : voti) {
            somma += v;
        }
        return (double) somma / voti.size();
    }

    public static String giudizio(int voto) {
        if (voto < 6) {
            return "insufficiente";
        }
        return voto < 8 ? "sufficiente" : "buono";
    }
}
```

```java
// File: src/main/java/it/scuola/registro/Archivio.java
package it.scuola.registro;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Archivio {

    public void salva(Path file, Registro registro) throws IOException {
        List<String> righe = new ArrayList<>();
        for (int v : registro.voti()) {
            righe.add(Integer.toString(v));
        }
        Files.write(file, righe);
    }

    public Registro carica(Path file) throws IOException {
        Registro registro = new Registro();
        for (String riga : Files.readAllLines(file)) {
            registro.aggiungi(Integer.parseInt(riga));
        }
        return registro;
    }
}
```

```java
// File: src/test/java/it/scuola/registro/RegistroTest.java
package it.scuola.registro;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class RegistroTest {

    private Registro registro;

    @BeforeEach
    void creaRegistroVuoto() {
        registro = new Registro();
    }

    @Nested
    @DisplayName("con un registro vuoto")
    class Vuoto {

        @Test
        void nonContieneVoti() {
            assertTrue(registro.voti().isEmpty());
        }

        @Test
        void laMediaNonEDisponibile() {
            assertThrows(IllegalStateException.class, () -> registro.media());
        }
    }

    @Nested
    @DisplayName("con alcuni voti")
    class ConVoti {

        @BeforeEach
        void inserisci() {
            registro.aggiungi(7);
            registro.aggiungi(8);
        }

        @Test
        void conservaOrdineDiInserimento() {
            assertEquals(List.of(7, 8), registro.voti());
        }

        @Test
        void calcolaLaMediaConIDecimali() {
            assertEquals(7.5, registro.media(), 1e-9);
        }

        @Test
        void unVotoRifiutatoNonModificaIlRegistro() {
            assertThrows(IllegalArgumentException.class, () -> registro.aggiungi(11));
            assertEquals(List.of(7, 8), registro.voti());
        }

        @Test
        void lElencoRestituitoNonSiPuoModificare() {
            assertThrows(UnsupportedOperationException.class,
                    () -> registro.voti().add(1));
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 10})
    void accettaIValoriAlLimite(int voto) {
        registro.aggiungi(voto);
        assertEquals(List.of(voto), registro.voti());
    }

    @ParameterizedTest
    @ValueSource(ints = {Integer.MIN_VALUE, -1, 0, 11, 100})
    void rifiutaIValoriFuoriIntervallo(int voto) {
        assertThrows(IllegalArgumentException.class, () -> registro.aggiungi(voto));
    }

    @ParameterizedTest(name = "voto {0}: {1}")
    @CsvSource({
        "1, insufficiente",
        "5, insufficiente",
        "6, sufficiente",
        "7, sufficiente",
        "8, buono",
        "10, buono"
    })
    void assegnaIlGiudizio(int voto, String atteso) {
        assertEquals(atteso, Registro.giudizio(voto));
    }

    @Test
    void mostraTuttiIFallimentiInsieme() {
        registro.aggiungi(6);
        assertAll(
                () -> assertEquals(1, registro.voti().size()),
                () -> assertEquals(6.0, registro.media(), 1e-9));
    }
}
```

```java
// File: src/test/java/it/scuola/registro/ArchivioTest.java
package it.scuola.registro;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ArchivioTest {

    @TempDir
    Path cartella;                     // cartella temporanea, eliminata dopo il test

    private final Archivio archivio = new Archivio();

    @Test
    void cioCheSiSalvaSiRilegge() throws IOException {
        Registro originale = new Registro();
        originale.aggiungi(6);
        originale.aggiungi(9);
        Path file = cartella.resolve("voti.txt");

        archivio.salva(file, originale);

        assertEquals(originale.voti(), archivio.carica(file).voti());
    }

    @Test
    void fileMancanteSegnalato() {
        assertThrows(NoSuchFileException.class,
                () -> archivio.carica(cartella.resolve("assente.txt")));
    }

    @Test
    void rigaNonNumericaRifiutata() throws IOException {
        Path file = cartella.resolve("errato.txt");
        Files.writeString(file, "7\nsette\n");

        assertThrows(NumberFormatException.class, () -> archivio.carica(file));
    }
}
```

```text
mvn test
```

Ogni insieme di valori di un test parametrico conta come un test distinto. `ArchivioTest` usa il vero file system: è un piccolo test di integrazione.

### Altre sorgenti di parametri

| Annotazione | Fornisce |
|---|---|
| `@ValueSource` | un elenco di valori semplici |
| `@CsvSource` | righe con più argomenti |
| `@EnumSource` | le costanti di un enum |
| `@MethodSource` | i valori restituiti da un metodo |

## 8. Quando un test fallisce

Supponiamo che in `media` si scriva per errore `return somma / voti.size();`. La divisione intera fa fallire il test `calcolaLaMediaConIDecimali`:

```text
[ERROR]   RegistroTest.calcolaLaMediaConIDecimali expected: <7.5> but was: <7.0>
[ERROR] Tests run: 23, Failures: 1, Errors: 0, Skipped: 0
BUILD FAILURE
```

| Nel rapporto | Significato |
|---|---|
| **Failure** | un'asserzione non è soddisfatta |
| **Error** | un'eccezione inattesa ha interrotto il test |
| **Skipped** | test disabilitato o saltato |

Come procedere:

1. leggere il **nome** del test, che dice quale comportamento è violato;  
2. confrontare valore atteso e ottenuto;  
3. seguire la traccia fino alla riga del proprio codice;  
4. decidere se è sbagliato il **codice** o il **test**;  
5. correggere e rieseguire **tutti** i test.  

**Non modificare l'atteso solo per far passare il test.** `@Disabled("motivo")` disattiva temporaneamente un test, ma va usato con molta cautela.

Per eseguire una sola classe o un solo metodo:

```text
mvn test -Dtest=CalcolatriceTest
mvn test -Dtest=CalcolatriceTest#sommaSegnalaOverflow
```

Negli IDE si può eseguire il singolo test accanto al suo nome, anche con il debugger.

## 9. Quali casi provare

Non si possono provare tutti i valori. Si scelgono casi rappresentativi.

| Categoria | Esempi |
|---|---|
| caso normale | voto 7 |
| **valori al limite** | 1 e 10 (ammessi), 0 e 11 (rifiutati) |
| insiemi vuoti o con un solo elemento | registro senza voti |
| dati non validi | `null`, testo errato, numeri negativi |
| casi estremi del tipo | `Integer.MAX_VALUE` |
| **stato invariato dopo un errore** | un voto rifiutato non viene aggiunto |

Le **classi di equivalenza** sono gruppi di valori che il programma dovrebbe trattare allo stesso modo: si prova almeno un valore per classe, più i confini tra una classe e l'altra.

### Copertura

La **copertura** (*coverage*) indica quale parte del codice è stata eseguita dai test; si misura con strumenti come JaCoCo o con l'IDE. Una riga non coperta non è stata provata; una riga coperta può comunque essere **verificata male**. Cento per cento di copertura non significa assenza di errori.

## 10. Scrivere codice provabile

È difficile provare un metodo che:

- legge da tastiera o stampa i risultati invece di riceverli e restituirli;  
- usa percorsi di file fissi;  
- dipende dalla data, dall'ora o da numeri casuali presi dall'interno;  
- modifica variabili globali;  
- fa troppe cose.  

La soluzione è passare dall'esterno ciò da cui il codice dipende: **iniezione delle dipendenze**.

```text
// difficile da provare: il risultato dipende dal giorno in cui si esegue
boolean scaduto(LocalDate scadenza) {
    return LocalDate.now().isAfter(scadenza);
}

// facile: "oggi" è un parametro
boolean scaduto(LocalDate scadenza, LocalDate oggi) {
    return oggi.isAfter(scadenza);
}
```

Per le dipendenze più complesse si usa un'**interfaccia** (lezione 008) e nei test se ne fornisce un'implementazione finta, che registra le chiamate o restituisce dati prestabiliti. Esistono librerie, come Mockito, che generano questi oggetti; per cominciare è più istruttivo scriverli a mano.

```text
interface Notificatore { void invia(String messaggio); }

class NotificatoreFinto implements Notificatore {
    final List<String> inviati = new ArrayList<>();
    public void invia(String m) { inviati.add(m); }
}
```

## 11. Sviluppo guidato dai test

Nel **TDD** (*Test-Driven Development*) si lavora a piccoli cicli:

1. **rosso:** si scrive un test per un comportamento che ancora manca, e fallisce;  
2. **verde:** si scrive il codice più semplice che lo fa passare;  
3. **miglioramento:** si riordina il codice (*refactoring*), tenendo i test verdi.  

Anche senza seguire il TDD, quando si trova un difetto è una buona abitudine **scrivere prima un test che lo riproduce**, poi correggerlo.

## Errori frequenti

| Errore o sintomo | Causa | Correzione |
|---|---|---|
| `Tests run: 0` | nome della classe, cartella o versione del surefire non adatti | classi `...Test` in `src/test/java` e plugin recente |
| `package org.junit.jupiter.api does not exist` | dipendenza mancante, o test in `src/main/java` | controllare POM e cartella |
| il test passa sempre | nessuna asserzione | verificare il risultato |
| atteso e ottenuto invertiti | messaggi fuorvianti | `assertEquals(atteso, ottenuto)` |
| confronto di `double` senza tolleranza | fallimenti per arrotondamenti | aggiungere la tolleranza |
| test che dipendono dall'ordine | risultati instabili | preparare i dati in ogni test |
| `try`/`catch` per verificare un'eccezione, senza controllare il caso in cui non arriva | il test passa a torto | usare `assertThrows` |
| tante istruzioni dentro `assertThrows` | non si sa quale ha lanciato | lasciare solo la chiamata sotto esame |
| mescolare `import` di JUnit 4 e Jupiter | test ignorati o errori | usare solo `org.junit.jupiter` |
| `assertEquals` su oggetti senza `equals` | fallisce per oggetti con gli stessi dati | ridefinire `equals` (lezione 009) |

## Domande di verifica

1. Che cos'è una regressione?  
2. Un programma che supera tutti i test è certamente corretto?  
3. Dove si mettono i test in un progetto Maven?  
4. Quali sono le tre parti di un test?  
5. Perché conta l'ordine degli argomenti di `assertEquals`?  
6. Quando viene eseguito un metodo `@BeforeEach`?  
7. Perché i test devono essere indipendenti?  
8. Qual è la differenza tra *failure* ed *error*?  
9. Che cosa sono i valori al limite?  
10. Perché una copertura completa non garantisce l'assenza di errori?  

## Esercizi

Le soluzioni sono in `017_test_automatici_con_junit_soluzioni.md`.

### Base

- **E017.1** Eseguire il progetto `calcolatrice`, aggiungere il metodo `sottrai` e i suoi test.  
- **E017.2** Introdurre di proposito un errore in `somma`, leggere il rapporto e correggere.  

### Intermedio

- **E017.3** Scrivere i test per `static boolean isBisestile(int anno)`, usando un test parametrico.  
- **E017.4** Scrivere i test per `static boolean isPalindroma(String s)` della lezione 003, stabilendo il comportamento con stringa vuota e `null`.  
- **E017.5** Scrivere i test per una classe `Serbatoio` (lezione 005), controllando lo stato dopo ogni operazione rifiutata.  

### Avanzato

- **E017.6** Sviluppare con il TDD la classe `CarrelloSpesa`, con aggiunta, rimozione, totale e sconto del 10% sopra i 100 euro. Annotare i cicli eseguiti.  
- **E017.7** Provare la classe `Registro` che invia notifiche (E008.8) usando un notificatore finto.  

## Riferimenti

- JUnit User Guide: <https://docs.junit.org/current/user-guide/>  
