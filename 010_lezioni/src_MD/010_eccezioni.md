# 010 - Eccezioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare che cos'è un'eccezione e come si propaga;  
- leggere una traccia dello stack (*stack trace*);  
- gestire le eccezioni con `try`, `catch` e `finally`;  
- distinguere eccezioni controllate e non controllate;  
- segnalare errori con `throw` e dichiararli con `throws`;  
- definire eccezioni personalizzate;  
- chiudere le risorse con `try-with-resources`;  
- decidere **dove** e **se** gestire un errore.  

## Prerequisiti

- Lezioni 004, 006 e 007.  

## 1. Il problema degli errori in esecuzione

Un programma compilato correttamente può comunque incontrare situazioni anomale: un testo dove serve un numero, un indice fuori dall'array, un file che non esiste.

Una soluzione è far restituire ai metodi un valore speciale:

```java
// File: CodiceErrore.java
public class CodiceErrore {

    static int dividi(int a, int b) {
        if (b == 0) {
            return -1;                 // "errore"
        }
        return a / b;
    }

    public static void main(String[] args) {
        System.out.println(dividi(10, 0));    // -1: errore
        System.out.println(dividi(-10, 10));  // -1: risultato corretto!
    }
}
```

Questa tecnica ha tre difetti:

- non sempre esiste un valore "libero" da usare come segnale;  
- chi chiama può dimenticare di controllarlo, e il programma prosegue con un dato sbagliato;  
- il valore non spiega che cosa è successo.  

Un'**eccezione** è un oggetto che descrive una situazione anomala. Quando viene **lanciata**, il flusso normale si interrompe e il controllo passa al codice in grado di **gestirla**.

## 2. Che cosa succede quando non viene gestita

```java
// File: NonGestita.java
public class NonGestita {
    public static void main(String[] args) {
        int[] voti = {7, 8};
        System.out.println("prima");
        System.out.println(voti[2]);          // indice non valido
        System.out.println("dopo");           // non viene eseguita
    }
}
```

Il programma stampa `prima` e poi termina con un messaggio come questo:

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
	at NonGestita.main(NonGestita.java:6)
```

Il programma sopra è volutamente destinato a fallire.

### Leggere la traccia dello stack

Quando i metodi si chiamano a catena, la traccia mostra tutta la catena.

```java
// File: Catena.java
public class Catena {

    static int terzo(String s) {
        return Integer.parseInt(s);
    }

    static int secondo(String s) {
        return terzo(s) * 2;
    }

    public static void main(String[] args) {
        System.out.println(secondo("dodici"));
    }
}
```

Anche questo programma termina con un errore. La traccia è simile a questa (le righe interne della libreria variano):

```text
Exception in thread "main" java.lang.NumberFormatException: For input string: "dodici"
	at java.base/java.lang.NumberFormatException.forInputString(...)
	at java.base/java.lang.Integer.parseInt(...)
	at java.base/java.lang.Integer.parseInt(...)
	at Catena.terzo(Catena.java:5)
	at Catena.secondo(Catena.java:9)
	at Catena.main(Catena.java:13)
```

Come si legge:

1. la **prima riga** indica il tipo di eccezione e il messaggio;  
2. le righe `at ...` vanno dal punto in cui è nata l'eccezione (in alto) fino a `main` (in basso);  
3. conviene cercare la **prima riga che riguarda il proprio codice**, qui `Catena.java:5`;  
4. se compare `Caused by:`, più sotto è indicata la causa originaria.  

## 3. `try` e `catch`

```java
// File: PrimoCatch.java
public class PrimoCatch {
    public static void main(String[] args) {
        String testo = "dodici";

        try {
            int n = Integer.parseInt(testo);
            System.out.println("Numero: " + n);          // saltata
        } catch (NumberFormatException e) {
            System.out.println("Non è un numero: " + testo);
            System.out.println("Dettaglio: " + e.getMessage());
        }

        System.out.println("Il programma continua");
    }
}
```

- Nel blocco `try` si scrive il codice che può fallire.  
- Se nasce un'eccezione, le istruzioni rimanenti del `try` vengono **saltate**.  
- Si esegue il primo `catch` compatibile con il tipo dell'eccezione.  
- Poi l'esecuzione prosegue **dopo** l'intero blocco.  
- Se non nasce nessuna eccezione, i `catch` vengono ignorati.  

### Chiedere di nuovo un dato

Un uso tipico è ripetere la richiesta finché il dato non è valido.

```java
// File: ChiediEta.java
import java.util.Scanner;

