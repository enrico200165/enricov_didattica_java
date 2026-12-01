# 014 - Strumenti di build, livello 1: compilazione, progetti multifile, classpath e JAR

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

Il percorso sugli strumenti è diviso in tre livelli.

| Livello | Lezione | Contenuto |
|---|---|---|
| 1 - principiante | **014** (questa) | solo gli strumenti del JDK: `javac`, `java`, `jar` |
| 2 - passo successivo | 015 | librerie di terzi e Maven |
| 3 - progetti più completi | 016 | logging e build avanzata |

I test automatici con JUnit sono nella lezione 017.

## Obiettivi

Al termine della lezione si deve saper:

- compilare ed eseguire un programma formato da più file e package;  
- separare sorgenti e file compilati;  
- spiegare e impostare il classpath;  
- creare, ispezionare ed eseguire un archivio JAR;  
- creare e usare una libreria propria;  
- diagnosticare gli errori più comuni.  

## Prerequisiti

- Lezione 001 (primo programma) e lezione 005 (package).  

## 1. Che cos'è una build

Per passare dai sorgenti a un programma da consegnare servono diversi passaggi. L'insieme di questi passaggi si chiama **build**.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    A[sorgenti .java] -->|compilazione| B[bytecode .class]
    B -->|verifica| C[test]
    C -->|impacchettamento| D[archivio .jar]
    D -->|distribuzione| E[utente]
```

| Strumento del JDK | A che cosa serve |
|---|---|
| `javac` | compila |
| `java` | esegue |
| `jar` | crea e ispeziona archivi |
| `javadoc` | genera la documentazione |
| `jdeps` | mostra da quali moduli e package dipende un programma |

Capire i passaggi a mano è utile anche quando poi li eseguirà un IDE o Maven: quando qualcosa non funziona, il problema è quasi sempre in uno di questi.

## 2. Un solo file

```java
// File: Saluto.java
public class Saluto {
    public static void main(String[] args) {
        System.out.println("Ciao! Il tuo primo programma Java funziona!");
    }
}
```

Linux e macOS:

```text
$ mkdir ~/java-prove
$ cd ~/java-prove
$ javac Saluto.java
$ ls
Saluto.class  Saluto.java
$ java Saluto
Ciao! Il tuo primo programma Java funziona!
```

Windows (Prompt dei comandi); il file si può creare con il Blocco note:

```cmd
mkdir C:\JavaTest
cd C:\JavaTest
javac Saluto.java
dir
java Saluto
```

- `javac` riceve **nomi di file**;  
- `java` riceve il **nome di una classe**, senza `.class`.  

## 3. Più file nella stessa cartella

```java
// File: Calcolatrice.java
public class Calcolatrice {
    public int somma(int a, int b) {
        return a + b;
    }

    public int prodotto(int a, int b) {
        return a * b;
    }
}
```

```java
// File: MainApp.java
public class MainApp {
    public static void main(String[] args) {
        Calcolatrice calc = new Calcolatrice();
        System.out.println("5 + 3 = " + calc.somma(5, 3));
        System.out.println("5 * 3 = " + calc.prodotto(5, 3));
    }
}
```

Si possono compilare in diversi modi:

```text
javac Calcolatrice.java MainApp.java     # elencando i file
javac *.java                             # tutti i sorgenti della cartella
javac MainApp.java                       # javac cerca e compila anche Calcolatrice
```

La terza forma funziona perché `javac`, incontrando il nome `Calcolatrice`, cerca il file corrispondente. Non è però garantito che trovi **tutto** ciò che serve e che ricompili ciò che è cambiato: per un risultato prevedibile conviene indicare tutti i file.

Si esegue la classe che contiene il `main`:

```text
java MainApp
```

### La ricompilazione

Dopo avere modificato un sorgente bisogna ricompilare. Un file `.class` vecchio può produrre risultati sorprendenti. Nel dubbio, cancellare i file compilati e ricompilare tutto.

## 4. Package e cartelle

Un progetto vero organizza le classi in package (lezione 005). La **struttura delle cartelle deve rispecchiare il package**: la classe `scuola.matematica.Operazioni` sta in `scuola/matematica/Operazioni.java`.

Si separano inoltre **sorgenti** e **compilati**:

```text
calcolo/
    src/
        scuola/
            app/
                Main.java
            matematica/
                Operazioni.java
    out/                      (creata da javac)
```

```java
// File: src/scuola/matematica/Operazioni.java
package scuola.matematica;

public class Operazioni {
    public static int quadrato(int n) {
        return n * n;
    }

    public static boolean isPari(int n) {
        return n % 2 == 0;
    }
}
```

```java
// File: src/scuola/app/Main.java
package scuola.app;

