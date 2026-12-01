# 016 - Strumenti di build, livello 3: logging e build avanzata

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare perché il logging è preferibile alle stampe di controllo;  
- usare SLF4J con Logback: livelli, messaggi parametrici, eccezioni;  
- configurare formato, destinazione e livelli;  
- rendere ripetibile e ordinata una build Maven (proprietà, versioni, wrapper);  
- sapere che cosa sono profili e progetti multimodulo.  

## Prerequisiti

- Lezioni 010 e 015.  

## 1. Perché non bastano le `println`

Le stampe di controllo sono comode, ma:

- vanno cancellate o commentate quando non servono più;  
- non hanno un livello di importanza;  
- non indicano quando e da dove arriva il messaggio;  
- si mescolano con l'output destinato all'utente;  
- per scriverle in un file bisogna modificare il codice.  

Un sistema di **logging** registra messaggi con un **livello** di importanza, e con una configurazione esterna al codice stabilisce **quali** mostrare, **dove** e **in che formato**.

L'**output del programma** (un menu, un risultato richiesto dall'utente) continua a usare `System.out`. I **log** sono informazioni per chi sviluppa o gestisce il programma.

## 2. Quale libreria

In Java si distinguono:

- l'**interfaccia** (*facade*): le classi che il codice usa per scrivere messaggi;  
- l'**implementazione** (*backend*): ciò che li filtra, formatta e salva.  

| Soluzione | Ruolo | Note |
|---|---|---|
| **SLF4J** | interfaccia | molto usata da applicazioni e librerie |
| **Logback** | implementazione di SLF4J | scelta comune insieme a SLF4J |
| **Log4j 2** | interfaccia e implementazione | alternativa mantenuta, spesso scelta quando si richiede un volume di log molto alto |
| `java.util.logging` | incluso nel JDK | non richiede dipendenze, ma è meno usato nei progetti applicativi |
| Log4j **1.x** | obsoleto | **non usarlo**: non riceve più aggiornamenti |

**In queste lezioni si usa SLF4J con Logback.** È la combinazione indicata più spesso come scelta generale per un nuovo progetto. Non esiste un'autorità che stabilisca "la libreria consigliata": è un orientamento diffuso, da ricontrollare nel tempo. Le versioni degli esempi sono quelle stabili di dicembre 2026: SLF4J 2.0.20 e Logback 1.6.8.

Il codice dipende solo da SLF4J: per cambiare implementazione si modificano le dipendenze e la configurazione, non le classi. È lo stesso principio delle interfacce (lezione 008).

Documentazione: manuale di SLF4J: <https://www.slf4j.org/manual.html>, manuale di Logback: <https://logback.qos.ch/manual/index.html>, download e requisiti di Logback: <https://logback.qos.ch/download.html>.

## 3. Un progetto con il logging

```text
registro-log/
    pom.xml
    src/main/java/it/scuola/log/Registro.java
    src/main/java/it/scuola/log/App.java
    src/main/resources/logback.xml
```

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>registro-log</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <slf4j.version>2.0.20</slf4j.version>
        <logback.version>1.6.8</logback.version>
    </properties>

    <dependencies>
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>${slf4j.version}</version>
        </dependency>
        <dependency>
            <groupId>ch.qos.logback</groupId>
            <artifactId>logback-classic</artifactId>
            <version>${logback.version}</version>
            <scope>runtime</scope>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.8.0</version>
                <configuration>
                    <mainClass>it.scuola.log.App</mainClass>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

- `slf4j-api` ha scope `compile`: il codice la usa.  
- `logback-classic` ha scope `runtime`: serve solo in esecuzione, e il compilatore impedisce di usarne per sbaglio le classi nel codice principale.  

```java
// File: src/main/java/it/scuola/log/Registro.java
package it.scuola.log;

import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Registro {
    private static final Logger log = LoggerFactory.getLogger(Registro.class);

    private final List<Integer> voti = new ArrayList<>();

    public void aggiungi(int voto) {
        log.debug("richiesta di inserimento del voto {}", voto);
        if (voto < 1 || voto > 10) {
            throw new IllegalArgumentException("voto non valido: " + voto);
        }
        voti.add(voto);
        log.info("voto {} inserito, totale voti: {}", voto, voti.size());
        if (voto < 6) {
            log.warn("insufficienza registrata: {}", voto);
        }
    }

    public int quanti() {
        return voti.size();
    }
}
```

