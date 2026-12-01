# 010 - Eccezioni: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Può non esistere un valore libero, il chiamante può ignorarlo e il valore non descrive il problema.  
2. Vengono saltate.  
3. Si cerca, dall'alto, la prima riga `at` che indica una propria classe.  
4. Viene eseguito il primo compatibile; un tipo generale messo prima renderebbe irraggiungibili i successivi.  
5. All'uscita dal `try`, con o senza eccezione, salvo casi estremi come `System.exit`.  
6. Per le controllate il compilatore impone di gestirle o dichiararle.  
7. `throw` lancia un'eccezione; `throws` dichiara quali possono uscire dal metodo.  
8. L'errore scompare e il programma prosegue in uno stato scorretto.  
9. In ordine inverso a quello di apertura.  
10. In quello che interagisce con l'utente.  

## E010.1

```java
// File: Converti.java
public class Converti {

    static int convertiOZero(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println(convertiOZero("42"));
        System.out.println(convertiOZero("abc"));
        System.out.println(convertiOZero(null));
    }
}
```

È pericoloso quando 0 è anche un dato valido: non si distingue "l'utente ha scritto 0" da "dato errato". `Integer.parseInt(null)` genera `NumberFormatException`, quindi anche questo caso restituisce 0.

## E010.2

```java
// File: SommaValidi.java
public class SommaValidi {
    public static void main(String[] args) {
        String[] dati = {"10", "due", "-3", "", "5"};
        int somma = 0;
        int scartati = 0;

        for (String s : dati) {
            try {
                somma += Integer.parseInt(s);
            } catch (NumberFormatException e) {
                scartati++;
            }
        }
        System.out.println("somma = " + somma + ", scartati = " + scartati);   // 12, 2
    }
}
```

## E010.3

Con `null`, `parseInt` genera `NumberFormatException`, intercettata dal `catch`. Il programma stampa `controllato: null` e poi, se il chiamante stampa il risultato, `non numero`.

## E010.4

```java
// File: Radice.java
public class Radice {

    static double radice(double x) {
        if (x < 0) {
            throw new IllegalArgumentException("valore negativo: " + x);
        }
        return Math.sqrt(x);
    }

    public static void main(String[] args) {
        System.out.println(radice(16));
        try {
            radice(-1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

## E010.5

```java
// File: Calcolatrice.java
import java.util.Scanner;

public class Calcolatrice {

    static int calcola(String riga) {
        String[] parti = riga.strip().split("\\s+");
        if (parti.length != 3) {
            throw new IllegalArgumentException("formato: numero operatore numero");
        }
        int a = Integer.parseInt(parti[0]);
        int b = Integer.parseInt(parti[2]);
        return switch (parti[1]) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> throw new IllegalArgumentException("operatore sconosciuto: " + parti[1]);
        };
    }

    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        while (tastiera.hasNextLine()) {
            String riga = tastiera.nextLine();
            if (riga.equals("fine")) {
                break;
            }
            try {
                System.out.println(calcola(riga));
            } catch (NumberFormatException e) {
                System.out.println("operando non intero");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } catch (ArithmeticException e) {
                System.out.println("divisione per zero");
            }
        }
    }
}
```

`NumberFormatException` deve precedere `IllegalArgumentException`, di cui è sottoclasse. La calcolatrice non controlla l'overflow.

## E010.6

```java
// File: EsercizioVoto.java
public class EsercizioVoto {

    static class VotoNonValidoException extends Exception {
        private final int voto;

        VotoNonValidoException(int voto) {
            super("voto non valido: " + voto);
            this.voto = voto;
        }

        int getVoto() {
            return voto;
        }
    }

    static class Registro {
        private int somma;
        private int quanti;

        void aggiungi(int voto) throws VotoNonValidoException {
            if (voto < 1 || voto > 10) {
                throw new VotoNonValidoException(voto);
            }
            somma += voto;
            quanti++;
        }

        double media() {
            if (quanti == 0) {
                throw new IllegalStateException("nessun voto");
            }
            return (double) somma / quanti;
        }
    }

