# 014 - Strumenti di build, livello 1: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

I comandi sono per Linux e macOS. In Windows il separatore del classpath è `;`.

## Risposte alle domande di verifica

1. Di norma compilazione, test, impacchettamento e distribuzione.  
2. I compilati si possono cancellare e ricostruire senza rischiare i sorgenti, e non finiscono nel controllo di versione.  
3. Indica dove scrivere i `.class`, creando le cartelle dei package.  
4. Alla radice della gerarchia dei package.  
5. Non è più inclusa, a meno di indicarla.  
6. Classi, manifest ed eventuali risorse, in formato ZIP.  
7. A indicare la classe da avviare con `java -jar`.  
8. Con `-jar` il classpath indicato con `-cp` è ignorato.  
9. La libreria non ha bisogno di una classe di avvio ed è usata da altri programmi.  
10. Con `getResourceAsStream`.  

## E014.1

```text
javac Calcolatrice.java MainApp.java
java MainApp
jar --create --file app.jar --main-class MainApp Calcolatrice.class MainApp.class
java -jar app.jar
jar --list --file app.jar
```

## E014.2

```text
javac -d out src/scuola/matematica/Operazioni.java src/scuola/app/Main.java
java -cp out scuola.app.Main
jar --create --file calcolo.jar --main-class scuola.app.Main -C out .
java -jar calcolo.jar
```

## E014.3

| Comando | Spiegazione |
|---|---|
| `java -cp out scuola.app.Main` | funziona: `out` è la radice dei package |
| `java scuola.app.Main` | il classpath è la cartella corrente, dove non c'è `scuola/app/Main.class` |
| `java -cp out/scuola/app Main` | il file viene trovato, ma dichiara di chiamarsi `scuola.app.Main`: errore |
| `cd out && java scuola.app.Main` | la cartella corrente è la radice dei package |

## E014.4

Metodo da aggiungere alla classe `Testi`:

```text
public static String ripeti(String s, int volte) {
    if (volte < 0) {
        throw new IllegalArgumentException("volte negativo");
    }
    return s.repeat(volte);
}
```

`String.repeat` è nella libreria standard. Dopo la modifica si ripetono i comandi della sezione 7 della lezione: se si ricompila il programma senza ricostruire `testi.jar`, il nuovo metodo non viene trovato.

## E014.5

```text
#!/bin/sh
set -e
rm -rf libreria/out programma/out
mkdir -p lib libreria/out programma/out
javac --release 21 -d libreria/out libreria/src/it/scuola/testo/Testi.java
jar --create --file lib/testi.jar -C libreria/out .
javac --release 21 -d programma/out -cp lib/testi.jar programma/src/it/scuola/demo/Demo.java
java -cp "programma/out:lib/testi.jar" it.scuola.demo.Demo
```

## E014.6

| Messaggio | Come provocarlo | Correzione |
|---|---|---|
| `cannot find symbol` | scrivere `Testi.capitalizzaa("x")` | correggere il nome |
| `NoClassDefFoundError` | `java -cp programma/out it.scuola.demo.Demo` | aggiungere `lib/testi.jar` |
| `no main manifest attribute` | `java -jar lib/testi.jar` | creare un JAR con `--main-class`, per un programma |

Se si compila senza `-cp lib/testi.jar` compare invece `package it.scuola.testo does not exist`.

## E014.7

Creare nella cartella `laboratorio` il file `manifest.txt` con questa riga, terminata da un a capo:

```text
Class-Path: lib/testi.jar
```

Poi:

```text
jar --create --file demo.jar --main-class it.scuola.demo.Demo --manifest manifest.txt -C programma/out .
java -jar demo.jar
```

Il percorso in `Class-Path` è relativo alla posizione del JAR: spostando `demo.jar` bisogna spostare anche `lib/`.

## E014.8

```text
jdeps -cp lib/testi.jar demo.jar
```

L'output elenca le dipendenze: il package del programma usa `it.scuola.testo`, che si trova in `testi.jar`, e i package della libreria standard (`java.lang`, `java.io`), che fanno parte del modulo `java.base`. La forma precisa dell'output dipende dalla versione del JDK.
