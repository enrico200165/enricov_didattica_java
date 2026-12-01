# 016 - Strumenti di build, livello 3: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Livelli, informazioni di contesto, destinazione e formato configurabili senza modificare il codice.  
2. SLF4J è l'interfaccia usata dal codice; Logback è l'implementazione.  
3. Il codice compila usando solo le classi di SLF4J.  
4. `WARN` ed `ERROR`.  
5. Il messaggio è composto solo se serve, e il codice è più leggibile.  
6. Passando l'eccezione come ultimo argomento.  
7. Password, chiavi, token e dati personali non necessari.  
8. A stabilire in un punto le versioni delle dipendenze.  
9. A usare la stessa versione di Maven su tutti i computer.  
10. `target/`, i log, i file compilati e i file con segreti.  

## E016.1

Si modifica in `logback.xml` l'elemento `<logger name="it.scuola.log" level="INFO"/>`. Con `INFO` spariscono i `DEBUG`; con `WARN` restano `WARN` ed `ERROR`. La riga `Voti registrati` resta sempre, perché è scritta con `System.out`.

## E016.2

La soluzione dipende dal programma. Criterio: ciò che l'utente ha chiesto va su `System.out`; ciò che serve a capire il funzionamento va nel log, con il livello adatto.

## E016.3

Si usa un **filtro** sull'appender della console. Il livello dei logger resta `DEBUG`.

```xml
<configuration>
    <appender name="CONSOLE" class="ch.qos.logback.core.ConsoleAppender">
        <filter class="ch.qos.logback.classic.filter.ThresholdFilter">
            <level>WARN</level>
        </filter>
        <encoder>
            <pattern>%-5level - %msg%n</pattern>
        </encoder>
    </appender>

    <appender name="FILE" class="ch.qos.logback.core.FileAppender">
        <file>logs/dettagli.log</file>
        <encoder>
            <charset>UTF-8</charset>
            <pattern>%d %-5level %logger - %msg%n</pattern>
        </encoder>
    </appender>

    <logger name="it.scuola.log" level="DEBUG"/>

    <root level="INFO">
        <appender-ref ref="CONSOLE"/>
        <appender-ref ref="FILE"/>
    </root>
</configuration>
```

## E016.4

```text
mvn wrapper:wrapper -Dmaven=3.10.2
```

Si trovano `mvnw`, `mvnw.cmd` e `.mvn/wrapper/maven-wrapper.properties`; l'elenco può variare secondo il tipo di wrapper e la versione del plugin.

## E016.5

Aggiungere nel `pom.xml` lo shade plugin della lezione 015, con `it.scuola.log.App` come classe di avvio. Per evitare problemi nell'unione dei file con cui le librerie registrano i propri servizi, aggiungere anche il trasformatore:

```text
<transformer implementation="org.apache.maven.plugins.shade.resource.ServicesResourceTransformer"/>
```

SLF4J trova l'implementazione proprio tramite uno di questi file (`META-INF/services`). Poi: `mvn clean package` e `java -jar target/registro-log-1.0-SNAPSHOT.jar`.

## E016.6

Si aggiunge il profilo della sezione 9 e si configura il compilatore per mostrare gli avvisi, per esempio con l'argomento `-Xlint:all`:

```text
<maven.compiler.showWarnings>true</maven.compiler.showWarnings>
<maven.compiler.failOnWarning>true</maven.compiler.failOnWarning>
```

Un modo semplice per ottenere un avviso è usare un metodo annotato `@Deprecated(forRemoval = true)` dichiarato in un'altra classe. Con `mvn -P controlli clean compile` la build fallisce; senza profilo riesce. È importante `clean`, altrimenti Maven può non ricompilare le classi già aggiornate.