import scuola.matematica.Operazioni;

public class Main {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i + " -> " + Operazioni.quadrato(i)
                    + (Operazioni.isPari(i) ? " (pari)" : " (dispari)"));
        }
    }
}
```

Tutti i comandi si danno dalla cartella `calcolo`:

```text
javac -d out src/scuola/matematica/Operazioni.java src/scuola/app/Main.java
java -cp out scuola.app.Main
```

| Parte | Significato |
|---|---|
| `-d out` | scrive i `.class` in `out`, creando le sottocartelle dei package |
| `-cp out` | indica **da dove** cercare le classi |
| `scuola.app.Main` | nome **completo** della classe, con i punti |

Risultato:

```text
out/
    scuola/
        app/Main.class
        matematica/Operazioni.class
```

### Compilare molti file

Scrivere l'elenco a mano diventa scomodo. In Linux e macOS:

```text
find src -name "*.java" > sorgenti.txt
javac -d out @sorgenti.txt
```

In Windows:

```cmd
dir /s /b src\*.java > sorgenti.txt
javac -d out @sorgenti.txt
```

`@sorgenti.txt` dice a `javac` di leggere gli argomenti dal file. Se i percorsi contengono spazi, ogni percorso nel file va racchiuso tra virgolette.

In alternativa, con `--source-path` si indica la radice dei sorgenti e si compila a partire dalla classe principale:

```text
javac -d out --source-path src src/scuola/app/Main.java
```

### Opzioni utili di `javac`

| Opzione | Effetto |
|---|---|
| `-d cartella` | destinazione dei `.class` |
| `-cp percorsi` | dove cercare classi già compilate e librerie |
| `--source-path cartella` | dove cercare i sorgenti |
| `--release 21` | compila per Java 21, controllando che si usino solo le sue funzioni di libreria |
| `-Xlint:all` | attiva gli avvisi consigliabili |
| `-encoding UTF-8` | codifica dei sorgenti (in Java 21 UTF-8 è già quella predefinita) |
| `-g` | include informazioni utili al debugger |

**Leggere gli avvisi:** un avviso non blocca la compilazione, ma spesso segnala un problema reale.

## 5. Il classpath

Il **classpath** è l'elenco dei luoghi in cui `javac` e `java` cercano le classi (oltre alla libreria standard, che è trovata automaticamente). Un elemento può essere:

- una **cartella** che è la radice di una gerarchia di package;  
- un **file JAR**.  

| Sistema | Separatore | Esempio |
|---|---|---|
| Linux, macOS | `:` | `-cp out:lib/geometria.jar` |
| Windows | `;` | `-cp "out;lib\geometria.jar"` |

In Linux e macOS il punto e virgola separa i comandi: per questo, e per proteggere gli spazi, conviene racchiudere il classpath tra virgolette.

Regole:

- se non si indica nulla, il classpath è la **cartella corrente** (`.`);  
- indicando `-cp`, la cartella corrente **non è più inclusa**, a meno che compaia nell'elenco;  
- il classpath punta alla **radice** dei package, non alla cartella che contiene il `.class`;  
- si può usare `lib/*` (tra virgolette) per includere tutti i JAR di una cartella;  
- se la stessa classe compare in più posti, in genere viene usata la prima trovata.  

Esiste anche la variabile di ambiente `CLASSPATH`. **È sconsigliata:** vale per tutti i programmi e rende il comportamento diverso da un computer all'altro. Meglio l'opzione `-cp`.

### Esperimenti da fare

Con il progetto `calcolo` compilato:

```text
java -cp out scuola.app.Main            # funziona
java scuola.app.Main                    # Could not find or load main class
java -cp out/scuola/app Main            # errore: radice sbagliata
cd out && java scuola.app.Main          # funziona: la cartella corrente è la radice
```

## 6. Il file JAR

Un **JAR** (*Java ARchive*) è un archivio in formato ZIP che di solito contiene:

1. i file `.class`, con la struttura dei package;  
2. il file `META-INF/MANIFEST.MF`, che descrive l'archivio;  
3. eventuali **risorse** (immagini, file di configurazione).  

Serve a distribuire un programma o una libreria in un unico file.

### Creare un JAR eseguibile

Per il progetto con più file nella stessa cartella:

```text
jar --create --file MioProgramma.jar --main-class MainApp *.class
java -jar MioProgramma.jar
```

La forma breve è equivalente:

```text
jar cfe MioProgramma.jar MainApp *.class
```

| Lettera | Forma lunga | Significato |
|---|---|---|
| `c` | `--create` | crea |
| `f` | `--file` | nome dell'archivio |
| `e` | `--main-class` | classe di avvio (*entry point*) |

Per il progetto con package si prende il **contenuto** di `out`:

```text
jar --create --file calcolo.jar --main-class scuola.app.Main -C out .
java -jar calcolo.jar
```

`-C out .` significa: entra in `out` e includi tutto. In questo modo nel JAR la prima cartella è `scuola` e non `out`.

### Guardare dentro un JAR

```text
jar --list --file calcolo.jar          # forma breve: jar tf calcolo.jar
```

Output simile:

```text
META-INF/
META-INF/MANIFEST.MF
scuola/
scuola/app/
scuola/app/Main.class
scuola/matematica/
scuola/matematica/Operazioni.class
```

Poiché è un archivio ZIP, si può aprire anche con un programma come 7-Zip.

### Il manifest

Nel manifest del JAR eseguibile compare una riga come:

```text
Main-Class: scuola.app.Main
```

È quella che permette a `java -jar` di sapere quale classe avviare. Senza, si ottiene `no main manifest attribute`.

Per estrarre il solo manifest:

```text
jar --extract --file calcolo.jar META-INF/MANIFEST.MF
cat META-INF/MANIFEST.MF
```

### `-jar` e `-cp`

Con `java -jar programma.jar`, l'opzione `-cp` e la variabile `CLASSPATH` sono **ignorate**. Se il programma ha bisogno di altri JAR si può:

- avviarlo senza `-jar`: `java -cp "calcolo.jar:lib/altra.jar" scuola.app.Main`;  
- dichiarare nel manifest l'attributo `Class-Path`;  
- costruire un unico JAR che contiene anche le dipendenze (lezione 015).  

Documentazione: comando `jar`: <https://docs.oracle.com/en/java/javase/21/docs/specs/man/jar.html>.

## 7. Creare e usare una propria libreria

Una **libreria** è codice pensato per essere usato da altri programmi. In Java di solito è un JAR **senza** classe di avvio.

```text
laboratorio/
    libreria/src/it/scuola/testo/Testi.java
    programma/src/it/scuola/demo/Demo.java
    lib/
```

```java
// File: libreria/src/it/scuola/testo/Testi.java
package it.scuola.testo;

/** Funzioni di utilità sui testi. */
public final class Testi {

