# 005 - Incapsulamento, static, enum e package: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Una condizione che deve essere sempre vera per ogni oggetto, per esempio: il livello di un serbatoio è compreso tra zero e la capacità.  
2. Si esporrebbe lo stato interno e si permetterebbero modifiche che aggirano le regole.  
3. Quando è un riferimento a un oggetto modificabile e il riferimento esce dalla classe, oppure è stato ricevuto dall'esterno senza copiare l'oggetto.  
4. Impedisce di assegnare un altro riferimento; non impedisce di modificare l'oggetto.  
5. Una in entrambi i casi (a classe caricata).  
6. Perché non è chiamato su un oggetto, quindi non esiste un oggetto corrente.  
7. A usare il nome breve di una classe di un altro package.  
8. È accessibile solo dal codice dello stesso package.  
9. Il compilatore accetta solo le costanti del tipo; con gli `int` si può passare qualsiasi numero.  
10. Per ogni costante esiste un solo oggetto.  
11. Una volta per ciascuna costante, quando l'enum viene caricato.  

## E005.9

```java
// File: EsercizioStagioni.java
public class EsercizioStagioni {
    enum Stagione { PRIMAVERA, ESTATE, AUTUNNO, INVERNO }

    static String mesi(Stagione s) {
        return switch (s) {
            case PRIMAVERA -> "marzo, aprile, maggio";
            case ESTATE -> "giugno, luglio, agosto";
            case AUTUNNO -> "settembre, ottobre, novembre";
            case INVERNO -> "dicembre, gennaio, febbraio";
        };
    }

    public static void main(String[] args) {
        for (Stagione s : Stagione.values()) {
            System.out.println(s + ": " + mesi(s));
        }
    }
}
```

La suddivisione è quella per mesi interi, usata in meteorologia; le stagioni astronomiche iniziano in giorni diversi.

## E005.10

```java
// File: EsercizioPianeti.java
public class EsercizioPianeti {
    enum Pianeta {
        MARTE(6_779), TERRA(12_742), GIOVE(139_820);

        private final int diametroKm;

        Pianeta(int diametroKm) {
            this.diametroKm = diametroKm;
        }
    }

    public static void main(String[] args) {
        Pianeta massimo = Pianeta.values()[0];
        for (Pianeta p : Pianeta.values()) {
            if (p.diametroKm > massimo.diametroKm) {
                massimo = p;
            }
        }
        System.out.println(massimo);   // GIOVE
    }
}
```

## E005.11

```java
// File: EsercizioConversione.java
public class EsercizioConversione {
    enum Colore { ROSSO, GIALLO, VERDE }

    static Colore daTesto(String testo) {
        if (testo == null) {
            return null;
        }
        String pulito = testo.strip();
        for (Colore c : Colore.values()) {
            if (c.name().equalsIgnoreCase(pulito)) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        System.out.println(daTesto("  verde "));   // VERDE
        System.out.println(daTesto("blu"));        // null
    }
}
```

## E005.12

```java
// File: EsercizioOrdine.java
public class EsercizioOrdine {
    enum StatoOrdine {
        NUOVO, PAGATO, SPEDITO, ANNULLATO;

        boolean puoPassareA(StatoOrdine nuovo) {
            return switch (this) {
                case NUOVO -> nuovo == PAGATO || nuovo == ANNULLATO;
                case PAGATO -> nuovo == SPEDITO || nuovo == ANNULLATO;
                case SPEDITO, ANNULLATO -> false;
            };
        }
    }

    static class Ordine {
        private StatoOrdine stato = StatoOrdine.NUOVO;

        boolean cambia(StatoOrdine nuovo) {
            if (!stato.puoPassareA(nuovo)) {
                return false;
            }
            stato = nuovo;
            return true;
        }
    }

    public static void main(String[] args) {
        Ordine o = new Ordine();
        System.out.println(o.cambia(StatoOrdine.SPEDITO));   // false
        System.out.println(o.cambia(StatoOrdine.PAGATO));    // true
        System.out.println(o.cambia(StatoOrdine.SPEDITO));   // true
        System.out.println(o.stato);                         // SPEDITO
    }
}
```