```java
// File: src/main/java/it/scuola/log/App.java
package it.scuola.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {
    private static final Logger log = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        log.info("avvio del programma");
        Registro registro = new Registro();

        for (String testo : new String[] {"8", "4", "12", "sette"}) {
            try {
                registro.aggiungi(Integer.parseInt(testo));
            } catch (IllegalArgumentException e) {
                log.error("impossibile registrare '{}'", testo, e);
            }
        }

        System.out.println("Voti registrati: " + registro.quanti());
        log.info("fine del programma");
    }
}
```

```xml
<!-- File: src/main/resources/logback.xml -->
<configuration>
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <encoder>
            <pattern>%d{HH:mm:ss.SSS} %-5level %logger{36} - %msg%n</pattern>
        </encoder>
    </appender>

    <appender name="FILE" class="ch.qos.logback.core.rolling.RollingFileAppender">
        <file>logs/registro.log</file>
        <rollingPolicy class="ch.qos.logback.core.rolling.TimeBasedRollingPolicy">
            <fileNamePattern>logs/registro.%d{yyyy-MM-dd}.log</fileNamePattern>
            <maxHistory>7</maxHistory>
        </rollingPolicy>
        <encoder>
            <charset>UTF-8</charset>
            <pattern>%d{yyyy-MM-dd HH:mm:ss} %-5level [%thread] %logger - %msg%n</pattern>
        </encoder>
    </appender>

    <!-- livello più dettagliato per il nostro package -->
    <logger name="it.scuola.log" level="DEBUG"/>

    <root level="INFO">
        <appender-ref ref="CONSOLE"/>
        <appender-ref ref="FILE"/>
    </root>
</configuration>
```

Si esegue con:

```text
mvn compile exec:java
```

Sulla console compaiono righe simili a queste (orari diversi, tracce dello stack abbreviate):

```text
10:15:02.101 INFO  it.scuola.log.App - avvio del programma
10:15:02.105 DEBUG it.scuola.log.Registro - richiesta di inserimento del voto 8
10:15:02.106 INFO  it.scuola.log.Registro - voto 8 inserito, totale voti: 1
10:15:02.106 DEBUG it.scuola.log.Registro - richiesta di inserimento del voto 4
10:15:02.106 INFO  it.scuola.log.Registro - voto 4 inserito, totale voti: 2
10:15:02.106 WARN  it.scuola.log.Registro - insufficienza registrata: 4
10:15:02.107 DEBUG it.scuola.log.Registro - richiesta di inserimento del voto 12
10:15:02.107 ERROR it.scuola.log.App - impossibile registrare '12'
java.lang.IllegalArgumentException: voto non valido: 12
	at it.scuola.log.Registro.aggiungi(Registro.java:16)
	...
[segue l'errore per 'sette', poi il messaggio di fine]
Voti registrati: 2
```

Gli stessi messaggi vengono scritti in `logs/registro.log`.

## 4. Usare bene i log

### Il logger

```text
private static final Logger log = LoggerFactory.getLogger(Registro.class);
```

Si usa un logger per classe. Il nome del logger è il nome completo della classe: così si possono configurare i livelli per package. Controllare che gli `import` siano quelli di **`org.slf4j`**.

### I livelli

In ordine di importanza crescente:

| Livello | Uso | Esempio |
|---|---|---|
| `TRACE` | dettagli minuti | ogni passo di un ciclo |
| `DEBUG` | informazioni per la ricerca di errori | valori intermedi |
| `INFO` | eventi normali rilevanti | avvio, operazione completata |
| `WARN` | situazione anomala, il programma prosegue | valore sospetto, nuovo tentativo |
| `ERROR` | un'operazione è fallita | file non salvato |

Impostando un livello si vedono i messaggi di quel livello **e di quelli più importanti**. Con `INFO` non si vedono `DEBUG` e `TRACE`.

### Messaggi parametrici

```text
log.debug("studente {} della classe {}", nome, classe);        // corretto
log.debug("studente " + nome + " della classe " + classe);     // da evitare
```