    public static void main(String[] args) {
        Registro r = new Registro();
        for (int voto : new int[] {7, 12, 9}) {
            try {
                r.aggiungi(voto);
            } catch (VotoNonValidoException e) {
                System.out.println("rifiutato " + e.getVoto());
            }
        }
        System.out.println(r.media());   // 8.0
    }
}
```

## E010.7

```java
// File: EsercizioCronometro.java
public class EsercizioCronometro {

    static class Cronometro implements AutoCloseable {
        private final long inizio = System.nanoTime();

        @Override
        public void close() {
            long millisecondi = (System.nanoTime() - inizio) / 1_000_000;
            System.out.println("tempo: " + millisecondi + " ms");
        }
    }

    public static void main(String[] args) {
        try (Cronometro c = new Cronometro()) {
            long somma = 0;
            for (int i = 0; i < 10_000_000; i++) {
                somma += i;
            }
            System.out.println(somma);
        }
    }
}
```

`close` non dichiara eccezioni, quindi non serve un `catch`. Il tempo cambia da un'esecuzione all'altra.

## E010.8

```java
// File: EsercizioTrasferimento.java
public class EsercizioTrasferimento {

    static class SaldoInsufficienteException extends Exception {
        SaldoInsufficienteException(long mancante) {
            super("mancano " + mancante);
        }
    }

    static class Conto {
        private long saldo;

        Conto(long saldo) {
            this.saldo = saldo;
        }

        void trasferisci(Conto destinazione, long importo) throws SaldoInsufficienteException {
            if (destinazione == null || destinazione == this || importo <= 0) {
                throw new IllegalArgumentException("richiesta non valida");
            }
            if (importo > saldo) {
                throw new SaldoInsufficienteException(importo - saldo);
            }
            long nuovoSaldoDestinazione = Math.addExact(destinazione.saldo, importo);
            saldo -= importo;
            destinazione.saldo = nuovoSaldoDestinazione;
        }
    }

    public static void main(String[] args) {
        Conto a = new Conto(500);
        Conto b = new Conto(0);
        try {
            a.trasferisci(b, 200);
            a.trasferisci(b, 900);
        } catch (SaldoInsufficienteException e) {
            System.out.println(e.getMessage());          // mancano 600
        }
        System.out.println(a.saldo + " " + b.saldo);     // 300 200
    }
}
```

Tutto ciò che può fallire è eseguito prima delle modifiche. La garanzia vale in un programma con un solo flusso di esecuzione.

## E010.9

```java
// File: EsercizioRighe.java
public class EsercizioRighe {

    static class RigaNonValidaException extends Exception {
        RigaNonValidaException(String messaggio) {
            super(messaggio);
        }

        RigaNonValidaException(String messaggio, Throwable causa) {
            super(messaggio, causa);
        }
    }

    static int voto(String riga) throws RigaNonValidaException {
        String[] parti = riga.split(";", -1);
        if (parti.length != 2 || parti[0].isBlank()) {
            throw new RigaNonValidaException("formato errato");
        }
        try {
            int v = Integer.parseInt(parti[1].strip());
            if (v < 1 || v > 10) {
                throw new RigaNonValidaException("voto fuori intervallo");
            }
            return v;
        } catch (NumberFormatException e) {
            throw new RigaNonValidaException("voto non numerico", e);
        }
    }

    public static void main(String[] args) {
        String[] righe = {"Anna;8", "Luca;sei", "Sara", "Marco;15", "Elena;6"};
        int somma = 0;
        int validi = 0;

        for (int i = 0; i < righe.length; i++) {
            try {
                somma += voto(righe[i]);
                validi++;
            } catch (RigaNonValidaException e) {
                System.out.println("riga " + (i + 1) + ": " + e.getMessage());
                if (e.getCause() != null) {
                    System.out.println("  causa: " + e.getCause().getMessage());
                }
            }
        }

        if (validi == 0) {
            System.out.println("nessun voto valido");
        } else {
            System.out.println("media: " + (double) somma / validi);   // 7.0
        }
    }
}
```

`split(";", -1)` conserva anche gli ultimi campi vuoti.