Le regole sulle transizioni sono scelte per l'esercizio.

## E005.1

```java
// File: Rettangolo.java
public class Rettangolo {
    private double base;
    private double altezza;

    public Rettangolo(double base, double altezza) {
        ridimensiona(base, altezza);
    }

    public final void ridimensiona(double base, double altezza) {
        if (base <= 0 || altezza <= 0) {
            throw new IllegalArgumentException("misure non positive");
        }
        this.base = base;
        this.altezza = altezza;
    }

    public double getBase() {
        return base;
    }

    public double getAltezza() {
        return altezza;
    }

    public double area() {
        return base * altezza;
    }

    public static void main(String[] args) {
        Rettangolo r = new Rettangolo(3, 4);
        r.ridimensiona(5, 2);
        System.out.println(r.area());   // 10.0
    }
}
```

I controlli precedono le assegnazioni: se un valore non è valido l'oggetto resta com'era.

## E005.2

```java
// File: Conversioni.java
public class Conversioni {

    private Conversioni() {
    }

    public static double inFahrenheit(double celsius) {
        return celsius * 9 / 5 + 32;
    }

    public static double inCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static void main(String[] args) {
        System.out.println(inFahrenheit(100));   // 212.0
        System.out.println(inCelsius(32));       // 0.0
    }
}
```

## E005.3

```java
// File: Biglietto.java
public class Biglietto {
    private static int ultimoNumero;

    private final int numero;

    public Biglietto() {
        ultimoNumero++;
        numero = ultimoNumero;
    }

    public int getNumero() {
        return numero;
    }

    public static void main(String[] args) {
        System.out.println(new Biglietto().getNumero());   // 1
        System.out.println(new Biglietto().getNumero());   // 2
    }
}
```

La numerazione riparte da 1 a ogni esecuzione del programma.

## E005.4

```java
// File: Serbatoio.java
public class Serbatoio {
    private final double capacita;
    private double livello;       // invariante: 0 <= livello <= capacita

    public Serbatoio(double capacita) {
        if (capacita <= 0) {
            throw new IllegalArgumentException("capacità non positiva");
        }
        this.capacita = capacita;
    }

    public double getCapacita() {
        return capacita;
    }

    public double getLivello() {
        return livello;
    }

    /** Se i litri non ci stanno, non aggiunge niente e restituisce false. */
    public boolean riempi(double litri) {
        controlla(litri);
        if (litri > capacita - livello) {
            return false;
        }
        livello += litri;
        return true;
    }

    /** Se i litri non bastano, non toglie niente e restituisce false. */
    public boolean consuma(double litri) {
        controlla(litri);
        if (litri > livello) {
            return false;
        }
        livello -= litri;
        return true;
    }

    private static void controlla(double litri) {
        if (litri <= 0) {
            throw new IllegalArgumentException("quantità non positiva");
        }
    }

    public static void main(String[] args) {
        Serbatoio s = new Serbatoio(50);
        System.out.println(s.riempi(40));    // true
        System.out.println(s.riempi(20));    // false
        System.out.println(s.consuma(15));   // true
        System.out.println(s.getLivello());  // 25.0
    }
}
```

È una scelta possibile anche riempire fino al massimo e restituire la quantità effettivamente aggiunta: l'importante è documentare il comportamento.

## E005.5

```java
// File: Squadra.java
import java.util.Arrays;

public class Squadra {
    private static final int MASSIMO = 11;

    private final String[] giocatori = new String[MASSIMO];
    private int quanti;

    public boolean aggiungi(String nome) {
        if (nome == null || nome.isBlank() || quanti == MASSIMO || contiene(nome)) {
            return false;
        }
        giocatori[quanti++] = nome;
        return true;
    }

    public boolean contiene(String nome) {
        for (int i = 0; i < quanti; i++) {
            if (giocatori[i].equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }

    public String[] getGiocatori() {
        return Arrays.copyOf(giocatori, quanti);
    }

    public static void main(String[] args) {
        Squadra s = new Squadra();
        System.out.println(s.aggiungi("Anna"));   // true
        System.out.println(s.aggiungi("anna"));   // false
        s.getGiocatori()[0] = "Altro";
        System.out.println(Arrays.toString(s.getGiocatori()));   // [Anna]
    }
}
```

