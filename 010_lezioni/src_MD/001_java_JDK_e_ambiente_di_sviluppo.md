# 001 - Java, JDK e ambiente di sviluppo

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare che cosa succede dal file sorgente all'esecuzione;  
- distinguere JDK, JRE e JVM;  
- scrivere, compilare ed eseguire un programma da terminale;  
- leggere un messaggio di errore e capire se arriva dal compilatore o dall'esecuzione;  
- scegliere uno strumento per scrivere il codice.  

## Prerequisiti

- Saper creare cartelle e file di testo.  
- Saper aprire un terminale e spostarsi tra le cartelle (`cd`, `ls` in Linux e macOS, `cd`, `dir` in Windows).  
- Conoscere variabili, selezioni e cicli in almeno un linguaggio di programmazione.  

## 1. Che cos'è Java

Java è un linguaggio di programmazione:

- **di uso generale**: non è legato a un tipo particolare di applicazione;  
- **orientato agli oggetti**: un programma è organizzato in classi e oggetti;  
- **a tipizzazione statica**: il tipo di ogni variabile è noto al momento della compilazione, e molti errori vengono scoperti prima di eseguire il programma;  
- **portabile**: lo stesso programma compilato può essere eseguito su sistemi diversi.  

È molto usato nelle applicazioni aziendali, nei servizi lato server (backend) e nelle applicazioni Android.

In queste lezioni si usa **Java 21**, una versione LTS (*Long Term Support*), cioè con aggiornamenti per un periodo lungo.

## 2. Dal sorgente all'esecuzione

Molti linguaggi vengono tradotti direttamente in istruzioni per uno specifico processore. Java usa un passaggio intermedio.

1. Si scrive il **codice sorgente** in un file con estensione `.java`.  
2. Il **compilatore** `javac` controlla il codice e lo traduce in **bytecode**, salvato in file `.class`.  
3. La **Java Virtual Machine** (JVM), avviata con il comando `java`, esegue il bytecode.  

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    A["Saluto.java<br>sorgente"] -->|javac| B["Saluto.class<br>bytecode"]
    B -->|java| C["JVM<br>esecuzione"]
