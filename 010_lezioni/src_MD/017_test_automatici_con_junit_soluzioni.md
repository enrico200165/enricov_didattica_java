# 017 - Test automatici con JUnit: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Una funzione che smette di funzionare dopo una modifica.  
2. No: è verificato solo nei casi provati, e anche i test possono contenere errori.  
3. In `src/test/java`.  
4. Preparazione, esecuzione e verifica.  
5. Il messaggio di errore li presenta come valore atteso e ottenuto.  
6. Prima di ogni test.  
7. Per avere risultati ripetibili ed eseguibili in qualsiasi ordine o singolarmente.  
8. *Failure*: un'asserzione non soddisfatta; *error*: un'eccezione inattesa.  
9. I valori ai confini degli intervalli ammessi e subito fuori.  
10. Eseguire una riga non significa controllarne il risultato, né provarla con tutti i dati.  

## E017.1 e E017.2

Metodo da aggiungere:

```text
public int sottrai(int a, int b) {
    return Math.subtractExact(a, b);
}
```

Test:

```text
@Test
void sottraeIlSecondoDalPrimo() {
    assertEquals(-1, calcolatrice.sottrai(2, 3));
}

@Test
void sottrazioneSegnalaOverflow() {
    assertThrows(ArithmeticException.class,
            () -> calcolatrice.sottrai(Integer.MIN_VALUE, 1));
}
```

Il primo caso scelto (2 - 3) rivela un eventuale scambio degli operandi. Per E017.2, se `somma` restituisse `a - b`, fallirebbero i test della somma con il valore atteso e quello ottenuto.

## E017.3, E017.4, E017.5 e E017.7

La soluzione è un unico progetto Maven. Le classi da provare sono in `src/main/java`.

```text
esercizi-test/
    pom.xml
    src/main/java/es/Utilita.java
    src/main/java/es/Serbatoio.java
    src/main/java/es/Notificatore.java
    src/main/java/es/Registro.java
    src/test/java/es/UtilitaTest.java
    src/test/java/es/SerbatoioTest.java
    src/test/java/es/RegistroTest.java
```

```xml
<!-- File: pom.xml -->
<project xmlns="http://maven.apache.org/POM/4.0.0">
    <modelVersion>4.0.0</modelVersion>
    <groupId>it.scuola</groupId>
    <artifactId>esercizi-test</artifactId>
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
// File: src/main/java/es/Utilita.java
package es;

public final class Utilita {

    private Utilita() {
    }

    public static boolean isBisestile(int anno) {
        return (anno % 4 == 0 && anno % 100 != 0) || anno % 400 == 0;
    }

    /** Ignora maiuscole e caratteri non alfanumerici. La stringa vuota è palindroma. */
    public static boolean isPalindroma(String testo) {
        if (testo == null) {
            throw new IllegalArgumentException("testo mancante");
        }
        StringBuilder pulito = new StringBuilder();
        for (char c : testo.toCharArray()) {
            if (Character.isLetterOrDigit(c)) {
                pulito.append(Character.toLowerCase(c));
            }
        }
        String diritto = pulito.toString();
        return diritto.equals(pulito.reverse().toString());
    }
}
```

```java
// File: src/main/java/es/Serbatoio.java
package es;

public class Serbatoio {
    private final int capacita;
    private int livello;

    public Serbatoio(int capacita) {
        if (capacita <= 0) {
            throw new IllegalArgumentException("capacità non positiva");
        }
        this.capacita = capacita;
    }

    public int livello() {
        return livello;
    }

    public boolean riempi(int litri) {
        controlla(litri);
        if (litri > capacita - livello) {
            return false;
        }
        livello += litri;
        return true;
    }

    public boolean consuma(int litri) {
        controlla(litri);
        if (litri > livello) {
            return false;
        }
        livello -= litri;
        return true;
    }

    private static void controlla(int litri) {
        if (litri <= 0) {
            throw new IllegalArgumentException("quantità non positiva");
        }
    }
}
```

```java
// File: src/main/java/es/Notificatore.java
package es;

public interface Notificatore {
    void invia(String messaggio);
}
```

