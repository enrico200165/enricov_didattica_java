# 015 - Strumenti di build, livello 2: librerie e Maven

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare che cos'è una libreria di terzi e come si usa;  
- creare da zero un progetto Maven e leggerne il `pom.xml`;  
- usare le fasi del ciclo di vita;  
- aggiungere dipendenze e capire che cosa sono scope e dipendenze transitive;  
- produrre un JAR eseguibile, anche con le dipendenze;  
- usare Maven da terminale e da un IDE.  

## Prerequisiti

- Lezione 014.  
- Una connessione a Internet per il primo scaricamento di plugin e librerie.  

## 1. Librerie di terzi

Raramente si scrive tutto da soli. Per leggere JSON, registrare messaggi, eseguire test esistono **librerie** pronte, distribuite come file JAR.

Usarle a mano significa:

1. trovare la libreria e scaricare il JAR da una fonte affidabile;  
2. scaricare anche le librerie di cui **essa** ha bisogno;  
3. scegliere versioni compatibili tra loro;  
4. aggiungere tutto al classpath, in compilazione e in esecuzione;  
5. ripetere tutto quando cambia una versione, su ogni computer.  

Prima di scegliere una libreria controllare: **licenza**, se è mantenuta, documentazione, vulnerabilità note, e se serve davvero.

## 2. Il problema che Maven risolve

Con un solo file bastano `javac Main.java` e `java Main`. Un progetto reale è composto da molti file `.java`, usa librerie scritte da altri, deve produrre un archivio e deve poter essere ricostruito **nello stesso modo** da chiunque.

Uno **strumento di build** (*build tool*) compila, scarica le librerie, esegue i test e produce il file finale. **Maven** è uno dei più diffusi in Java.

Maven legge la descrizione del progetto dal file **`pom.xml`**. POM significa *Project Object Model*.

Maven si basa su tre idee:

1. **convenzioni invece di configurazione**: se si rispetta la struttura prevista, non serve spiegare dove sono i file;  
2. **gestione automatica delle dipendenze**;  
3. **build ripetibile** con pochi comandi.  

## 3. Le coordinate: groupId, artifactId, version

Ogni progetto e ogni libreria pubblicata sono identificati da tre informazioni, la terna **GAV**.

| Elemento | Significato | Esempio |
|---|---|---|
| `groupId` | organizzazione o autore, spesso un dominio rovesciato | `com.google.code.gson` |
| `artifactId` | nome del progetto o della libreria | `gson` |
| `version` | versione | `2.15.0` |

La terna è l'**indirizzo** con cui una libreria si trova in un repository.

Una versione che termina con `-SNAPSHOT`, come `1.0-SNAPSHOT`, è una versione in sviluppo, che può cambiare mantenendo lo stesso nome. Una versione senza il suffisso indica un rilascio che, una volta pubblicato nel repository centrale, non viene più modificato.

Le versioni con sigle come `alpha`, `beta`, `M1` o `RC` sono **anteprime**: nei progetti scolastici usare i rilasci stabili.

## 4. La struttura standard

```text
progetto/
    pom.xml
    src/
        main/
            java/          codice del programma
            resources/     risorse e configurazioni
        test/
            java/          codice dei test
            resources/     risorse dei test
    target/                generata da Maven
```

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    R[Cartella del progetto] --> S1[src/main/java]
    R --> S2[src/main/resources]
    R --> S3[src/test/java]
    R --> PM[pom.xml]

    S1 --> D1[Codice dell'applicazione]
    S2 --> D2[File di configurazione]
    S3 --> D3[Test automatici]
```

La cartella `target/` contiene tutto ciò che Maven produce: non va modificata a mano né messa sotto controllo di versione.

Documentazione: Standard Directory Layout: <https://maven.apache.org/guides/introduction/introduction-to-the-standard-directory-layout.html>.

## 5. Installare Maven

Maven richiede un JDK. Si scarica dalla pagina ufficiale Download Apache Maven: <https://maven.apache.org/download.cgi> e si installa seguendo le istruzioni: <https://maven.apache.org/install.html>: in sintesi, si scompatta l'archivio e si aggiunge la cartella `bin` al `PATH`. In molte distribuzioni Linux è disponibile anche tra i pacchetti, spesso in una versione meno recente.

Verifica:

```text
mvn -version
```

L'output indica la versione di Maven **e la versione di Java** che Maven userà. Controllare che sia un JDK 21 o successivo. Se è sbagliata, impostare la variabile di ambiente `JAVA_HOME` con la cartella del JDK corretto.

**Versioni:** quando queste note sono state scritte (dicembre 2026) la versione stabile consigliata era **Maven 3.10.2**. Maven 4 era disponibile solo come *release candidate*. Gli esempi di questa lezione usano Maven 3.

## 6. Progetto 1: il primo progetto, a mano

Costruire un progetto senza generatori permette di vedere ogni pezzo.

```text
hello-maven/
    pom.xml
    src/main/java/org/example/Main.java
```

```java
// File: src/main/java/org/example/Main.java
package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Ciao da Maven");
    }
}
```

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>org.example</groupId>
    <artifactId>hello-maven</artifactId>
    <version>1.0</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>
</project>
```