Con `{}` il messaggio viene composto **solo se** il livello è attivo, e il codice è più leggibile. Gli argomenti vengono comunque calcolati: se un calcolo è costoso si controlla prima `log.isDebugEnabled()`.

### Registrare le eccezioni

L'eccezione va passata come **ultimo argomento**, senza un `{}` dedicato: la libreria ne stampa la traccia.

```text
log.error("impossibile salvare {}", percorso, e);                      // corretto
log.error("errore: " + e.getMessage());                                // si perdono tipo e traccia
```

Evitare di **registrare e rilanciare** la stessa eccezione a ogni livello: si otterrebbero molte copie dello stesso errore. Si registra dove viene gestita.

### Che cosa non scrivere nei log

- password, chiavi di accesso, token;  
- dati personali non necessari (la normativa sulla protezione dei dati si applica anche ai log);  
- contenuti enormi.  

I testi forniti dall'utente possono contenere a capo che falsificano righe di log: se rilevante, vanno ripuliti.

## 5. Configurazione

Logback cerca nel classpath il file `logback.xml`; con Maven va in `src/main/resources`. Senza configurazione usa un'impostazione predefinita che scrive sulla console a partire dal livello `DEBUG`.

| Elemento | Funzione |
|---|---|
| `appender` | destinazione dei messaggi (console, file) |
| `encoder` / `pattern` | formato |
| `logger` | livello per un package o una classe |
| `root` | configurazione generale |

| Nel `pattern` | Significato |
|---|---|
| `%d{...}` | data e ora |
| `%-5level` | livello, allineato su 5 caratteri |
| `%logger{36}` | nome del logger, eventualmente abbreviato |
| `%thread` | nome del thread |
| `%msg` | messaggio |
| `%n` | a capo |

L'appender `RollingFileAppender` cambia file ogni giorno e conserva un numero limitato di vecchi file: senza un limite i log possono riempire il disco.

Per tacere i `DEBUG` basta cambiare il `level` nel file, **senza modificare il codice**. Per i test si può mettere un file `logback-test.xml` in `src/test/resources`.

## 6. Proprietà e versioni nel POM

Nel progetto precedente le versioni sono **proprietà**, richiamate con `${nome}`: si cambiano in un solo punto.

Regole per una build ripetibile:

- fissare le versioni di dipendenze **e plugin**;  
- non usare intervalli di versioni né anteprime senza motivo;  
- usare la stessa versione di Maven e la stessa versione di Java su tutti i computer;  
- non dipendere da file che esistono solo sul proprio computer.  

### `dependencyManagement` e BOM

La sezione `dependencyManagement` stabilisce **quali versioni** usare, senza aggiungere da sola le dipendenze. Un **BOM** (*Bill of Materials*) è un POM che elenca versioni compatibili tra loro; importandolo, nelle dipendenze si può omettere la versione. JUnit ne offre uno:

```text
<dependencyManagement>
    <dependencies>
        <dependency>
            <groupId>org.junit</groupId>
            <artifactId>junit-bom</artifactId>
            <version>6.1.3</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

### Controllare gli aggiornamenti

Le librerie ricevono correzioni, anche di sicurezza. Il plugin `versions` segnala le versioni più recenti:

```text
mvn versions:display-dependency-updates
```

Leggere le note di rilascio prima di aggiornare e provare il programma dopo: l'elenco può includere versioni di anteprima.

## 7. Maven Wrapper

Il **wrapper** fa usare a tutti la **stessa versione di Maven**, senza installarla a mano. Si aggiunge una volta sola:

```text
mvn wrapper:wrapper -Dmaven=3.10.2
```

Vengono creati `mvnw` (Linux e macOS), `mvnw.cmd` (Windows) e la cartella `.mvn/`. Questi file **vanno messi sotto controllo di versione**. Poi si usa:

```text
./mvnw clean package          # Linux e macOS
mvnw.cmd clean package        # Windows
```

Il wrapper scarica Maven al primo uso. Eseguire il wrapper di un progetto significa eseguire codice di quel progetto: farlo solo con progetti di cui ci si fida.

## 8. Controllo di versione

File `.gitignore` minimo per un progetto Maven:

```text
target/
logs/
*.class
```

Si conservano `pom.xml`, `src/` e i file del wrapper. **Non** si conservano password e chiavi: si leggono da variabili d'ambiente o da file locali esclusi dal controllo di versione.

```java
// File: LeggiConfigurazione.java
public class LeggiConfigurazione {
    public static void main(String[] args) {
        String chiave = System.getenv("CHIAVE_SERVIZIO");
        if (chiave == null || chiave.isBlank()) {
            System.out.println("Variabile CHIAVE_SERVIZIO non impostata");
        } else {
            System.out.println("Chiave presente");        // mai stamparne il valore
        }
    }
}
```

## 9. Profili e progetti multimodulo

Un **profilo** è un gruppo di impostazioni attivabile quando serve, con `mvn -P nome`.

```text
<profiles>
    <profile>
        <id>controlli</id>
        <properties>
            <maven.compiler.showWarnings>true</maven.compiler.showWarnings>
            <maven.compiler.failOnWarning>true</maven.compiler.failOnWarning>
        </properties>
    </profile>
