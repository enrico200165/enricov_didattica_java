# 015 - Strumenti di build, livello 2: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Compilazione, gestione delle librerie, test, impacchettamento e ripetibilità della build.  
2. `groupId`, `artifactId` e `version`.  
3. Perché usa una struttura di cartelle convenzionale.  
4. Vengono eseguite in ordine le fasi fino a `package`, test compresi.  
5. La fase è un passo del ciclo di vita; il plugin è il componente che svolge il lavoro; il goal è una sua azione.  
6. Stabiliscono quando la dipendenza è disponibile. JUnit serve solo per i test.  
7. Una dipendenza richiesta da una dipendenza.  
8. Nel repository locale, di norma in `.m2/repository` nella cartella dell'utente.  
9. Non contiene le classi di Gson.  
10. Una versione di sviluppo, che può cambiare.  

## E015.1 e E015.2

```text
mvn compile
java -cp target/classes org.example.Main
mvn package
```

Per il JAR eseguibile aggiungere al `pom.xml`, dopo `properties`:

```text
<build>
    <plugins>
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
    </plugins>
</build>
```

Poi `mvn clean package` e `java -jar target/hello-maven-1.0.jar`.

## E015.3

Nel modo più semplice si mettono le tre classi in un file `Main.java`, con una sola classe `public`, `Main`, e si esegue `java Main.java`. Con una classe per file e i package si arriva al progetto della sezione 12 della lezione.

## E015.4

Classe da aggiungere al progetto, da eseguire con `mvn compile exec:java -Dexec.mainClass=it.scuola.rubrica.Salvataggio`. Il valore da riga di comando ha effetto solo se nel POM `mainClass` non è fissata: in questo progetto conviene quindi cambiare temporaneamente la `mainClass` configurata nel plugin.

```text
package it.scuola.rubrica;

import com.google.gson.Gson;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Salvataggio {
    public static void main(String[] args) throws IOException {
        Gson gson = new Gson();
        Path file = Path.of("contatti.json");

        Contatto[] contatti = {new Contatto("Anna", "333-111"), new Contatto("Luca", "333-222")};
        Files.writeString(file, gson.toJson(contatti));

        Contatto[] letti = gson.fromJson(Files.readString(file), Contatto[].class);
        System.out.println(Arrays.toString(letti));
    }
}
```

Si usa un array perché il suo tipo si può indicare con `Contatto[].class`. Per una `List<Contatto>` serve indicare il tipo generico con il meccanismo `TypeToken` di Gson, a causa della cancellazione dei tipi vista nella lezione 011.

## E015.5

L'albero ha come radice il progetto e mostra ogni dipendenza con coordinate e scope. L'indentazione indica quali sono dirette e quali transitive. L'elenco preciso dipende dalle versioni.

## E015.6

```text
jar --list --file target/rubrica-json-1.0-SNAPSHOT.jar
```

Con lo shade plugin compaiono anche le classi in `com/google/gson/`. Il plugin conserva il JAR originale in `target/` con il nome che inizia con `original-`.

## E015.7

Nel progetto libreria eseguire `mvn install`. Nel programma dichiarare le coordinate della libreria:

```text
<dependency>
    <groupId>it.scuola</groupId>
    <artifactId>testi</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

Funziona solo sul computer in cui la libreria è stata installata, perché si trova nel repository locale. Dopo ogni modifica occorre ripetere `mvn install`. I progetti composti da più moduli sono accennati nella lezione 016.

## E015.8

Il risultato dipende dalla versione dell'archetype. Controllare: versione di Java (`maven.compiler.release` impostata a 21), codifica, versioni di JUnit e dei plugin, classe di avvio.