```

Il bytecode non dipende dal sistema operativo. Dipende dal sistema operativo la JVM: ne esiste una per Windows, una per Linux, una per macOS. Per questo lo stesso file `.class` può essere eseguito su tutti e tre.

La JVM non si limita a interpretare il bytecode un'istruzione alla volta: durante l'esecuzione traduce in codice macchina le parti usate più spesso. Questa tecnica si chiama compilazione **JIT** (*Just In Time*).

La portabilità non è automatica in ogni caso. Un programma semplice funziona ovunque senza modifiche, ma un programma può diventare dipendente dal sistema se, per esempio, contiene percorsi scritti come `C:\dati\file.txt`.

### JVM, JRE e JDK

| Sigla | Nome | Contenuto | A che cosa serve |
|---|---|---|---|
| JVM | Java Virtual Machine | il motore di esecuzione | eseguire il bytecode |
| JRE | Java Runtime Environment | JVM e librerie standard | eseguire programmi Java |
| JDK | Java Development Kit | tutto ciò che serve per eseguire, più `javac`, `jar`, `jshell` e altri strumenti | sviluppare programmi Java |

Per programmare serve il **JDK**. Nelle versioni attuali di solito si installa direttamente il JDK, senza un JRE separato.

## 3. Installare e verificare il JDK

La procedura di installazione dipende dal sistema operativo e cambia nel tempo: conviene seguire un tutorial **aggiornato** al momento dell'installazione, oppure le istruzioni del distributore scelto. Esempio di tutorial, aggiornato quando sono state scritte queste note: <https://www.youtube.com/watch?v=Ibi7ZFsOwF8>. Una distribuzione gratuita molto usata è Eclipse Temurin (<https://adoptium.net/>). In molte distribuzioni Linux il JDK si installa con il gestore dei pacchetti.

Dopo l'installazione, aprire un **nuovo** terminale ed eseguire:

```text
java -version
javac -version
```

Entrambi i comandi devono rispondere, e il numero principale della versione deve essere lo stesso (per queste lezioni, 21 o successivo).

| Situazione | Causa probabile | Che cosa fare |
|---|---|---|
| `javac` non viene trovato, `java` sì | è installato solo un ambiente di esecuzione, oppure la cartella `bin` del JDK non è nel `PATH` | installare il JDK e controllare il `PATH` |
| nessuno dei due viene trovato | JDK non installato, oppure terminale aperto prima dell'installazione | chiudere e riaprire il terminale, poi controllare il `PATH` |
| le due versioni sono diverse | sono installate più versioni di Java | controllare quale viene per prima nel `PATH` (`which java` in Linux, `where java` in Windows) |

Il **PATH** è una variabile di ambiente che contiene l'elenco delle cartelle in cui il sistema cerca i comandi.

Se si compila con una versione più recente di quella usata per eseguire, l'esecuzione fallisce con l'errore `UnsupportedClassVersionError`. Si può chiedere al compilatore di produrre bytecode per una versione precisa:

```text
javac --release 21 Saluto.java
```

## 4. Il primo programma

Creare una cartella di lavoro e, al suo interno, il file `Saluto.java`:

```java
// File: Saluto.java
public class Saluto {
    public static void main(String[] args) {
        System.out.println("Ciao! Il tuo primo programma Java funziona.");
    }
}
```

Per ora non è necessario capire tutte le parole: verranno spiegate nelle prossime lezioni.

| Parte | Significato |
|---|---|
| `public class Saluto` | dichiara una classe di nome `Saluto`; in Java tutto il codice sta dentro classi (o tipi simili) |
| `public static void main(String[] args)` | il metodo da cui parte l'esecuzione |
| `System.out.println(...)` | scrive una riga sullo schermo |
| `{ }` | delimitano il corpo della classe e del metodo |
| `;` | termina un'istruzione |

Regole da rispettare:

- una classe `public` deve stare in un file con **lo stesso nome** della classe, maiuscole comprese: `Saluto` in `Saluto.java`;  
- Java distingue maiuscole e minuscole: `System` e `system` sono nomi diversi;  
- per convenzione il nome di una classe inizia con la maiuscola e usa la notazione *CamelCase*: `ContoCorrente`.  

### Compilare ed eseguire

Nel terminale, dalla cartella che contiene il file:

```text
$ javac Saluto.java
$ ls
Saluto.class  Saluto.java
$ java Saluto
Ciao! Il tuo primo programma Java funziona.
```

In Windows il comando per elencare i file è `dir`.

- A `javac` si passa il **nome del file**, con estensione `.java`.  
- A `java` si passa il **nome della classe**, senza estensione `.class`.  

`javac` non stampa niente se la compilazione riesce.

### Esecuzione diretta del sorgente

Per un programma contenuto in un solo file si può scrivere:

```text
java Saluto.java
```

Il sorgente viene compilato in memoria ed eseguito subito, senza creare il file `.class`. È comodo per le prove veloci. In queste lezioni si usano anche i due passaggi separati, perché mostrano che cosa succede davvero e sono necessari per i progetti con più file.

### jshell

Il JDK include `jshell`, che esegue singole istruzioni appena vengono scritte. Serve per fare esperimenti.

```text
$ jshell
jshell> int x = 7
x ==> 7
jshell> x * 6
$2 ==> 42
jshell> /exit
```

## 5. Leggere gli errori

Gli errori possono comparire in momenti diversi.

| Tipo | Quando compare | Chi lo segnala | Esempio |
|---|---|---|---|
| errore di compilazione | durante la compilazione | `javac` | punto e virgola mancante, tipo sbagliato |
| errore in esecuzione | mentre il programma gira | la JVM, con un'**eccezione** | divisione intera per zero |
| errore logico | il programma termina, ma il risultato è sbagliato | nessuno: lo si scopre provando il programma | formula errata |

Esempio di errore di compilazione: nel programma manca il punto e virgola dopo l'istruzione di stampa.

```text
Saluto.java:3: error: ';' expected
        System.out.println("Ciao")
                                  ^