| Elemento | Significato |
|---|---|
| `modelVersion` | versione del formato del POM; con Maven 3 è `4.0.0` (non è la versione di Maven) |
| `groupId`, `artifactId`, `version` | coordinate del progetto |
| `maven.compiler.release` | versione di Java per cui compilare |
| `project.build.sourceEncoding` | codifica dei file sorgenti |

In molti progetti si trovano `maven.compiler.source` e `maven.compiler.target`. La proprietà `release` è preferibile, perché controlla anche che si usino solo le funzioni di libreria della versione scelta.

Dalla cartella `hello-maven`:

```text
mvn compile
java -cp target/classes org.example.Main
```

La prima volta Maven scarica i plugin che gli servono: è normale che richieda tempo. Alla fine deve comparire `BUILD SUCCESS`.

```text
mvn package
```

Si ottiene `target/hello-maven-1.0.jar`. Eseguendo però `java -jar target/hello-maven-1.0.jar`, **Java** segnala `no main manifest attribute`: Maven non indica da solo la classe di avvio. Va dichiarata configurando il plugin che crea il JAR (sezione 9).

Documentazione: Maven in 5 Minutes: <https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html>, Introduction to the POM: <https://maven.apache.org/guides/introduction/introduction-to-the-pom.html>.

## 7. Ciclo di vita, fasi, plugin e goal

I comandi `compile`, `test`, `package` non sono indipendenti: sono **fasi** di un **ciclo di vita** ordinato. Le principali del ciclo `default` sono:

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    A[validate] --> B[compile]
    B --> C[test]
    C --> D[package]
    D --> E[verify]
    E --> F[install]
    F --> G[deploy]
```

Il diagramma è semplificato: tra queste ci sono altre fasi intermedie.

**Eseguendo una fase si eseguono anche tutte quelle precedenti.** `mvn package` compila, esegue i test e poi crea il pacchetto. Se un test fallisce, il pacchetto non viene creato.

| Comando | Effetto |
|---|---|
| `mvn compile` | compila il codice in `target/classes` |
| `mvn test` | compila ed esegue i test |
| `mvn package` | crea il JAR in `target/` |
| `mvn verify` | esegue anche gli eventuali controlli successivi al pacchetto |
| `mvn install` | copia il pacchetto nel repository locale, per usarlo da altri progetti sullo stesso computer |
| `mvn deploy` | pubblica in un repository remoto (non serve a scuola) |
| `mvn clean` | cancella `target/` |
| `mvn clean package` | ricostruisce da zero |

`clean` appartiene a un ciclo separato: `mvn clean package` esegue prima la pulizia, poi `package` con le fasi che lo precedono.

Una fase da sola non fa niente: il lavoro è svolto dai **plugin**. Ogni azione di un plugin si chiama **goal**. Per esempio alla fase `compile` è collegato il goal `compile` del *compiler plugin*; ai test il *surefire plugin*; al pacchetto il *jar plugin*.

Un goal si può anche chiamare direttamente, nella forma `plugin:goal`, per esempio `mvn dependency:tree`.

Molti plugin sono già collegati alle fasi: per questo un POM minimo funziona. Si dichiara un plugin per **fissarne la versione**, così la build si comporta nello stesso modo nel tempo, oppure per **configurarlo**.

Documentazione: Introduction to the Build Lifecycle: <https://maven.apache.org/guides/introduction/introduction-to-the-lifecycle.html>.

## 8. Le dipendenze

Una **dipendenza** è una libreria di cui il progetto ha bisogno. Si dichiara con le coordinate:

```text
<dependencies>
    <dependency>
        <groupId>com.google.code.gson</groupId>
        <artifactId>gson</artifactId>
        <version>2.15.0</version>
    </dependency>
