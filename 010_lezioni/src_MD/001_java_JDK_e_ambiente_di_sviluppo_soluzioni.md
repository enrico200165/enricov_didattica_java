# 001 - Java, JDK e ambiente di sviluppo: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Il sorgente è il testo scritto dal programmatore (`.java`). Il bytecode è la traduzione prodotta da `javac` (`.class`), destinata alla JVM.  
2. Il bytecode è destinato alla JVM e non a un sistema operativo. Ogni sistema ha la propria JVM.  
3. Per esempio `javac`, `jar` e `jshell`.  
4. `javac` lavora su file sorgenti. `java` riceve il nome di una classe e cerca da sé il file `.class` corrispondente.  
5. Un errore logico.  
6. Contiene le cartelle in cui il sistema cerca i comandi scritti nel terminale.  
7. Quando la JVM è più vecchia della versione per cui è stato prodotto il bytecode.  

## E001.1

```text
java -version
javac -version
```

Il risultato dipende dal computer.

## E001.2

```java
// File: DueRighe.java
public class DueRighe {
    public static void main(String[] args) {
        System.out.println("Prima riga");
        System.out.println("Seconda riga");
    }
}
```

## E001.3

```java
// File: Istruzioni.java
public class Istruzioni {
    public static void main(String[] args) {
        System.out.println("1. Accendere il dispositivo");
        System.out.println("2. Attendere il caricamento");
        System.out.println("3. Selezionare una funzione");
    }
}
```

## E001.4

```java
// File: Sigle.java
public class Sigle {
    public static void main(String[] args) {
        System.out.println("JVM: esegue il bytecode");
        System.out.println("JRE: ambiente per eseguire programmi Java");
        System.out.println("JDK: strumenti di sviluppo, compilatore compreso");
    }
}
```

## E001.5

```text
javac -d bin DueRighe.java
java -cp bin DueRighe
```

`-d bin` indica dove scrivere i file `.class`; la cartella viene creata se non esiste. `-cp bin` indica alla JVM dove cercare le classi.

## E001.6

| Modifica | Messaggio atteso |
|---|---|
| punto e virgola mancante | `';' expected` |
| `system` al posto di `System` | `package system does not exist` |
| ultima graffa mancante | `reached end of file while parsing` |

Il numero di riga dipende da dove è stata fatta la modifica.

## E001.7

Con `java NomeClasse` si vede ancora il vecchio testo, perché viene eseguito il file `.class` creato dall'ultima compilazione. Con `java NomeFile.java` si vede il testo nuovo, perché il sorgente viene compilato in memoria a ogni esecuzione.
