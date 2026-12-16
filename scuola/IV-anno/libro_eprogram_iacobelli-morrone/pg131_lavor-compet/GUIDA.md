# Guida al progetto Maven "Punteggio delle partite"

## Che cos'è Maven

Maven è uno strumento che compila, esegue e impacchetta un progetto Java.
Legge le istruzioni da un file, `pom.xml`, e si usa nello stesso modo da terminale, da IntelliJ e da NetBeans.

## Cosa serve

- **JDK 21 o successivo** (il kit per compilare Java)
- **Maven**, per usare il terminale (IntelliJ e NetBeans ne includono già uno)

Per controllare che siano installati:

```
java -version
mvn -version
```

## Com'è fatto il progetto

```
Java_U2_p131_PunteggioDellePartite/
├── pom.xml              istruzioni per Maven
├── .gitignore           file che Git deve ignorare
├── GUIDA.md             questa guida
├── src/main/java/       qui stanno i sorgenti
│   └── calcio/          package "calcio"
│       ├── Calcio.java      contiene il main
│       ├── Calciatore.java
│       ├── Giocatore.java
│       ├── Goal.java
│       └── Partita.java
└── target/              creata da Maven con i file compilati
```

Due regole:

- Maven cerca i sorgenti in `src/main/java`. È una convenzione: rispettandola non serve scriverlo nel `pom.xml`.
- Le cartelle devono corrispondere al package: una classe con `package calcio;` sta nella cartella `calcio`.

La cartella `target/` si può cancellare in qualsiasi momento: Maven la ricrea.

## Il file pom.xml

POM significa *Project Object Model*, cioè la descrizione del progetto.

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
    <modelVersion>4.0.0</modelVersion>

    <groupId>scuola.eprogram</groupId>
    <artifactId>punteggio-partite</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
        <exec.mainClass>calcio.Calcio</exec.mainClass>
    </properties>
</project>
```

| Elemento | A cosa serve |
|---|---|
| `<?xml ...?>` | dice che il file è in formato XML |
| `<project ...>` | contiene tutto il resto; i tre attributi `xmlns` e `xsi` sono sempre uguali e permettono all'editor di controllare il file |
| `modelVersion` | versione del formato del POM: si scrive `4.0.0` |
| `groupId` | chi produce il progetto, scritto come un nome di package |
| `artifactId` | nome del progetto |
| `version` | versione del progetto; `SNAPSHOT` significa "ancora in sviluppo" |
| `maven.compiler.release` | versione di Java per cui compilare |
| `project.build.sourceEncoding` | codifica dei sorgenti, così le lettere accentate sono lette correttamente |
| `exec.mainClass` | classe con il `main`, da avviare (nome del package + nome della classe) |

## Uso da terminale

Apri il terminale **nella cartella che contiene `pom.xml`**.
La prima volta serve la connessione a Internet, perché Maven scarica i componenti che gli servono.

| Cosa vuoi fare | Comando |
|---|---|
| Compilare | `mvn compile` |
| Compilare ed eseguire | `mvn compile exec:java` |
| Creare il file `.jar` | `mvn package` |
| Cancellare i file compilati | `mvn clean` |
| Ricostruire tutto da zero | `mvn clean package` |

Dopo `mvn package` il programma si può avviare anche senza Maven:

```
java -cp target/punteggio-partite-1.0-SNAPSHOT.jar calcio.Calcio
```

Se tutto è andato bene, Maven scrive `BUILD SUCCESS`. L'output del programma è:

```
Juve-Toro: 2-1 (arbitro: Rizzoli)
 Chiesa 20' Chiesa 40' Zapata 64'
Juve
______________________________________________________
Toro-Juve: 0-0 (arbitro: Valeri)

pari
```

## Uso da IntelliJ IDEA

1. **File → Open** e scegli la cartella del progetto (quella con `pom.xml`).
2. Attendi che IntelliJ finisca di caricare il progetto Maven.
3. Apri `Calcio.java` e premi il triangolo verde accanto a `main`.

## Uso da NetBeans

1. **File → Open Project** e scegli la cartella del progetto.
2. Premi **Run Project** (F6).

## Problemi comuni

| Messaggio | Causa | Soluzione |
|---|---|---|
| `there is no POM in this directory` | sei nella cartella sbagliata | spostati dove c'è `pom.xml` |
| `release version 21 not supported` | il JDK usato è più vecchio di 21 | installa un JDK più recente, oppure abbassa il numero nel `pom.xml` |
| `mvn` non è riconosciuto | Maven non è installato o non è nel `PATH` | installalo, oppure usa l'IDE |