</dependencies>
```

Non si scaricano JAR a mano: lo fa Maven.

### Dove si trovano

Maven cerca prima nel **repository locale**, di norma `~/.m2/repository` in Linux e macOS, `C:\Users\NOMEUTENTE\.m2\repository` in Windows. Se la libreria manca, la scarica dal **repository centrale** e la conserva.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    A[Maven cerca la dipendenza] --> B{È nel repository locale?}
    B -- sì --> C[La usa]
    B -- no --> D[La scarica dal repository centrale]
    D --> E[La salva nel repository locale]
    E --> C
```

Il repository centrale si può esplorare:

- ricerca: <https://search.maven.org>;  
- contenuto: <https://repo.maven.apache.org/maven2/>;  
- esempio, le versioni di JUnit Jupiter: <https://repo1.maven.org/maven2/org/junit/jupiter/junit-jupiter/>.  

Osservare come il `groupId`, con i punti trasformati in cartelle, l'`artifactId` e la `version` formino il percorso: è il modo migliore per capire le coordinate. Nella ricerca si trova anche il blocco XML da copiare nel POM.

**Sicurezza:** una dipendenza è codice altrui che viene eseguito con il programma. Controllare con attenzione `groupId` e `artifactId`: esistono pacchetti con nomi ingannevoli.

### Scope

Lo **scope** stabilisce quando serve la dipendenza.

| Scope | Compilazione | Test | Esecuzione | Uso tipico |
|---|---|---|---|---|
| `compile` (predefinito) | sì | sì | sì | librerie usate dal programma |
| `test` | solo per i test | sì | no | JUnit |
| `provided` | sì | sì | no: la fornisce l'ambiente | API di un server |
| `runtime` | no per il codice principale | sì | sì | implementazioni usate solo in esecuzione |

### Dipendenze transitive

Se una libreria dipende da altre, Maven scarica anche quelle. Per vedere l'albero:

```text
mvn dependency:tree
```

Se due librerie richiedono versioni diverse della stessa dipendenza, Maven ne sceglie una sola: quella dichiarata più vicino alla radice dell'albero e, a parità di distanza, la prima. Per imporre una versione la si dichiara direttamente, oppure si usa `dependencyManagement` (lezione 016).

## 9. Progetto 2: una libreria vera e un JAR eseguibile

Il programma trasforma oggetti in **JSON**, un formato testuale molto usato per scambiare dati, con la libreria **Gson** di Google.

```text
rubrica-json/
    pom.xml
    src/main/java/it/scuola/rubrica/Contatto.java
    src/main/java/it/scuola/rubrica/App.java
```

```java
// File: src/main/java/it/scuola/rubrica/Contatto.java
package it.scuola.rubrica;

public record Contatto(String nome, String telefono) {
}
```

```java
// File: src/main/java/it/scuola/rubrica/App.java
package it.scuola.rubrica;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class App {
    public static void main(String[] args) {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        String json = gson.toJson(new Contatto("Anna", "333-111"));
        System.out.println(json);

        Contatto letto = gson.fromJson(json, Contatto.class);
        System.out.println(letto);
    }
}
```

Con questa libreria, in lettura il record usa il proprio costruttore: eventuali controlli nel costruttore compatto vengono eseguiti. Un campo assente nel JSON arriva però come `null` (o zero), quindi i controlli servono.

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>rubrica-json</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <dependencies>
        <dependency>
            <groupId>com.google.code.gson</groupId>
            <artifactId>gson</artifactId>
            <version>2.15.0</version>
        </dependency>
    </dependencies>

    <build>
        <plugins>
            <!-- eseguire il programma con: mvn compile exec:java -->
            <plugin>
                <groupId>org.codehaus.mojo</groupId>
                <artifactId>exec-maven-plugin</artifactId>
                <version>3.8.0</version>
                <configuration>
                    <mainClass>it.scuola.rubrica.App</mainClass>
                </configuration>
            </plugin>

            <!-- crea un JAR eseguibile che contiene anche le dipendenze -->
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.6.2</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>it.scuola.rubrica.App</mainClass>
                                </transformer>
                            </transformers>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