</profiles>
```

Con `mvn -P controlli compile` gli avvisi del compilatore fanno fallire la build. Usare i profili con moderazione: se la build cambia molto da un profilo all'altro, diventa difficile sapere che cosa si sta costruendo.

Un progetto **multimodulo** ha un POM principale, con `packaging` uguale a `pom`, che elenca più moduli:

```text
negozio/
    pom.xml              <modules> modello, applicazione
    modello/pom.xml
    applicazione/pom.xml
```

Con un solo comando Maven costruisce i moduli nell'ordine richiesto dalle loro dipendenze. Serve nei progetti grandi; per i progetti scolastici di solito basta un modulo.

## Errori frequenti

| Sintomo | Causa | Soluzione |
|---|---|---|
| `No SLF4J providers were found` | manca l'implementazione | aggiungere `logback-classic` |
| compare un avviso di più *provider* | più implementazioni nel classpath | lasciarne una sola |
| i messaggi `DEBUG` non compaiono | livello troppo alto | controllare `logger` e `root` |
| la configurazione è ignorata | file fuori da `src/main/resources` o nome errato | usare `logback.xml` |
| `cannot find symbol` su `info` con `{}` | `Logger` importato da un altro package | importare `org.slf4j.Logger` |
| traccia dello stack assente | eccezione concatenata al messaggio | passarla come ultimo argomento |
| ogni messaggio compare due volte | appender collegato sia al logger sia a `root` | collegarlo una sola volta |
| risultati diversi su due computer | versioni diverse di Java, Maven o plugin | fissare le versioni e usare il wrapper |

## Domande di verifica

1. Quali vantaggi ha il logging rispetto alle `println`?  
2. Che differenza c'è tra SLF4J e Logback?  
3. Perché `logback-classic` può avere scope `runtime`?  
4. Con il livello `WARN`, quali messaggi si vedono?  
5. Perché si usano i segnaposto `{}`?  
6. Come si registra correttamente un'eccezione?  
7. Che cosa non si deve scrivere nei log?  
8. A che cosa serve `dependencyManagement`?  
9. A che cosa serve il Maven Wrapper?  
10. Quali file di un progetto Maven non vanno sotto controllo di versione?  

## Esercizi

Le soluzioni sono in `016_build_livello3_logging_e_build_avanzata_soluzioni.md`.

### Base

- **E016.1** Eseguire `registro-log`; portare il livello del package a `INFO` e a `WARN` e confrontare l'output.  
- **E016.2** Sostituire con il logger le stampe di controllo di un programma scritto in precedenza, lasciando `System.out` per l'output destinato all'utente.  

### Intermedio

- **E016.3** Configurare i log in modo che sulla console compaiano solo `WARN` e `ERROR`, mentre il file contiene anche `DEBUG`.  
- **E016.4** Aggiungere il Maven Wrapper a un progetto ed elencare i file creati.  

### Avanzato

- **E016.5** Rendere eseguibile con `java -jar` il progetto `registro-log`, comprese le dipendenze.  
- **E016.6** Aggiungere un profilo che attiva il fallimento della build in caso di avvisi, introdurre un avviso e osservare il risultato.  