1 error
```

Il messaggio indica il file, il **numero di riga**, il problema e, con il simbolo `^`, la posizione.

Metodo di lavoro:

1. leggere il **primo** errore, perché i successivi spesso ne sono conseguenze;  
2. andare alla riga indicata e controllare anche quella precedente;  
3. correggere, salvare e compilare di nuovo.  

Se si modifica il sorgente senza ricompilare, il comando `java Saluto` esegue ancora il vecchio file `.class`.

## 6. Con che cosa scrivere il codice

Un **editor** serve soprattutto a scrivere codice. Un **IDE** (*Integrated Development Environment*) riunisce editor, compilazione, esecuzione, debug e suggerimenti.

| Strumento | Tipo | Caratteristiche | Complessità |
|---|---|---|---|
| Notepad++ (<https://notepad-plus-plus.org/>) | editor | leggero; obbliga a usare il terminale; solo Windows | bassa |
| BlueJ (<https://www.bluej.org/>) | IDE didattico | mostra classi e oggetti in forma grafica; poco adatto a progetti grandi | bassa |
| Visual Studio Code (<https://code.visualstudio.com/>) | editor estendibile | con l'*Extension Pack for Java* (link sotto la tabella) offre le funzioni di un IDE | media |
| IntelliJ IDEA (<https://www.jetbrains.com/idea/download/>) | IDE | strumenti avanzati per progetti grandi | medio-alta |
| Eclipse (<https://www.eclipse.org/downloads/>) | IDE | strumenti avanzati, molto diffuso | medio-alta |
| NetBeans (<https://netbeans.apache.org/>) | IDE | strumenti avanzati | medio-alta |

Extension Pack for Java per Visual Studio Code: <https://marketplace.visualstudio.com/items?itemName=vscjava.vscode-java-pack>

**Nelle lezioni si usa un solo IDE, scelto a inizio anno.** Chi per interesse personale vuole provare le alternative può farlo in autonomia.

Un consiglio: fare i primi esercizi con un editor e il terminale. Chi sa compilare a mano capisce meglio che cosa fa l'IDE quando qualcosa non funziona.

Un progetto con più file ha di solito cartelle separate per sorgenti, risorse e file compilati. La struttura si studia nelle lezioni su package (005), compilazione e JAR (014) e Maven (015 e 016).

## Errori frequenti

| Errore | Messaggio tipico | Correzione |
|---|---|---|
| nome del file diverso dal nome della classe pubblica | `class Saluto is public, should be declared in a file named Saluto.java` | rendere uguali i due nomi |
| `java Saluto.class` | `Could not find or load main class Saluto.class` | scrivere `java Saluto` |
| comando eseguito dalla cartella sbagliata | `file not found` oppure `Could not find or load main class` | spostarsi con `cd` nella cartella giusta |
| maiuscole sbagliate (`string`, `system`) | `cannot find symbol` | scrivere `String`, `System` |
| virgolette tipografiche copiate da un documento | `illegal character` | usare le virgolette semplici `"` |
| metodo `main` scritto in modo diverso | il programma compila, ma l'avvio segnala che il metodo `main` non è stato trovato | usare `public static void main(String[] args)` |

## Domande di verifica

1. Qual è la differenza tra codice sorgente e bytecode?  
2. Perché lo stesso file `.class` può essere eseguito su sistemi operativi diversi?  
3. Quali strumenti contiene il JDK che non servono per la sola esecuzione?  
4. Perché a `javac` si passa `Saluto.java` e a `java` si passa `Saluto`?  
5. Un programma compila ma calcola una media sbagliata. Di che tipo di errore si tratta?  
6. A che cosa serve la variabile `PATH`?  
7. In quale caso si ottiene `UnsupportedClassVersionError`?  

## Esercizi

Le soluzioni sono in `001_java_JDK_e_ambiente_di_sviluppo_soluzioni.md`.

### Base

- **E001.1** Verificare le versioni di `java` e `javac` installate e annotarle.  
- **E001.2** Scrivere la classe `DueRighe`, che stampa due frasi su due righe diverse.  
- **E001.3** Scrivere la classe `Istruzioni`, che stampa le tre righe seguenti:  

```text
1. Accendere il dispositivo
2. Attendere il caricamento
3. Selezionare una funzione
```

- **E001.4** Scrivere la classe `Sigle`, che stampa una breve definizione di JVM, JRE e JDK. Compilare ed eseguire da terminale.  

### Intermedio

- **E001.5** Compilare `DueRighe.java` mettendo il file `.class` in una cartella `bin`, con l'opzione `-d`. Eseguire poi il programma indicando dove si trova la classe, con l'opzione `-cp`.  
- **E001.6** Introdurre in `DueRighe`, uno alla volta, questi errori: togliere un punto e virgola; scrivere `system` al posto di `System`; togliere l'ultima parentesi graffa. Per ogni errore annotare riga e messaggio di `javac`.  

### Avanzato

- **E001.7** Modificare il testo stampato da un programma, salvare ed eseguirlo senza ricompilare. Spiegare il risultato. Ripetere con `java NomeFile.java` e spiegare la differenza.  