</project>
```

Due modi per eseguire:

```text
mvn compile exec:java
```

```text
mvn clean package
java -jar target/rubrica-json-1.0-SNAPSHOT.jar
```

### Perché serve un JAR "completo"

Il JAR normale contiene **solo le classi del progetto**: eseguito da solo darebbe `NoClassDefFoundError` per Gson. Il **shade plugin** produce un JAR che include anche le dipendenze (*uber JAR* o *fat JAR*). Quando si unisce codice di più librerie possono comparire avvisi di file duplicati: vanno letti. Distribuendo il risultato si devono rispettare le licenze delle librerie incluse.

Se il programma **non ha dipendenze** basta configurare il jar plugin:

```text
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-jar-plugin</artifactId>
    <version>3.5.1</version>
    <configuration>
        <archive>
            <manifest>
                <mainClass>org.example.Main</mainClass>
            </manifest>
        </archive>
    </configuration>
</plugin>
```

## 10. Creare un progetto con un archetype

Un **archetype** è un modello che genera un progetto iniziale.

```text
mvn archetype:generate -DgroupId=it.scuola -DartifactId=nuovo-progetto \
    -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 \
    -DinteractiveMode=false
```

In Windows scrivere il comando su una sola riga. Dopo la generazione **controllare il `pom.xml`**: la versione di Java e quelle di librerie e plugin vanno verificate e, se necessario, aggiornate.

## 11. Maven negli IDE

Gli IDE non sostituiscono Maven: leggono lo **stesso `pom.xml`** e mostrano la build in un'interfaccia grafica. Un progetto che funziona da terminale si apre in qualsiasi IDE, e viceversa.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart TD
    CMD[Terminale] --> M[Maven]
    I1[IntelliJ IDEA] --> M
    I2[Visual Studio Code] --> M
    I3[NetBeans] --> M
    M --> P[pom.xml]
    M --> T[target/]
```

I nomi dei menu possono cambiare con le versioni.

- **IntelliJ IDEA:** *File → Open* sulla cartella con il `pom.xml`; per un progetto nuovo *File → New → Project*, scegliendo Maven. La finestra *Maven* elenca le fasi, eseguibili con un doppio clic. Dopo avere modificato il POM occorre ricaricare il progetto, se l'IDE lo propone. Documentazione: <https://www.jetbrains.com/help/idea/maven.html>.  
- **Visual Studio Code:** installare l'*Extension Pack for Java*, che comprende *Maven for Java*. Aprendo una cartella con un `pom.xml` compare il pannello Maven. Per l'uso dal terminale integrato serve Maven installato nel sistema. Documentazione: <https://code.visualstudio.com/docs/java/java-build#_maven>.  
- **NetBeans:** riconosce i progetti Maven senza estensioni; *File → Open Project*. *Clean and Build* ricostruisce il progetto.  

Gli IDE possono usare una copia di Maven incorporata, diversa da quella del terminale. Se i risultati differiscono, controllare quale Maven e quale JDK usano.

## 12. Progetto guidato: Persona, Studente, Main

Costruire da terminale un programma con tre classi: `Persona` (nome ed età, metodo `descrivi()`), `Studente` (sottoclasse con classe e media, ridefinisce `descrivi()` e offre `promosso()`) e `Main`. Riprende le lezioni 006 e 007; sull'ereditarietà si veda anche Java Tutorials, Subclasses: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>.

### Passo 0: verificare gli strumenti

```text
java -version
javac -version
mvn -version
```

### Passo 1: creare le cartelle

Linux e macOS:

```text
mkdir -p persone_mvnprj/src/main/java/it/scuola/persone
cd persone_mvnprj
```

Windows:

```cmd
mkdir persone_mvnprj\src\main\java\it\scuola\persone
cd persone_mvnprj
```

### Passo 2: i file

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
                             https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>it.scuola</groupId>
    <artifactId>persone</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-jar-plugin</artifactId>
                <version>3.5.1</version>
                <configuration>
                    <archive>
                        <manifest>
                            <mainClass>it.scuola.persone.Main</mainClass>
                        </manifest>
                    </archive>
                </configuration>
            </plugin>
        </plugins>
    </build>
</project>
```

```java
// File: src/main/java/it/scuola/persone/Persona.java
package it.scuola.persone;

public class Persona {
    private final String nome;
    private final int eta;

    public Persona(String nome, int eta) {
        this.nome = nome;
        this.eta = eta;
    }

    public String descrivi() {
        return "Nome: " + nome + ", età: " + eta;
    }
}
```

```java
// File: src/main/java/it/scuola/persone/Studente.java
package it.scuola.persone;

public class Studente extends Persona {
    private final String classe;
    private final double media;

    public Studente(String nome, int eta, String classe, double media) {
        super(nome, eta);
        this.classe = classe;
        this.media = media;
    }

    @Override
    public String descrivi() {
        return super.descrivi() + ", classe: " + classe + ", media: " + media;
    }