    private Testi() {
    }

    /** Restituisce il testo con l'iniziale maiuscola. */
    public static String capitalizza(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
}
```

```java
// File: programma/src/it/scuola/demo/Demo.java
package it.scuola.demo;

import it.scuola.testo.Testi;

public class Demo {
    public static void main(String[] args) {
        System.out.println(Testi.capitalizza("aNNA"));
    }
}
```

Dalla cartella `laboratorio`:

```text
# 1. compilare e impacchettare la libreria
javac -d libreria/out libreria/src/it/scuola/testo/Testi.java
jar --create --file lib/testi.jar -C libreria/out .

# 2. compilare il programma, che ha bisogno della libreria
javac -d programma/out -cp lib/testi.jar programma/src/it/scuola/demo/Demo.java

# 3. eseguire: servono sia il programma sia la libreria
java -cp "programma/out:lib/testi.jar" it.scuola.demo.Demo
```

In Windows l'ultimo comando usa `;` e `\`. Il risultato è `Anna`.

La libreria serve **sia in compilazione sia in esecuzione**. Dimenticarla nel secondo caso produce `NoClassDefFoundError`.

### La documentazione con `javadoc`

```text
javadoc -d documentazione libreria/src/it/scuola/testo/Testi.java
```

Si ottengono pagine HTML a partire dai commenti `/** ... */`.

## 8. Le risorse

I file che accompagnano il programma si possono includere nel JAR. Non si leggono con un percorso su disco, perché dentro il JAR non sono file separati: si chiedono al **class loader**, cioè al componente che carica le classi.

```java
// File: LeggiRisorsa.java
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class LeggiRisorsa {
    public static void main(String[] args) throws IOException {
        try (InputStream in = LeggiRisorsa.class.getResourceAsStream("/messaggio.txt")) {
            if (in == null) {
                System.out.println("risorsa non trovata");
                return;
            }
            System.out.println(new String(in.readAllBytes(), StandardCharsets.UTF_8).strip());
        }
    }
}
```

```text
mkdir out
javac -d out LeggiRisorsa.java
echo "Benvenuti" > out/messaggio.txt
java -cp out LeggiRisorsa
jar --create --file risorsa.jar --main-class LeggiRisorsa -C out .
java -jar risorsa.jar
```

Lo `/` iniziale indica la radice del classpath. Le risorse nel JAR sono in sola lettura: per salvare dati si usano file esterni (lezione 013).

## 9. Automatizzare con uno script

Per non riscrivere ogni volta i comandi si può usare uno script. Esempio `build.sh` per Linux e macOS, per il progetto `calcolo`:

```text
#!/bin/sh
set -e                         # si ferma al primo errore
rm -rf out
mkdir -p out dist
find src -name "*.java" > sorgenti.txt
javac --release 21 -Xlint:all -d out @sorgenti.txt
jar --create --file dist/calcolo.jar --main-class scuola.app.Main -C out .
echo "creato dist/calcolo.jar"
```

```text
sh build.sh
java -jar dist/calcolo.jar
```

**Attenzione** ai comandi che cancellano, come `rm -rf`: controllare bene la cartella indicata.

Gli script funzionano, ma crescono in fretta: bisogna scaricare librerie, eseguire test, gestire sistemi diversi. Questi compiti sono svolti dagli **strumenti di build**, argomento della lezione 015.

I file generati (`out/`, `dist/`, `*.class`, `*.jar`) non vanno messi sotto controllo di versione: si possono sempre ricostruire.

## Schema riassuntivo

| Azione | Comando |
|---|---|
| compilare un file | `javac NomeFile.java` |
| compilare in un'altra cartella | `javac -d out file.java ...` |
| eseguire una classe | `java -cp out pacchetto.Classe` |
| creare un JAR eseguibile | `jar --create --file nome.jar --main-class pacchetto.Classe -C out .` |
| creare un JAR libreria | `jar --create --file nome.jar -C out .` |
| eseguire un JAR | `java -jar nome.jar` |
| vedere il contenuto | `jar --list --file nome.jar` |
| usare una libreria | `-cp "out:lib/nome.jar"` (`;` in Windows) |

## Errori frequenti

| Messaggio | Causa probabile | Soluzione |
|---|---|---|
| `Could not find or load main class` | nome non completo, `.class` aggiunto, classpath sbagliato | usare il nome completo e puntare alla radice |
| `cannot find symbol` in compilazione | nome errato, `import` mancante, libreria o sorgente non indicati | controllare nome, `import` e classpath |
| `package ... does not exist` | classpath senza la libreria, oppure sorgente mancante | aggiungere con `-cp` |
| `NoClassDefFoundError` in esecuzione | una classe presente in compilazione manca in esecuzione | completare il classpath |
| `UnsupportedClassVersionError` | JVM più vecchia della versione di compilazione | `--release` oppure JVM aggiornata |
| `no main manifest attribute` | JAR creato senza classe di avvio | usare `--main-class` |
| il JAR non trova le classi | nell'archivio c'è la cartella `out/` | usare `-C out .` |
| `-cp` senza effetto | usato insieme a `-jar` | non usare `-jar`, o usare `Class-Path` |

## Domande di verifica

1. Quali passaggi formano una build?  
2. Perché conviene separare sorgenti e file compilati?  
3. Che cosa fa l'opzione `-d`?  
4. A quale cartella deve puntare il classpath per una classe in un package?  
5. Che cosa succede alla cartella corrente quando si usa `-cp`?  
6. Che cosa contiene un JAR?  
7. A che cosa serve l'attributo `Main-Class`?  
8. Perché `java -cp lib/x.jar -jar app.jar` non fa quello che sembra?  
9. Qual è la differenza tra un JAR eseguibile e una libreria?  
10. Come si legge un file incluso in un JAR?  

## Esercizi

Le soluzioni sono in `014_build_livello1_compilazione_multifile_jar_soluzioni.md`.

### Base

- **E014.1** Compilare ed eseguire `MainApp` con `Calcolatrice`, poi creare un JAR eseguibile e ispezionarlo.  
- **E014.2** Ricreare il progetto `calcolo` con `src` e `out`, eseguirlo e produrre il JAR.  
- **E014.3** Per ciascun comando della sezione "Esperimenti da fare" spiegare il risultato.  

### Intermedio

- **E014.4** Aggiungere alla libreria `Testi` il metodo `ripeti(String s, int volte)`, ricostruire il JAR e usarlo dal programma.  
- **E014.5** Scrivere `build.sh` (o `build.bat`) che costruisce libreria e programma.  
- **E014.6** Provocare di proposito `cannot find symbol`, `NoClassDefFoundError` e `no main manifest attribute`; annotare comando, messaggio e correzione.  

### Avanzato

- **E014.7** Aggiungere al manifest del programma l'attributo `Class-Path` e avviare con `java -jar` il programma che usa `testi.jar`.  
- **E014.8** Eseguire `jdeps` sul JAR del programma e interpretare il risultato.  