```java
// File: src/main/java/es/Registro.java
package es;

public class Registro {
    private final Notificatore notificatore;

    public Registro(Notificatore notificatore) {
        this.notificatore = notificatore;
    }

    public void inserisci(String alunno, int voto) {
        if (voto < 6) {
            notificatore.invia(alunno + ": insufficienza (" + voto + ")");
        }
    }
}
```

```java
// File: src/test/java/es/UtilitaTest.java
package es;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class UtilitaTest {

    @ParameterizedTest
    @CsvSource({"2024, true", "2023, false", "1900, false", "2000, true"})
    void riconosceGliAnniBisestili(int anno, boolean atteso) {
        assertEquals(atteso, Utilita.isBisestile(anno));
    }

    @ParameterizedTest
    @CsvSource(value = {
        "I topi non avevano nipoti | true",
        "anna | true",
        "Java | false",
        "a | true",
        "ab | false"
    }, delimiter = '|')
    void riconosceLePalindrome(String testo, boolean atteso) {
        assertEquals(atteso, Utilita.isPalindroma(testo));
    }

    @Test
    void laStringaVuotaEPalindroma() {
        assertTrue(Utilita.isPalindroma(""));
    }

    @Test
    void nullRifiutato() {
        assertThrows(IllegalArgumentException.class, () -> Utilita.isPalindroma(null));
    }
}
```

```java
// File: src/test/java/es/SerbatoioTest.java
package es;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SerbatoioTest {

    private Serbatoio serbatoio;

    @BeforeEach
    void prepara() {
        serbatoio = new Serbatoio(50);
        serbatoio.riempi(20);
    }

    @Test
    void siPuoRiempireFinoAlLimite() {
        assertTrue(serbatoio.riempi(30));
        assertEquals(50, serbatoio.livello());
    }

    @Test
    void oltreLaCapacitaNonCambiaNiente() {
        assertFalse(serbatoio.riempi(31));
        assertEquals(20, serbatoio.livello());
    }

    @Test
    void siPuoSvuotareDelTutto() {
        assertTrue(serbatoio.consuma(20));
        assertEquals(0, serbatoio.livello());
    }

    @Test
    void consumoEccessivoNonCambiaNiente() {
        assertFalse(serbatoio.consuma(21));
        assertEquals(20, serbatoio.livello());
    }

    @Test
    void quantitaNonPositivaRifiutata() {
        assertThrows(IllegalArgumentException.class, () -> serbatoio.riempi(0));
        assertThrows(IllegalArgumentException.class, () -> serbatoio.consuma(-1));
        assertEquals(20, serbatoio.livello());
    }
}
```

```java
// File: src/test/java/es/RegistroTest.java
package es;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RegistroTest {

    private final List<String> inviati = new ArrayList<>();

    // Notificatore è un'interfaccia funzionale: basta una lambda che memorizza i messaggi
    private final Registro registro = new Registro(inviati::add);

    @Test
    void conSeiNonNotifica() {
        registro.inserisci("Anna", 6);
        assertEquals(List.of(), inviati);
    }

    @Test
    void conCinqueNotificaUnaVolta() {
        registro.inserisci("Luca", 5);
        assertEquals(List.of("Luca: insufficienza (5)"), inviati);
    }
}
```

`inviati::add` è un riferimento a metodo (lezione 018). In alternativa si può scrivere una classe `NotificatoreFinto`, come nella lezione.

## E017.6

Un possibile ordine dei cicli:

| Ciclo | Test aggiunto |
|---|---|
| 1 | il carrello vuoto ha totale 0 |
| 2 | aggiungendo un articolo il totale è il suo prezzo |
| 3 | con più articoli il totale è la somma |
| 4 | rimuovendo un articolo presente il totale diminuisce |
| 5 | rimuovere un articolo assente restituisce `false` e non cambia il totale |
| 6 | con totale esattamente 100 euro non c'è sconto |
| 7 | con 100 euro e un centesimo si applica lo sconto |
| 8 | prezzi negativi rifiutati |

Conviene rappresentare gli importi in centesimi interi. Prima dei cicli 6 e 7 va chiarito il requisito "sopra i 100 euro" e stabilito come arrotondare lo sconto.