    public boolean promosso() {
        return media >= 6;
    }
}
```

```java
// File: src/main/java/it/scuola/persone/Main.java
package it.scuola.persone;

public class Main {
    public static void main(String[] args) {
        Persona[] persone = {
            new Persona("Mario", 45),
            new Studente("Anna", 16, "3B", 7.5),
            new Studente("Luca", 17, "4A", 5.2)
        };
        for (Persona p : persone) {
            System.out.println(p.descrivi());
            if (p instanceof Studente s) {
                System.out.println("Promosso: " + s.promosso());
            }
        }
    }
}
```

### Passo 3: compilare ed eseguire

```text
mvn compile
java -cp target/classes it.scuola.persone.Main
mvn package
java -jar target/persone-1.0-SNAPSHOT.jar
```

Output:

```text
Nome: Mario, età: 45
Nome: Anna, età: 16, classe: 3B, media: 7.5
Promosso: true
Nome: Luca, età: 17, classe: 4A, media: 5.2
Promosso: false
```

In alcuni terminali Windows le lettere accentate possono essere visualizzate in modo errato: dipende dalla codifica del terminale.

### Passo 4: pulire

```text
mvn clean
```

## Errori frequenti

| Sintomo | Causa probabile | Soluzione |
|---|---|---|
| `mvn` non trovato | Maven non installato o non nel `PATH` | installare e riaprire il terminale |
| `there is no POM in this directory` | cartella sbagliata | entrare nella cartella con `pom.xml` |
| `release version 21 not supported` | Maven usa un JDK più vecchio | controllare `mvn -version` e `JAVA_HOME` |
| `package ... does not exist` | dipendenza mancante o con scope sbagliato | controllare il POM |
| `Could not resolve dependencies` | coordinate errate o rete assente | controllare le coordinate, la rete ed eventuali proxy |
| il build riesce ma le classi mancano | sorgenti fuori da `src/main/java` | rispettare la struttura |
| `no main manifest attribute` | classe di avvio non configurata | configurare jar o shade plugin |
| `NoClassDefFoundError` con `java -jar` | dipendenze non incluse | usare lo shade plugin o il classpath |
| errore nel `pom.xml` | XML non valido | controllare che ogni elemento sia chiuso |

Leggendo un errore di Maven, cercare la **prima** riga `[ERROR]` significativa. Con `mvn -e` si ottengono più dettagli; con `mvn -X` moltissimi.

## Domande di verifica

1. Quali problemi risolve uno strumento di build?  
2. Che cosa sono le coordinate GAV?  
3. Perché Maven non ha bisogno che si indichi dove sono i sorgenti?  
4. Che cosa succede eseguendo `mvn package`?  
5. Qual è la differenza tra fase, plugin e goal?  
6. Che cosa sono gli scope? Perché JUnit ha scope `test`?  
7. Che cos'è una dipendenza transitiva?  
8. Dove vengono conservate le librerie scaricate?  
9. Perché il JAR normale di `rubrica-json` non si esegue da solo?  
10. Che cosa indica il suffisso `-SNAPSHOT`?  

## Esercizi

Le soluzioni sono in `015_build_livello2_librerie_e_maven_soluzioni.md`.

### Base

- **E015.1** Realizzare a mano `hello-maven`, compilarlo, eseguirlo e creare il JAR.  
- **E015.2** Rendere eseguibile il JAR di `hello-maven`.  
- **E015.3** Completare il progetto guidato Persona-Studente. Prima scrivere tutto in un solo file e compilarlo con `javac`, ragionando su qual è il modo più semplice; poi passare a un file per classe con Maven.  

### Intermedio

- **E015.4** In `rubrica-json` salvare in un file JSON un elenco di contatti e rileggerlo.  
- **E015.5** Eseguire `mvn dependency:tree` e spiegare l'output.  
- **E015.6** Confrontare con `jar --list` il JAR prodotto con e senza shade plugin.  

### Avanzato

- **E015.7** Creare due progetti: una libreria, installata con `mvn install`, e un programma che la dichiara come dipendenza.  
- **E015.8** Generare un progetto con l'archetype, aggiornarne il POM per Java 21 e spiegare ogni modifica.  

## Riferimenti

- Apache Maven, sito ufficiale: <https://maven.apache.org/>  
- Maven Getting Started Guide: <https://maven.apache.org/guides/getting-started/index.html>  
- Maven Central Repository: <https://repo.maven.apache.org/maven2/>  