public class ChiediEta {

    static int leggiEta(Scanner tastiera) {
        while (true) {
            System.out.print("Età: ");
            String riga = tastiera.nextLine().strip();
            try {
                int eta = Integer.parseInt(riga);
                if (eta >= 0 && eta <= 130) {
                    return eta;
                }
                System.out.println("Valore fuori intervallo");
            } catch (NumberFormatException e) {
                System.out.println("Scrivere un numero intero");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("Letta: " + leggiEta(new Scanner(System.in)));
    }
}
```

Leggere una riga intera con `nextLine` e poi convertirla evita i problemi dei caratteri lasciati nel flusso da `nextInt`.

Si noti che il controllo dell'intervallo è un normale `if`: non serve un'eccezione per una condizione che si può verificare direttamente.

### Più blocchi `catch`

```java
// File: PiuCatch.java
public class PiuCatch {

    static void prova(String[] dati, int posizione) {
        try {
            int n = Integer.parseInt(dati[posizione]);
            System.out.println(100 / n);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("posizione inesistente");
        } catch (NumberFormatException e) {
            System.out.println("testo non numerico");
        } catch (ArithmeticException e) {
            System.out.println("divisione per zero");
        }
    }

    public static void main(String[] args) {
        String[] dati = {"4", "x", "0"};
        prova(dati, 0);     // 25
        prova(dati, 1);     // testo non numerico
        prova(dati, 2);     // divisione per zero
        prova(dati, 7);     // posizione inesistente
    }
}
```

I `catch` sono esaminati **in ordine**. Un tipo più generale deve stare **dopo** quelli più specifici: un `catch (Exception e)` scritto per primo li renderebbe irraggiungibili, e il compilatore segnalerebbe un errore.

### Multi-catch

Se tipi non imparentati richiedono la stessa gestione, si possono unire con `|`.

```java
// File: MultiCatch.java
public class MultiCatch {
    public static void main(String[] args) {
        String[] ingressi = {"5", "zero", "0"};
        for (String s : ingressi) {
            try {
                System.out.println(10 / Integer.parseInt(s));
            } catch (NumberFormatException | ArithmeticException e) {
                System.out.println("dato non utilizzabile: " + s);
            }
        }
    }
}
```

### I metodi di un'eccezione

```java
// File: Informazioni.java
public class Informazioni {
    public static void main(String[] args) {
        try {
            Object o = "testo";
            Integer n = (Integer) o;
            System.out.println(n);
        } catch (ClassCastException e) {
            System.out.println(e.getClass().getSimpleName());   // ClassCastException
            System.out.println(e.getMessage() != null);         // true
            // e.printStackTrace();   // stampa tipo, messaggio e traccia
        }
    }
}
```

## 4. Propagazione

Se un metodo non gestisce un'eccezione, questa passa al **chiamante**, e così via. Se nessuno la gestisce, arriva oltre `main`, e il thread termina stampando la traccia.

```java
// File: Propagazione.java
public class Propagazione {

    static void c() {
        System.out.println("inizio c");
        throw new IllegalStateException("problema in c");
    }

    static void b() {
        System.out.println("inizio b");
        c();
        System.out.println("fine b");          // saltata
    }

    static void a() {
        try {
            b();
        } catch (IllegalStateException e) {
            System.out.println("a gestisce: " + e.getMessage());
        }
        System.out.println("fine a");
    }

    public static void main(String[] args) {
        a();
        System.out.println("fine main");
    }
}
```

Output:

```text
inizio b
inizio c
a gestisce: problema in c
fine a
fine main
```

`b` non sa che cosa fare dell'errore e non lo intercetta. `a` ha le informazioni per gestirlo.

## 5. `finally`

Il blocco `finally` viene eseguito quando si esce dal `try`, sia che tutto vada bene, sia che nasca un'eccezione, anche se nel `try` o nel `catch` c'è un `return`. Fanno eccezione casi estremi, come l'arresto della JVM con `System.exit`.

```java
// File: Finale.java
public class Finale {

    static String prova(String testo) {
        try {
            Integer.parseInt(testo);
            return "numero";
        } catch (NumberFormatException e) {
            return "non numero";
        } finally {
            System.out.println("controllato: " + testo);
        }
    }

    public static void main(String[] args) {
        System.out.println(prova("12"));
        System.out.println(prova("a"));
    }
}
```

Output:

```text
controllato: 12
numero
controllato: a
non numero
```

Le combinazioni possibili sono `try`-`catch`, `try`-`finally` e `try`-`catch`-`finally`.

**Non usare `return` né lanciare eccezioni dentro `finally`:** un `return` in quel punto cancella l'eccezione in corso o sostituisce il valore restituito, nascondendo errori.

## 6. La gerarchia delle eccezioni

Tutto ciò che si può lanciare discende da `Throwable`.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    Throwable <|-- Error
    Throwable <|-- Exception
    Exception <|-- RuntimeException
    Exception <|-- IOException
    RuntimeException <|-- NullPointerException
    RuntimeException <|-- IllegalArgumentException
    RuntimeException <|-- IllegalStateException
    RuntimeException <|-- ArithmeticException
    RuntimeException <|-- IndexOutOfBoundsException
    IllegalArgumentException <|-- NumberFormatException
    IOException <|-- FileNotFoundException
```

| Categoria | Classi | Controllate? | Esempi | Significato |
|---|---|---|---|---|
| errori | `Error` e sottoclassi | no | `OutOfMemoryError`, `StackOverflowError` | problemi gravi; di norma non si gestiscono |
| eccezioni non controllate | `RuntimeException` e sottoclassi | no | `NullPointerException`, `IllegalArgumentException` | di solito difetti del programma o uso scorretto di un metodo |
| eccezioni controllate | le altre sottoclassi di `Exception` | sì | `IOException` | condizioni previste ma fuori dal controllo del programma |

Poiché `NumberFormatException` è una sottoclasse di `IllegalArgumentException`, un `catch (IllegalArgumentException e)` intercetta anche essa: i `catch` seguono le regole del polimorfismo.

### Le eccezioni più comuni

| Eccezione | Causa tipica |
|---|---|
| `NullPointerException` | uso di un riferimento `null` |
| `ArrayIndexOutOfBoundsException` | indice di array non valido |
| `StringIndexOutOfBoundsException` | indice di stringa non valido |
| `ClassCastException` | downcast non valido |
| `ArithmeticException` | divisione intera per zero |
| `NumberFormatException` | testo non convertibile in numero |
| `IllegalArgumentException` | argomento non accettabile |
| `IllegalStateException` | operazione non permessa nello stato attuale |
| `UnsupportedOperationException` | operazione non supportata, per esempio modificare una lista non modificabile |
| `InputMismatchException` | `Scanner` riceve un dato del tipo sbagliato |

## 7. Eccezioni controllate: gestire o dichiarare

Per le eccezioni **controllate** (*checked*) il compilatore impone la regola **gestisci o dichiara**: un metodo che può generarne una deve

- intercettarla con `try`-`catch`, **oppure**  
- dichiararla nella sua intestazione con `throws`.  

```java
// File: GestisciODichiara.java
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class GestisciODichiara {

    // dichiara: sarà il chiamante a decidere
    static String leggiTutto(Path percorso) throws IOException {
        return Files.readString(percorso);
    }

    public static void main(String[] args) {
        // gestisce: qui si può informare l'utente
        try {
            System.out.println(leggiTutto(Path.of("inesistente.txt")));
        } catch (IOException e) {
            System.out.println("Impossibile leggere il file: " + e.getClass().getSimpleName());
        }
    }
}
```

Output: `Impossibile leggere il file: NoSuchFileException`.

Senza il `try`-`catch` e senza `throws` il compilatore segnala:

```text
unreported exception IOException; must be caught or declared to be thrown
```

Un metodo che ridefinisce un altro non può dichiarare eccezioni controllate **nuove o più generali** di quelle del metodo ridefinito: chi usa il tipo della superclasse non saprebbe di doverle gestire.

| | `throw` | `throws` |
|---|---|---|
| dove si scrive | nel corpo del metodo | nell'intestazione |
| che cosa fa | **lancia** un oggetto eccezione | **dichiara** quali eccezioni possono uscire |
| esempio | `throw new IOException("...");` | `void salva() throws IOException` |

## 8. Lanciare eccezioni

Quando un metodo non può svolgere il proprio compito, deve segnalarlo.

```java
// File: Classe.java
public class Classe {
    private final String[] alunni = new String[2];
    private int quanti;

    public void iscrivi(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome mancante");     // argomento sbagliato
        }
        if (quanti == alunni.length) {
            throw new IllegalStateException("classe completa");      // stato che non lo permette
        }
        alunni[quanti++] = nome;
    }

    public static void main(String[] args) {
        Classe c = new Classe();
        String[] richieste = {"Anna", "  ", "Luca", "Sara"};

        for (String nome : richieste) {
            try {
                c.iscrivi(nome);
                System.out.println("iscritto: " + nome);
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("rifiutato: " + e.getMessage());
            }
        }
    }
}
```

Output:

```text
iscritto: Anna
rifiutato: nome mancante
iscritto: Luca
rifiutato: classe completa
```

Buone regole:

- controllare le **precondizioni** all'inizio del metodo, prima di modificare lo stato;  
- scegliere il tipo più adatto tra quelli esistenti;  
- scrivere un messaggio che aiuti a capire, includendo il valore ricevuto quando non è riservato.  

Per i controlli sui riferimenti esiste `Objects.requireNonNull`:

```java
// File: RichiestaNonNull.java
import java.util.Objects;

public class RichiestaNonNull {
    static final class Libro {
        private final String titolo;

        Libro(String titolo) {
            this.titolo = Objects.requireNonNull(titolo, "titolo obbligatorio");
        }
    }

    public static void main(String[] args) {
        try {
            new Libro(null);
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());    // titolo obbligatorio
        }
    }
}
```

## 9. Eccezioni personalizzate

Si definisce una propria eccezione quando serve un tipo che **descriva un problema del dominio** e che il chiamante possa intercettare in modo specifico, eventualmente con dati aggiuntivi.

- `extends Exception`: eccezione **controllata**;  
- `extends RuntimeException`: eccezione **non controllata**.  

```java
// File: SaldoInsufficienteException.java
public class SaldoInsufficienteException extends Exception {
    private final long mancante;

    public SaldoInsufficienteException(long mancante) {
        super("saldo insufficiente, mancano " + mancante + " centesimi");
        this.mancante = mancante;
    }

    public long getMancante() {
        return mancante;
    }
}
```

```java
// File: Conto.java
public class Conto {
    private long saldo;

    public Conto(long saldoIniziale) {
        saldo = saldoIniziale;
    }

    public void preleva(long importo) throws SaldoInsufficienteException {
        if (importo <= 0) {
            throw new IllegalArgumentException("importo non positivo: " + importo);
        }
        if (importo > saldo) {
            throw new SaldoInsufficienteException(importo - saldo);
        }
        saldo -= importo;
    }

    public long getSaldo() {
        return saldo;
    }
}
```

```java
// File: ProvaPrelievo.java
public class ProvaPrelievo {
    public static void main(String[] args) {
        Conto conto = new Conto(1000);
        try {
            conto.preleva(300);
            conto.preleva(900);
        } catch (SaldoInsufficienteException e) {
            System.out.println(e.getMessage());
            System.out.println("Mancano: " + e.getMancante());
        }
        System.out.println("Saldo: " + conto.getSaldo());
    }
}
```

Output:

```text
saldo insufficiente, mancano 200 centesimi
Mancano: 200
Saldo: 700
```

Per convenzione il nome termina con `Exception`. Se il saldo insufficiente è un esito del tutto ordinario, può bastare un metodo che restituisce un `boolean`, come nella lezione 005: la scelta dipende da quanto è importante impedire che il chiamante lo ignori.

### Controllata o non controllata?

| Domanda | Se la risposta è sì |
|---|---|
| l'errore dipende da un uso scorretto del metodo, evitabile controllando prima? | non controllata |
| è una situazione prevedibile ma inevitabile, da cui il chiamante può ragionevolmente riprendersi? | controllata |

### Conservare la causa

A volte conviene trasformare un'eccezione tecnica in una più significativa. La **causa** va conservata passandola al costruttore.

```java
// File: ConCausa.java
public class ConCausa {

    static class DatiNonValidiException extends Exception {
        DatiNonValidiException(String messaggio, Throwable causa) {
            super(messaggio, causa);
        }
    }

    static int leggiVoto(String riga) throws DatiNonValidiException {
        try {
            return Integer.parseInt(riga);
        } catch (NumberFormatException e) {
            throw new DatiNonValidiException("riga non valida: " + riga, e);
        }
    }

    public static void main(String[] args) {
        try {
            leggiVoto("sette");
        } catch (DatiNonValidiException e) {
            System.out.println(e.getMessage());
            System.out.println("causa: " + e.getCause().getClass().getSimpleName());
        }
    }
}
```

### Rilanciare

Un `catch` può svolgere un'azione e poi rilanciare con `throw e;`, quando non è in grado di risolvere il problema.

## 10. `try-with-resources`

File, connessioni e altre **risorse** vanno chiuse. La forma `try-with-resources` le chiude **automaticamente** all'uscita dal blocco, anche in caso di eccezione. La risorsa deve implementare l'interfaccia `AutoCloseable`, che dichiara il metodo `close`.

```java
// File: Risorse.java
public class Risorse {

    static class Risorsa implements AutoCloseable {
        private final String nome;

        Risorsa(String nome) {
            this.nome = nome;
            System.out.println("apro " + nome);
        }

        @Override
        public void close() {
            System.out.println("chiudo " + nome);
        }
    }

    public static void main(String[] args) {
        try (Risorsa a = new Risorsa("A");
             Risorsa b = new Risorsa("B")) {
            System.out.println("lavoro");
            throw new IllegalStateException("guasto");
        } catch (IllegalStateException e) {
            System.out.println("gestisco " + e.getMessage());
        }
    }
}
```

Output:

```text
apro A
apro B
lavoro
chiudo B
chiudo A
gestisco guasto
```

Le risorse sono chiuse in **ordine inverso** a quello di apertura, e **prima** di eseguire il `catch`. Se sia il corpo sia `close` generano un'eccezione, viene propagata quella del corpo; l'altra è conservata tra le eccezioni *soppresse* (`getSuppressed`). L'uso con i file è nella lezione 013.

## 11. Dove gestire un'eccezione

La domanda guida è: **in questo punto so fare qualcosa di utile?** Per esempio: chiedere di nuovo il dato, usare un valore alternativo previsto, informare l'utente, annullare l'operazione.

- Se sì, gestire qui.  
- Se no, lasciare che si propaghi.  

In un programma testuale di solito:

| Livello | Che cosa fa |
|---|---|
| classi del modello | controllano i dati e **lanciano** eccezioni |
| livello intermedio | le lascia passare, o le trasforma conservando la causa |
| interazione con l'utente | le **intercetta** e mostra un messaggio comprensibile |

### Pratiche da evitare

**Il `catch` vuoto** nasconde l'errore: il programma prosegue in uno stato sbagliato.

```text
try {
    salva(dati);
} catch (IOException e) {
}                          // MAI: i dati sono persi e nessuno lo sa
```

**Intercettare tutto** con `catch (Exception e)` cattura anche i difetti del programma, che andrebbero corretti. Usarlo solo in punti ben scelti, per esempio al livello più alto, registrando l'errore.

**Usare le eccezioni per il normale flusso:** non si scorre un array finché genera `ArrayIndexOutOfBoundsException`; si controlla `length`.

**Intercettare `NullPointerException`** invece di correggere il difetto.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| `catch` generale prima di quello specifico | `exception ... has already been caught` | ordinare dal più specifico al più generale |
| eccezione controllata né gestita né dichiarata | errore di compilazione | `try`-`catch` oppure `throws` |
| variabile dichiarata nel `try` e usata dopo | `cannot find symbol` | dichiararla prima del `try` |
| `catch` vuoto | errori invisibili | gestire o propagare |
| `throws` aggiunto fino a `main` senza mai gestire | l'utente vede la traccia dello stack | gestire dove si può informare l'utente |
| `throw` al posto di `throws` o viceversa | errore di compilazione | `throw` nel corpo, `throws` nell'intestazione |
| modificare lo stato prima dei controlli | oggetto lasciato a metà | controllare tutto, poi modificare |
| creare l'eccezione senza `throw` | non succede niente | scrivere `throw new ...` |
| perdere la causa originaria | diagnosi difficile | passarla al costruttore |

## Domande di verifica

1. Quali difetti ha la segnalazione degli errori con valori speciali?  
2. Che cosa succede alle istruzioni del `try` successive a quella che genera un'eccezione?  
3. Come si trova, in una traccia dello stack, il punto del proprio codice da controllare?  
4. Perché l'ordine dei `catch` è importante?  
5. Quando viene eseguito `finally`?  
6. Qual è la differenza tra eccezioni controllate e non controllate?  
7. Qual è la differenza tra `throw` e `throws`?  
8. Perché un `catch` vuoto è dannoso?  
9. In quale ordine `try-with-resources` chiude le risorse?  
10. In quale livello di un programma conviene mostrare i messaggi di errore all'utente?  

## Esercizi

Le soluzioni sono in `010_eccezioni_soluzioni.md`.

### Base

- **E010.1** Scrivere `static int convertiOZero(String s)`, che restituisce 0 se il testo non è un intero. Discutere quando questa scelta è pericolosa.  
- **E010.2** Dato un array di stringhe, sommare quelle che rappresentano interi e contare quelle scartate.  
- **E010.3** Prevedere l'output dell'esempio `Finale` quando `prova` riceve `null`.  
- **E010.4** Scrivere `static double radice(double x)` che lancia un'eccezione adatta se `x` è negativo, e provarlo.  

### Intermedio

- **E010.5** Scrivere una calcolatrice che legge righe come `12 / 4` finché si scrive `fine`, gestendo tutti gli errori di formato, di operatore e di divisione per zero senza terminare.  
- **E010.6** Definire l'eccezione controllata `VotoNonValidoException`, che conserva il voto rifiutato, e usarla in una classe `Registro`.  
- **E010.7** Creare una risorsa `Cronometro implements AutoCloseable` che alla chiusura stampa il tempo trascorso.  

### Avanzato

- **E010.8** Realizzare il trasferimento tra due conti usando `SaldoInsufficienteException`. Garantire che in caso di errore nessun saldo cambi.  
- **E010.9** Elaborare un array di righe `nome;voto`. Per ogni riga errata segnalare numero di riga, motivo e causa, continuando con le successive. Alla fine stampare la media dei voti validi.  