`Arrays.copyOf(giocatori, quanti)` restituisce una copia della sola parte occupata.

## E005.6

Struttura:

```text
progetto/
    src/banca/modello/ContoCorrente.java
    src/banca/app/Main.java
```

```java
// File: src/banca/modello/ContoCorrente.java
package banca.modello;

public class ContoCorrente {
    private long saldoCentesimi;

    public long getSaldoCentesimi() {
        return saldoCentesimi;
    }

    public void versa(long centesimi) {
        if (centesimi <= 0) {
            throw new IllegalArgumentException("importo non positivo");
        }
        saldoCentesimi += centesimi;
    }
}
```

```java
// File: src/banca/app/Main.java
package banca.app;

import banca.modello.ContoCorrente;

public class Main {
    public static void main(String[] args) {
        ContoCorrente conto = new ContoCorrente();
        conto.versa(2_500);
        System.out.println(conto.getSaldoCentesimi());
    }
}
```

```text
javac -d bin src/banca/modello/ContoCorrente.java src/banca/app/Main.java
java -cp bin banca.app.Main
```

## E005.7

```java
// File: ContoTrasferibile.java
public class ContoTrasferibile {
    private long saldoCentesimi;

    public ContoTrasferibile(long saldoIniziale) {
        if (saldoIniziale < 0) {
            throw new IllegalArgumentException("saldo negativo");
        }
        saldoCentesimi = saldoIniziale;
    }

    public long getSaldoCentesimi() {
        return saldoCentesimi;
    }

    public boolean trasferisci(ContoTrasferibile destinazione, long centesimi) {
        if (destinazione == null || destinazione == this) {
            throw new IllegalArgumentException("destinazione non valida");
        }
        if (centesimi <= 0) {
            throw new IllegalArgumentException("importo non positivo");
        }
        if (centesimi > saldoCentesimi) {
            return false;
        }
        saldoCentesimi -= centesimi;
        destinazione.saldoCentesimi += centesimi;
        return true;
    }

    public static void main(String[] args) {
        ContoTrasferibile a = new ContoTrasferibile(10_000);
        ContoTrasferibile b = new ContoTrasferibile(0);
        System.out.println(a.trasferisci(b, 4_000));    // true
        System.out.println(a.trasferisci(b, 90_000));   // false
        System.out.println(a.getSaldoCentesimi() + " " + b.getSaldoCentesimi());   // 6000 4000
    }
}
```

Tutti i controlli sono fatti prima di modificare i saldi. Il metodo accede a `destinazione.saldoCentesimi` perché `private` vale a livello di classe. Questa soluzione vale per un programma con un solo flusso di esecuzione.

## E005.8

```java
// File: Orario.java
public class Orario {
    private final int minutiDaMezzanotte;

    public Orario(int ore, int minuti) {
        if (ore < 0 || ore > 23 || minuti < 0 || minuti > 59) {
            throw new IllegalArgumentException("orario non valido");
        }
        minutiDaMezzanotte = ore * 60 + minuti;
    }

    public int getOre() {
        return minutiDaMezzanotte / 60;
    }

    public int getMinuti() {
        return minutiDaMezzanotte % 60;
    }

    @Override
    public String toString() {
        return String.format("%02d:%02d", getOre(), getMinuti());
    }

    public static void main(String[] args) {
        System.out.println(new Orario(8, 5));   // 08:05
    }
}
```

Chi usa la classe vede solo costruttore e metodi pubblici. Finché questi si comportano allo stesso modo, gli attributi privati si possono cambiare liberamente.
