# Programmazione di base in Java: percorso guidato con esercizi svolti

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

Percorso graduale sui concetti di base della programmazione.  
Ogni concetto è spiegato prima con un diagramma di flusso o in pseudo-codice, poi in Java.

## Indice

- Come usare questo documento  
- Metodo di lavoro e strumenti  
- Leggere gli errori  
- Pseudo-codice e Java  
- Percorso a tappe  
  1. Sequenza, variabili, input e output  
  2. Espressioni e operatori  
  3. Selezione: if, if-else, if annidati  
  4. Selezione multipla: switch  
  5. Iterazione con while  
  6. Iterazione con do-while  
  7. Iterazione con for  
  8. Cicli annidati  
  9. Verifica sulle strutture di controllo  
  10. Metodi statici (funzioni)  
  11. Array  
  12. Stringhe  
  13. Classi come contenitori di dati  
  14. Riferimenti e memoria  
  15. Classi, package e jar  
- Appendice: gli strumenti del JDK  

## Come usare la versione con le soluzioni

- La soluzione va consultata dopo un tentativo autonomo.  
- Anche una soluzione diversa può essere corretta: il confronto va fatto sui risultati.  
- Ogni soluzione è un programma completo, salvo gli esercizi su package e jar (E15.5, E15.6, E15.7).  
- Per l'esecuzione serve un file con il nome indicato. **Ogni soluzione va salvata in una cartella diversa:** soluzioni diverse possono definire classi con lo stesso nome.  
- Quando la consegna chiede più file (per esempio E15.1), la soluzione è riunita in un solo file per una prova rapida; lo svolgimento dell'esercizio richiede la separazione delle classi.  
- Negli esercizi senza lettura di dati, i valori sono scritti nel codice e possono essere modificati.  

---

# Come usare questo documento

## Struttura di ogni tappa

1. **Obiettivi**: le competenze della tappa.  
2. **Concetto**: la spiegazione.  
3. **Esempio svolto**: un problema risolto, da copiare, eseguire e modificare.  
4. **Esercizi**: dal più semplice al più difficile.  

La tappa 9 contiene obiettivi ed esercizi di verifica.

## Livelli e codici degli esercizi

- **[B] Base**: esercizi da svolgere nell'ordine.  
- **[A] Approfondimento**: esercizi da affrontare dopo quelli di base della stessa tappa, oppure su assegnazione del docente.  
- Il codice, per esempio **E5.3**, indica la tappa 5, esercizio 3.  
- Un codice con una lettera, per esempio **E5.4a**, indica un **passo intermedio**: si svolge dopo E5.4. Il codice **E2.0** si svolge prima di E2.1.  
- Negli esempi di esecuzione, le righe che iniziano con `>` sono i valori **digitati da tastiera** (senza il simbolo `>`).  
- Il **Suggerimento** va letto dopo un primo tentativo di soluzione.  

## Lista di autoverifica

Un esercizio è completato quando sono soddisfatte le condizioni seguenti:

- [ ] il programma si compila senza errori;  
- [ ] l'output corrisponde a quello richiesto;  
- [ ] il programma, se legge dati, è stato provato con almeno tre valori diversi;  
- [ ] sono stati provati i casi limite pertinenti (zero, numeri negativi, valori sul confine di una condizione);  
- [ ] i nomi delle variabili fanno capire che cosa contengono;  
- [ ] il codice è indentato.  

Controllo aggiuntivo: compilare con `javac -Xlint:all` e leggere gli eventuali avvisi.

## Segnalazione di una difficoltà

Una difficoltà va segnalata **subito** al docente, anche in privato. Modello:

```text
Esercizio (codice):
Che cosa ho provato:
Che cosa non funziona (messaggio di errore, risultato sbagliato, non so da dove iniziare):
La prima cosa che non ho capito:
```

---

# Metodo di lavoro e strumenti

## I quattro passi per ogni esercizio

1. **Capire la consegna**  
   Rileggere il testo, individuare i dati in ingresso (input), i risultati attesi (output) e la regola che li collega. Confrontarsi con l'esempio di esecuzione. Se qualcosa non è chiaro, chiedere al docente prima di scrivere codice.
2. **Scrivere l'algoritmo**  
   Diagramma di flusso (per esempio con Flowgorithm: <http://www.flowgorithm.org/>) oppure pseudo-codice. Questo passo è indipendente dal linguaggio ed è quello in cui si ragiona.
3. **Tradurre in codice**  
   Tradurre l'algoritmo in Java usando la tabella della sezione «Pseudo-codice e Java».
4. **Provare**  
   Eseguire il programma con i valori dell'esempio e con altri valori scelti apposta, compresi i casi limite (zero, numeri negativi, valori al confine di una condizione).

Il passo 2 non va saltato: scrivere direttamente codice è il motivo più frequente del "non so da dove cominciare".

## Libro di testo e altre fonti

- Il **libro di testo** resta la base dello studio: questo documento lo integra, non lo sostituisce.  
- Fa parte dello studio della teoria **eseguire al computer tutti gli esempi** del libro e capire ogni riga: in un programma un solo dettaglio sbagliato può impedirne il funzionamento.  
- **Altre fonti** (siti, video) si usano dopo aver studiato l'argomento sul libro. Sono utili solo se lo studio è attivo: fermare il video, riscrivere il codice, eseguirlo, modificarlo. Guardare senza scrivere codice dà l'impressione di aver capito ma non produce apprendimento.  
- Sito consigliato per esercitarsi, da concordare con il docente: W3Schools, tutorial Java: <https://www.w3schools.com/java/>  

## Strumenti

- **JDK (Java Development Kit)**  
  contiene il compilatore e gli altri strumenti descritti nell'appendice sugli strumenti del JDK. Una distribuzione gratuita è Eclipse Temurin: <https://adoptium.net/installation>. Il docente indica la versione da installare; gli esempi di questo documento sono stati provati con JDK 21.
- **Editor/IDE**  
  quello usato nel libro di testo o indicato dal docente; in alternativa Visual Studio Code (<https://code.visualstudio.com/>) con l'estensione "Extension Pack for Java".
- **Linea di comando**  
  è consigliato saper compilare ed eseguire senza IDE, con i comandi dell'appendice sugli strumenti del JDK: l'IDE esegue gli stessi comandi, e quando qualcosa non funziona sapere cosa fa aiuta a capire l'errore.

Strumenti diversi da quelli usati in classe vanno usati solo dopo aver imparato a usare quelli.

---

# Leggere gli errori

## Leggere un errore del compilatore

Un messaggio di `javac` ha questa forma:

```text
Media.java:7: error: ';' expected
        int b = 5
                 ^
```

- `Media.java:7` è il file e la riga; il simbolo `^` indica il punto in cui il compilatore si è accorto dell'errore  
- l'errore a volte è nella riga **precedente** a quella indicata  
- correggere sempre il **primo** errore e ricompilare: molti errori successivi sono conseguenza del primo  

## Leggere un'eccezione durante l'esecuzione

Se il programma si compila ma si interrompe durante l'esecuzione, Java stampa un'**eccezione**:

```text
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
	at Vettori.main(Vettori.java:9)
```

- la prima riga indica il tipo di errore e una descrizione  
- la riga `at ...` indica il metodo, il file e la riga in cui si è verificato  

## Errori frequenti

| Sintomo | Causa probabile |
|---|---|
| `';' expected` | manca il punto e virgola |
| `cannot find symbol` | variabile, metodo o classe non dichiarati, oppure nome scritto in modo diverso (maiuscole e minuscole contano), oppure manca un `import` |
| `class X is public, should be declared in a file named X.java` | nome del file diverso dal nome della classe |
| `variable x might not have been initialized` | variabile usata prima di averle assegnato un valore |
| `incompatible types: possible lossy conversion from double to int` | assegnamento di un numero con la virgola a una variabile `int` |
| `Could not find or load main class` | nome della classe sbagliato nel comando `java`, oppure classpath errato (vedi l'appendice sugli strumenti del JDK) |
| `InputMismatchException` | l'utente ha inserito un dato del tipo sbagliato; su un PC configurato in italiano i numeri con la virgola si scrivono con la virgola (`3,5`), non con il punto |
| `ArrayIndexOutOfBoundsException` | indice fuori dall'array: gli indici vanno da 0 a `length - 1` |
| `NullPointerException` | uso di un oggetto che non è stato creato con `new` |
| il programma non termina | nel ciclo manca l'aggiornamento della variabile, oppure la condizione non diventa mai falsa |
| il confronto tra stringhe dà `false` anche se il testo è uguale | stringhe confrontate con `==` invece che con `equals` |
| la media è un numero intero | divisione tra interi: usare `double` o dividere per `2.0` |
| il ciclo si esegue una volta in più o in meno | confusione tra `<` e `<=` nella condizione |

## Debug con le stampe di controllo

Quando il programma si compila ma il risultato è sbagliato:

1. aggiungere stampe temporanee dei valori delle variabili nei punti critici, per esempio all'inizio di ogni ripetizione di un ciclo:  
   `System.out.println("DEBUG i=" + i + " somma=" + somma);`
2. confrontare i valori stampati con quelli previsti, scritti prima su carta in una tabella con il valore di ogni variabile a ogni passo (tabella di **tracing**)  
3. il primo punto in cui i valori sono diversi dal previsto indica dove si trova l'errore  
4. eliminare le stampe di controllo quando il programma funziona  

---

# Pseudo-codice e Java

| Pseudo-codice | Java |
|---|---|
| `INIZIO ... FINE` | `public static void main(String[] args) { ... }` |
| `SCRIVI "Ciao"` | `System.out.println("Ciao");` |
| `SCRIVI x` (senza andare a capo) | `System.out.print(x);` |
| `LEGGI x` (intero) | `x = sc.nextInt();` |
| `x ← 5` | `x = 5;` |
| `SE c ALLORA ... ALTRIMENTI ... FINE SE` | `if (c) { ... } else { ... }` |
| `MENTRE c ESEGUI ... FINE MENTRE` | `while (c) { ... }` |
| `ESEGUI ... MENTRE c` | `do { ... } while (c);` |
| `PER i DA 0 A 9 ... FINE PER` | `for (int i = 0; i <= 9; i++) { ... }` |
| `FUNZIONE f(a) ... RESTITUISCI r` | `static int f(int a) { ... return r; }` |

Nota sul ciclo `ESEGUI ... MENTRE c`: il ciclo **continua** finché la condizione `c` è vera, come in Java. In alcuni testi si trova la forma `RIPETI ... FINCHÉ c`, che invece **termina** quando `c` diventa vera: la condizione è quindi l'opposto.

Schema minimo di un programma Java che legge dati da tastiera, usato in tutti gli esempi:

```java
import java.util.Scanner;

public class Esercizio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // istruzioni
    }
}
```

Il file deve chiamarsi `Esercizio.java` (vedi l'appendice sugli strumenti del JDK). Negli esempi successivi, per brevità, è mostrato solo il contenuto del `main`.

Lettura con `Scanner`:

| Tipo di dato | Istruzione |
|---|---|
| intero | `int n = sc.nextInt();` |
| numero con la virgola | `double d = sc.nextDouble();` |
| una parola | `String s = sc.next();` |
| una riga intera, con gli spazi | `String s = sc.nextLine();` |
| un carattere | `char c = sc.next().charAt(0);` |

---

# Percorso a tappe

Gli **esempi svolti** delle tappe sono programmi completi (quelli con `Scanner` leggono i dati da tastiera). I brevi frammenti nelle spiegazioni vanno inseriti in un programma.

## Tappa 1 - Sequenza, variabili, input e output

### Obiettivi

- scrivere, compilare ed eseguire un programma  
- dichiarare una variabile, assegnarle un valore, stamparla  
- leggere un valore da tastiera  

### Concetto

- **Sequenza**  
  le istruzioni vengono eseguite una dopo l'altra, dall'alto verso il basso.
- **Variabile**  
  zona di memoria con un nome e un tipo, che contiene un valore modificabile. Tipi principali: `int` (interi), `double` (numeri con la virgola), `char` (un carattere), `boolean` (vero/falso), `String` (testo).
- **Assegnamento**  
  `x = 5;` significa "metti 5 in x", non "x è uguale a 5". Il valore precedente viene perso.

Diagramma di flusso della sequenza:

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart TD
    A([Inizio]) --> B[/LEGGI x/]
    B --> C[doppio = x * 2]
    C --> D[/SCRIVI doppio/]
    D --> E([Fine])
```

### Esempio svolto

Problema: leggere un numero intero e stamparne il doppio.

Pseudo-codice:

```text
INIZIO
    SCRIVI "Inserisci un numero: "
    LEGGI x
    doppio ← x * 2
    SCRIVI "Il doppio e' ", doppio
FINE
```

Java:

```java
import java.util.Scanner;

public class Doppio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Inserisci un numero: ");
        int x = sc.nextInt();                          // input
        int doppio = x * 2;                            // calcolo e assegnamento
        System.out.println("Il doppio e' " + doppio);  // output
    }
}
```

L'operatore `+` tra un testo e un numero li unisce (concatenazione): `"Il doppio e' " + 14` produce `"Il doppio e' 14"`.

Esempio di esecuzione:

```text
Inserisci un numero: 
> 7
Il doppio e' 14
```

### Esercizi

#### E1.1 [B] Primo programma

Stampare il messaggio `Hello world`. Compilare con `javac` ed eseguire con `java` da linea di comando (vedi l'appendice sugli strumenti del JDK).

**Soluzione** (file `E1_1.java`)

```java
public class E1_1 {
    public static void main(String[] args) {
        System.out.println("Hello world");
    }
}
```

#### E1.2 [B] Stampare una variabile

Dichiarare una variabile intera `num`, assegnarle il valore 5 e stamparla preceduta dal testo `num = `.

```text
num = 5
```

**Soluzione** (file `E1_2.java`)

```java
public class E1_2 {
    public static void main(String[] args) {
        int num = 5;
        System.out.println("num = " + num);
    }
}
```

#### E1.3 [B] Cambiare valore

Partendo da E1.2: dopo la stampa, assegnare a `num` il valore 8 e stamparla di nuovo.

```text
num = 5
num = 8
```

**Soluzione** (file `E1_3.java`)

```java
public class E1_3 {
    public static void main(String[] args) {
        int num = 5;
        System.out.println("num = " + num);
        num = 8;
        System.out.println("num = " + num);
    }
}
```

#### E1.4 [B] Leggere un numero

Leggere un numero intero da tastiera e stamparlo.

```text
Inserisci un numero: 
> 42
Hai inserito 42
```

**Soluzione** (file `E1_4.java`)

```java
import java.util.Scanner;

public class E1_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserisci un numero: ");
        int n = sc.nextInt();
        System.out.println("Hai inserito " + n);
    }
}
```

#### E1.4a [B] Leggere un numero e usarlo due volte

Leggere un numero intero e stamparlo in due frasi diverse.

```text
Inserisci un numero: 
> 9
Hai inserito 9
Il numero e' ancora 9
```

**Soluzione** (file `E1_4a.java`)

```java
import java.util.Scanner;

public class E1_4a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserisci un numero: ");
        int n = sc.nextInt();
        System.out.println("Hai inserito " + n);
        System.out.println("Il numero e' ancora " + n);
    }
}
```

#### E1.5 [B] Leggere un numero con la virgola

Come E1.4, ma con un numero di tipo `double`.

```text
Inserisci un numero: 
> 3,5
Hai inserito 3.5
```

> **Suggerimento:** `Scanner` usa le impostazioni della lingua del computer: su un PC configurato in italiano `nextDouble()` si aspetta la **virgola** (`3,5`) e con il punto (`3.5`) si interrompe con `InputMismatchException`. Per accettare sempre il punto, creare lo Scanner così:
> `Scanner sc = new Scanner(System.in).useLocale(java.util.Locale.US);`
> Nella stampa e nel codice sorgente, invece, Java usa sempre il punto.

**Soluzione** (file `E1_5.java`)

```java
import java.util.Scanner;

public class E1_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Inserisci un numero: ");
        double n = sc.nextDouble();
        System.out.println("Hai inserito " + n);
    }
}
```

**Spiegazione:** Su un PC configurato in italiano si digita `3,5`.

#### E1.6 [B] Leggere una parola

Leggere una parola e stamparla.

```text
Come ti chiami? 
> Anna
Ciao Anna
```

> **Suggerimento:** `sc.next()` legge una sola parola (si ferma al primo spazio); `sc.nextLine()` legge l'intera riga.

**Soluzione** (file `E1_6.java`)

```java
import java.util.Scanner;

public class E1_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Come ti chiami? ");
        String nome = sc.next();
        System.out.println("Ciao " + nome);
    }
}
```

#### E1.6a [B] Leggere due dati

Leggere un nome (una parola) e un'età (numero intero), poi stampare una sola frase.

```text
Nome: 
> Luca
Eta': 
> 16
Luca ha 16 anni
```

> **Suggerimento:** servono due variabili di tipo diverso: una `String` e un `int`.

**Soluzione** (file `E1_6a.java`)

```java
import java.util.Scanner;

public class E1_6a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nome: ");
        String nome = sc.next();
        System.out.println("Eta': ");
        int eta = sc.nextInt();
        System.out.println(nome + " ha " + eta + " anni");
    }
}
```

#### E1.7 [A] Scambio di due variabili

Assegnare `a = 3` e `b = 8`, scambiarne i valori e stamparli.

```text
Prima: a = 3, b = 8
Dopo: a = 8, b = 3
```

> **Suggerimento:** Scrivere `a = b; b = a;` non funziona: dopo la prima istruzione il valore originale di `a` è perso. Serve una terza variabile di appoggio.

**Soluzione** (file `E1_7.java`)

```java
public class E1_7 {
    public static void main(String[] args) {
        int a = 3;
        int b = 8;
        System.out.println("Prima: a = " + a + ", b = " + b);
        int appoggio = a;      // conservo il valore di a
        a = b;
        b = appoggio;
        System.out.println("Dopo: a = " + a + ", b = " + b);
    }
}
```

---

## Tappa 2 - Espressioni e operatori

### Obiettivi

- usare gli operatori aritmetici, compresi divisione intera e resto  
- scrivere condizioni con operatori di confronto e operatori logici  

### Concetto

- **Operatori aritmetici**: `+  -  *  /  %`  
  Tra due interi, `/` dà la **divisione intera** (`7 / 2` vale 3) e `%` il **resto** (`7 % 2` vale 1). Tra numeri `double`, `/` dà il risultato con la virgola (`7.0 / 2` vale 3.5).
- **Operatori di confronto**: `==  !=  <  <=  >  >=`  
  Il risultato è un `boolean`, cioè `true` o `false`. Attenzione: `=` assegna, `==` confronta.
- **Operatori logici**: `&&` (e), `||` (o), `!` (non)  
  Servono per combinare più condizioni: `eta >= 18 && eta < 65`.

Il resto della divisione è lo strumento principale per molti esercizi successivi:

| Condizione | Significato |
|---|---|
| `n % 2 == 0` | n è pari |
| `n % 2 != 0` | n è dispari |
| `n % 5 == 0` | n è multiplo di 5 |

### Esempio svolto

Problema: leggere i minuti totali e stamparli come ore e minuti.

```text
INIZIO
    LEGGI totale
    ore ← totale / 60
    minuti ← totale % 60
    SCRIVI ore, " ore e ", minuti, " minuti"
FINE
```

```java
import java.util.Scanner;

public class EsempioTappa2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totale = sc.nextInt();
        int ore = totale / 60;
        int minuti = totale % 60;
        System.out.println(ore + " ore e " + minuti + " minuti");
    }
}
```

```text
> 135
2 ore e 15 minuti
```

### Esercizi

#### E2.0 [B] La somma di due numeri

Leggere due interi e stampare la loro somma.

```text
> 17
> 5
Somma: 22
```

> **Suggerimento:** mettere l'operazione tra parentesi: `"Somma: " + (a + b)`.

**Soluzione** (file `E2_0.java`)

```java
import java.util.Scanner;

public class E2_0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Somma: " + (a + b));
    }
}
```

#### E2.1 [B] Le quattro operazioni

Leggere due interi `a` e `b` e stampare somma, differenza, prodotto, divisione intera e resto.

```text
> 17
> 5
Somma: 22
Differenza: 12
Prodotto: 85
Divisione intera: 3
Resto: 2
```

> **Suggerimento:** In una stampa le operazioni vanno tra parentesi: `"Somma: " + a + b` unisce i testi e stampa `Somma: 175`; `"Somma: " + (a + b)` stampa `Somma: 22`.

**Soluzione** (file `E2_1.java`)

```java
import java.util.Scanner;

public class E2_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Somma: " + (a + b));
        System.out.println("Differenza: " + (a - b));
        System.out.println("Prodotto: " + (a * b));
        System.out.println("Divisione intera: " + (a / b));
        System.out.println("Resto: " + (a % b));
    }
}
```

**Spiegazione:** La soluzione presume che `b` non sia 0.

#### E2.2 [B] Media di due numeri

Leggere due interi e stampare la media con la virgola.

```text
> 7
> 8
Media: 7.5
```

> **Suggerimento:** `(a + b) / 2` tra interi dà 7, non 7.5. Dividere per `2.0` oppure usare variabili `double`.

**Soluzione** (file `E2_2.java`)

```java
import java.util.Scanner;

public class E2_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        double media = (a + b) / 2.0;
        System.out.println("Media: " + media);
    }
}
```

#### E2.3 [B] Pari o dispari (solo calcolo)

Leggere un intero e stampare il resto della divisione per 2. Provare con diversi numeri e osservare: per quali numeri il resto è 0?

**Soluzione** (file `E2_3.java`)

```java
import java.util.Scanner;

public class E2_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(n % 2);
    }
}
```

**Spiegazione:** Il resto è 0 per i numeri pari. Per i numeri dispari negativi il resto è -1.

#### E2.4 [B] Valore di una condizione

Leggere un intero `n` e stampare il valore delle espressioni `n > 10`, `n % 2 == 0`, `n > 10 && n % 2 == 0`.

```text
> 12
n > 10: true
n pari: true
n > 10 e pari: true
```

**Soluzione** (file `E2_4.java`)

```java
import java.util.Scanner;

public class E2_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("n > 10: " + (n > 10));
        System.out.println("n pari: " + (n % 2 == 0));
        System.out.println("n > 10 e pari: " + (n > 10 && n % 2 == 0));
    }
}
```

#### E2.4a [B] Ultima cifra

Leggere un intero non negativo. Stampare l'ultima cifra e il numero che resta togliendo l'ultima cifra.

```text
> 472
Ultima cifra: 2
Numero senza l'ultima cifra: 47
```

> **Suggerimento:** usare `% 10` e `/ 10`.

**Soluzione** (file `E2_4a.java`)

```java
import java.util.Scanner;

public class E2_4a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Ultima cifra: " + (n % 10));
        System.out.println("Numero senza l'ultima cifra: " + (n / 10));
    }
}
```

#### E2.5 [A] Cifre di un numero

Leggere un intero di tre cifre e stampare separatamente centinaia, decine e unità.

```text
> 472
Centinaia: 4
Decine: 7
Unita': 2
```

> **Suggerimento:** Le unità sono `n % 10`; le centinaia sono `n / 100`; per le decine combinare `/` e `%`.

**Soluzione** (file `E2_5.java`)

```java
import java.util.Scanner;

public class E2_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int centinaia = n / 100;
        int decine = (n / 10) % 10;
        int unita = n % 10;
        System.out.println("Centinaia: " + centinaia);
        System.out.println("Decine: " + decine);
        System.out.println("Unita': " + unita);
    }
}
```

---

## Tappa 3 - Selezione: if, if-else, if annidati

### Obiettivi

- eseguire istruzioni solo se una condizione è vera  
- scegliere tra due alternative  
- gestire più di due casi con una catena di `if ... else if`  

### Concetto

Diagramma di flusso di `if-else`:

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart TD
    A[istruzioni precedenti] --> B{condizione}
    B -- vera --> C[istruzioni ramo vero]
    B -- falsa --> D[istruzioni ramo falso]
    C --> E[istruzioni successive]
    D --> E
```

Con il solo `if` il ramo falso è vuoto: se la condizione è falsa si passa direttamente alle istruzioni successive.

```text
SE eta >= 18 ALLORA
    SCRIVI "maggiorenne"
ALTRIMENTI
    SCRIVI "minorenne"
FINE SE
```

```java
if (eta >= 18) {
    System.out.println("maggiorenne");
} else {
    System.out.println("minorenne");
}
```

Con più di due casi si usa una **catena**: le condizioni sono controllate in ordine e viene eseguito solo il primo ramo con condizione vera.

```java
if (n > 0) {
    System.out.println("positivo");
} else if (n < 0) {
    System.out.println("negativo");
} else {
    System.out.println("zero");
}
```

### Esempio svolto

Problema: leggere un voto da 1 a 10 e stampare "insufficiente" (sotto 6), "sufficiente" (6) o "buono" (7 o più); per valori fuori dall'intervallo stampare "voto non valido".

```text
LEGGI voto
SE voto < 1 O voto > 10 ALLORA
    SCRIVI "voto non valido"
ALTRIMENTI SE voto < 6 ALLORA
    SCRIVI "insufficiente"
ALTRIMENTI SE voto == 6 ALLORA
    SCRIVI "sufficiente"
ALTRIMENTI
    SCRIVI "buono"
FINE SE
```

```java
import java.util.Scanner;

public class EsempioTappa3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int voto = sc.nextInt();
        if (voto < 1 || voto > 10) {
            System.out.println("voto non valido");
        } else if (voto < 6) {
            System.out.println("insufficiente");
        } else if (voto == 6) {
            System.out.println("sufficiente");
        } else {
            System.out.println("buono");
        }
    }
}
```

Il controllo dei valori non validi va messo per primo: altrimenti, per esempio, il voto -3 verrebbe classificato "insufficiente".

### Esercizi

In questa tappa i valori si leggono da tastiera, così il programma si può provare con valori diversi senza ricompilarlo.

#### E3.1 [B] Maggiorenne

Leggere l'età di una persona e stampare `maggiorenne` se è maggiore o uguale a 18. Per le altre età non stampare nulla.

**Soluzione** (file `E3_1.java`)

```java
import java.util.Scanner;

public class E3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eta = sc.nextInt();
        if (eta >= 18) {
            System.out.println("maggiorenne");
        }
    }
}
```

#### E3.2 [B] Minorenne

Leggere l'età e stampare `minorenne` se è minore di 18.

**Soluzione** (file `E3_2.java`)

```java
import java.util.Scanner;

public class E3_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eta = sc.nextInt();
        if (eta < 18) {
            System.out.println("minorenne");
        }
    }
}
```

#### E3.3 [B] Maggiorenne o minorenne

Leggere l'età e stampare `maggiorenne` oppure `minorenne`, usando un solo `if-else`.

```text
> 15
minorenne
```

Provare con 17, 18 e 19: il valore 18 è il caso limite.

**Soluzione** (file `E3_3.java`)

```java
import java.util.Scanner;

public class E3_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eta = sc.nextInt();
        if (eta >= 18) {
            System.out.println("maggiorenne");
        } else {
            System.out.println("minorenne");
        }
    }
}
```

#### E3.4 [B] Positivo o negativo

Leggere un intero e stampare `positivo` se è maggiore o uguale a zero, altrimenti `negativo`.

**Soluzione** (file `E3_4.java`)

```java
import java.util.Scanner;

public class E3_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n >= 0) {
            System.out.println("positivo");
        } else {
            System.out.println("negativo");
        }
    }
}
```

#### E3.5 [B] Positivo, negativo o zero

Leggere un intero e stampare `positivo`, `negativo` oppure `zero`.

**Soluzione** (file `E3_5.java`)

```java
import java.util.Scanner;

public class E3_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n > 0) {
            System.out.println("positivo");
        } else if (n < 0) {
            System.out.println("negativo");
        } else {
            System.out.println("zero");
        }
    }
}
```

#### E3.6 [B] Pari o dispari

Leggere un intero e stampare `pari` o `dispari`.

**Soluzione** (file `E3_6.java`)

```java
import java.util.Scanner;

public class E3_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n % 2 == 0) {
            System.out.println("pari");
        } else {
            System.out.println("dispari");
        }
    }
}
```

#### E3.7 [B] Il maggiore di due

Leggere due interi e stampare il maggiore; se sono uguali stampare `uguali`.

**Soluzione** (file `E3_7.java`)

```java
import java.util.Scanner;

public class E3_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a > b) {
            System.out.println(a);
        } else if (b > a) {
            System.out.println(b);
        } else {
            System.out.println("uguali");
        }
    }
}
```

#### E3.7a [B] Dentro un intervallo

Leggere un voto intero. Stampare `valido` se è compreso tra 1 e 10 (estremi inclusi), altrimenti `non valido`.

Provare con 0, 1, 10 e 11.

> **Suggerimento:** il voto deve rispettare **due** condizioni insieme: usare `&&`.

**Soluzione** (file `E3_7a.java`)

```java
import java.util.Scanner;

public class E3_7a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int voto = sc.nextInt();
        if (voto >= 1 && voto <= 10) {
            System.out.println("valido");
        } else {
            System.out.println("non valido");
        }
    }
}
```

#### E3.8 [B] Esito dell'esame

Leggere un voto universitario e stampare:

- `esame non passato` se è minore di 18  
- `sufficiente` se è da 18 a 24 (estremi inclusi)  
- `buono` se è da 25 a 27  
- `molto buono` se è da 28 a 30  
- `voto non valido` se è minore di 0 o maggiore di 30  

**Soluzione** (file `E3_8.java`)

```java
import java.util.Scanner;

public class E3_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int voto = sc.nextInt();
        if (voto < 0 || voto > 30) {
            System.out.println("voto non valido");
        } else if (voto < 18) {
            System.out.println("esame non passato");
        } else if (voto <= 24) {
            System.out.println("sufficiente");
        } else if (voto <= 27) {
            System.out.println("buono");
        } else {
            System.out.println("molto buono");
        }
    }
}
```

**Spiegazione:** Il controllo dei valori non validi è il primo. Così nei rami successivi il voto è sicuramente tra 0 e 30.

#### E3.8a [B] Leggere un carattere

Leggere un carattere. Stampare `maschio` se è `M`, `femmina` se è `F`, altrimenti `dato non valido`.

```text
> F
femmina
```

> **Suggerimento:** `char c = sc.next().charAt(0);` e poi `c == 'M'`, con gli apici singoli.

**Soluzione** (file `E3_8a.java`)

```java
import java.util.Scanner;

public class E3_8a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        if (c == 'M') {
            System.out.println("maschio");
        } else if (c == 'F') {
            System.out.println("femmina");
        } else {
            System.out.println("dato non valido");
        }
    }
}
```

#### E3.9 [B] Condizioni composte

Leggere l'età e un carattere per il sesso (`M` o `F`) e stampare:

- `ragazzo` se età <= 20 e sesso `M`  
- `ragazza` se età <= 20 e sesso `F`  
- `uomo` se età > 20 e sesso `M`  
- `donna` se età > 20 e sesso `F`  
- `dato non valido` se il carattere non è né `M` né `F`  

```text
> 16
> F
ragazza
```

> **Suggerimento:** Leggere il carattere con `char sesso = sc.next().charAt(0);` e confrontarlo con `sesso == 'M'` (apici singoli per un carattere). Una soluzione usa quattro condizioni con `&&`; un'altra usa un `if` sul sesso con dentro un `if` sull'età.

**Soluzione** (file `E3_9.java`)

```java
import java.util.Scanner;

public class E3_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eta = sc.nextInt();
        char sesso = sc.next().charAt(0);
        if (sesso == 'M') {
            if (eta <= 20) {
                System.out.println("ragazzo");
            } else {
                System.out.println("uomo");
            }
        } else if (sesso == 'F') {
            if (eta <= 20) {
                System.out.println("ragazza");
            } else {
                System.out.println("donna");
            }
        } else {
            System.out.println("dato non valido");
        }
    }
}
```

#### E3.10 [A] Il maggiore di tre

Leggere tre interi e stampare il maggiore.

**Soluzione** (file `E3_10.java`)

```java
import java.util.Scanner;

public class E3_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int massimo = a;
        if (b > massimo) {
            massimo = b;
        }
        if (c > massimo) {
            massimo = c;
        }
        System.out.println(massimo);
    }
}
```

#### E3.11 [A] Anno bisestile

Leggere un anno e stampare se è bisestile. Un anno è bisestile se è divisibile per 4 ma non per 100, oppure se è divisibile per 400 (2024 sì, 1900 no, 2000 sì).

**Soluzione** (file `E3_11.java`)

```java
import java.util.Scanner;

public class E3_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anno = sc.nextInt();
        if ((anno % 4 == 0 && anno % 100 != 0) || anno % 400 == 0) {
            System.out.println("bisestile");
        } else {
            System.out.println("non bisestile");
        }
    }
}
```

---

## Tappa 4 - Selezione multipla: switch

### Obiettivi

- scegliere tra molti casi in base al valore di una variabile  
- capire l'effetto di `break`  

### Concetto

`switch` confronta il valore di una variabile con un elenco di **valori costanti**:

```java
switch (scelta) {
    case 1:
        System.out.println("uno");
        break;
    case 2:
        System.out.println("due");
        break;
    default:
        System.out.println("altro");
}
```

- In Java funziona con `int`, `char` e `String`, non con `double` né con `boolean`.  
- Ogni `case` indica **valori singoli**: non esistono intervalli come "da 18 a 24". Per gli intervalli si usa la catena di `if ... else if` della tappa 3.  
- `break` fa uscire dallo `switch`. Senza `break` l'esecuzione **prosegue nel case successivo**.  
- `default` gestisce tutti i valori non elencati.  

In pseudo-codice:

```text
SELEZIONA scelta
    CASO 1: SCRIVI "uno"
    CASO 2: SCRIVI "due"
    ALTRIMENTI: SCRIVI "altro"
FINE SELEZIONA
```

### Esempio svolto

Problema: leggere un carattere e stampare se è una vocale minuscola.

```java
import java.util.Scanner;

public class EsempioTappa4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char c = sc.next().charAt(0);
        switch (c) {
            case 'a':
            case 'e':
            case 'i':
            case 'o':
            case 'u':
                System.out.println("vocale");
                break;
            default:
                System.out.println("non vocale");
        }
    }
}
```

I cinque `case` senza istruzioni condividono lo stesso codice. Dalla versione 14 di Java si può scrivere anche `case 'a', 'e', 'i', 'o', 'u':`.

### Esercizi

#### E4.1 [B] Premi

Leggere un numero e stampare:

- 20: `vinto il terzo premio`  
- 30: `vinto il secondo premio`  
- 40: `vinto il primo premio`  
- qualunque altro valore: `riprova, sarai piu' fortunato`  

**Soluzione** (file `E4_1.java`)

```java
import java.util.Scanner;

public class E4_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        switch (n) {
            case 20:
                System.out.println("vinto il terzo premio");
                break;
            case 30:
                System.out.println("vinto il secondo premio");
                break;
            case 40:
                System.out.println("vinto il primo premio");
                break;
            default:
                System.out.println("riprova, sarai piu' fortunato");
        }
    }
}
```

#### E4.2 [B] Giorno della settimana

Leggere un numero da 1 a 7 e stampare il nome del giorno (1 = lunedì). Per altri valori stampare `numero non valido`.

**Soluzione** (file `E4_2.java`)

```java
import java.util.Scanner;

public class E4_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int giorno = sc.nextInt();
        switch (giorno) {
            case 1:
                System.out.println("lunedi'");
                break;
            case 2:
                System.out.println("martedi'");
                break;
            case 3:
                System.out.println("mercoledi'");
                break;
            case 4:
                System.out.println("giovedi'");
                break;
            case 5:
                System.out.println("venerdi'");
                break;
            case 6:
                System.out.println("sabato");
                break;
            case 7:
                System.out.println("domenica");
                break;
            default:
                System.out.println("numero non valido");
        }
    }
}
```

#### E4.3 [B] Più valori, stesso codice

Leggere un numero da 1 a 7 e stampare `feriale` per i valori da 1 a 6 e `festivo` per 7.

**Soluzione** (file `E4_3.java`)

```java
import java.util.Scanner;

public class E4_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int giorno = sc.nextInt();
        switch (giorno) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                System.out.println("feriale");
                break;
            case 7:
                System.out.println("festivo");
                break;
            default:
                System.out.println("numero non valido");
        }
    }
}
```

**Spiegazione:** Per i numeri fuori dall'intervallo la consegna non chiede nulla; qui è stato aggiunto un messaggio.

#### E4.3a [B] Switch su un carattere

Leggere una lettera e stampare il giudizio: `A` = `ottimo`, `B` = `buono`, `C` = `sufficiente`; con altre lettere stampare `lettera non valida`.

```text
> B
buono
```

**Soluzione** (file `E4_3a.java`)

```java
import java.util.Scanner;

public class E4_3a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char lettera = sc.next().charAt(0);
        switch (lettera) {
            case 'A':
                System.out.println("ottimo");
                break;
            case 'B':
                System.out.println("buono");
                break;
            case 'C':
                System.out.println("sufficiente");
                break;
            default:
                System.out.println("lettera non valida");
        }
    }
}
```

#### E4.4 [B] Calcolatrice

Leggere due interi e un carattere operatore (`+`, `-`, `*`, `/`) e stampare il risultato. Con un operatore diverso stampare `operatore non valido`; con `/` e secondo numero 0 stampare `divisione per zero`.

```text
> 12
> 4
> *
48
```

**Soluzione** (file `E4_4.java`)

```java
import java.util.Scanner;

public class E4_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        char operatore = sc.next().charAt(0);
        switch (operatore) {
            case '+':
                System.out.println(a + b);
                break;
            case '-':
                System.out.println(a - b);
                break;
            case '*':
                System.out.println(a * b);
                break;
            case '/':
                if (b == 0) {
                    System.out.println("divisione per zero");
                } else {
                    System.out.println(a / b);
                }
                break;
            default:
                System.out.println("operatore non valido");
        }
    }
}
```

#### E4.5 [B] Effetto del break

Senza eseguirlo, scrivere su carta cosa stampa questo codice con `n = 2`. Poi eseguirlo e confrontare.

```java
switch (n) {
    case 1: System.out.print("uno ");
    case 2: System.out.print("due ");
    case 3: System.out.print("tre ");
        break;
    default: System.out.print("altro ");
}
```

**Soluzione** (file `E4_5.java`)

```java
public class E4_5 {
    public static void main(String[] args) {
        int n = 2;
        switch (n) {
            case 1: System.out.print("uno ");
            case 2: System.out.print("due ");
            case 3: System.out.print("tre ");
                break;
            default: System.out.print("altro ");
        }
        System.out.println();
    }
}
```

**Spiegazione:** Stampa `due tre `. Si entra nel `case 2`; manca il `break`, quindi si prosegue nel `case 3`, dove il `break` fa uscire.

#### E4.6 [A] Switch su una stringa

Leggere una parola tra `rosso`, `giallo`, `verde` e stampare l'azione corrispondente del semaforo (`fermati`, `rallenta`, `passa`); per altre parole stampare `colore non valido`.

**Soluzione** (file `E4_6.java`)

```java
import java.util.Scanner;

public class E4_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String colore = sc.next();
        switch (colore) {
            case "rosso":
                System.out.println("fermati");
                break;
            case "giallo":
                System.out.println("rallenta");
                break;
            case "verde":
                System.out.println("passa");
                break;
            default:
                System.out.println("colore non valido");
        }
    }
}
```

#### E4.7 [A] Confronto if e switch

Riscrivere E4.2 con una catena di `if ... else if`. Quale delle due versioni è più leggibile? Perché per E3.8 invece lo `switch` non è adatto?

**Soluzione** (file `E4_7.java`)

```java
import java.util.Scanner;

public class E4_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int giorno = sc.nextInt();
        if (giorno == 1) {
            System.out.println("lunedi'");
        } else if (giorno == 2) {
            System.out.println("martedi'");
        } else if (giorno == 3) {
            System.out.println("mercoledi'");
        } else if (giorno == 4) {
            System.out.println("giovedi'");
        } else if (giorno == 5) {
            System.out.println("venerdi'");
        } else if (giorno == 6) {
            System.out.println("sabato");
        } else if (giorno == 7) {
            System.out.println("domenica");
        } else {
            System.out.println("numero non valido");
        }
    }
}
```

**Spiegazione:** Con tanti valori singoli lo `switch` è più leggibile, perché il nome della variabile non si ripete. In E3.8 ci sono **intervalli** di valori: i `case` della forma studiata in questa tappa indicano valori singoli, quindi bisognerebbe elencarli tutti.

#### E4.8 [A] Switch con le frecce (Java 14 e successivi)

Riscrivere E4.2 con la forma `case 1 -> System.out.println("lunedi'");`. In questa forma non serve `break`: viene eseguito solo il codice dopo la freccia.

**Soluzione** (file `E4_8.java`)

```java
import java.util.Scanner;

public class E4_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int giorno = sc.nextInt();
        switch (giorno) {
            case 1 -> System.out.println("lunedi'");
            case 2 -> System.out.println("martedi'");
            case 3 -> System.out.println("mercoledi'");
            case 4 -> System.out.println("giovedi'");
            case 5 -> System.out.println("venerdi'");
            case 6 -> System.out.println("sabato");
            case 7 -> System.out.println("domenica");
            default -> System.out.println("numero non valido");
        }
    }
}
```

---

## Tappa 5 - Iterazione con while

### Obiettivi

- ripetere istruzioni finché una condizione è vera  
- usare un **contatore** e un **accumulatore**  
- individuare quando un ciclo termina  

### Concetto

Il ciclo `while` controlla la condizione **prima** di ogni ripetizione: se è falsa già all'inizio, il corpo non viene eseguito nemmeno una volta.

![Diagramma di flusso del ciclo while](./img/while_01.jpg)

![Sintassi del ciclo while](./img/while_02.jpg)

Ogni ciclo ha tre elementi; se ne manca uno il ciclo non parte o non termina:

| Elemento | Esempio |
|---|---|
| inizializzazione, prima del ciclo | `i = 0;` |
| condizione | `while (i <= 10)` |
| aggiornamento, nel corpo | `i = i + 1;` |

Due schemi ricorrenti:

- **contatore**  
  variabile che aumenta di 1 a ogni ripetizione: `conta = conta + 1;`
- **accumulatore**  
  variabile che raccoglie un risultato, per esempio una somma: `somma = somma + x;`. Va inizializzata prima del ciclo (a 0 per una somma, a 1 per un prodotto).

### Esempio svolto

Problema: stampare la somma dei numeri da 1 a 5.

```text
somma ← 0
i ← 1
MENTRE i <= 5 ESEGUI
    somma ← somma + i
    i ← i + 1
FINE MENTRE
SCRIVI somma
```

```java
public class EsempioTappa5 {
    public static void main(String[] args) {
        int somma = 0;
        int i = 1;
        while (i <= 5) {
            somma = somma + i;
            i = i + 1;
        }
        System.out.println("Somma: " + somma);
    }
}
```

Esecuzione passo per passo (**tracing**):

| Ripetizione | i all'inizio | somma alla fine |
|---|---|---|
| 1 | 1 | 1 |
| 2 | 2 | 3 |
| 3 | 3 | 6 |
| 4 | 4 | 10 |
| 5 | 5 | 15 |
| controllo finale | 6 | condizione falsa, uscita |

Costruire una tabella come questa è il modo più efficace per capire un ciclo che non funziona.

### Esercizi

#### E5.1 [B] Contare da 0 a 10

Stampare i numeri da 0 a 10 (estremi inclusi), uno per riga.

**Soluzione** (file `E5_1.java`)

```java
public class E5_1 {
    public static void main(String[] args) {
        int i = 0;
        while (i <= 10) {
            System.out.println(i);
            i = i + 1;
        }
    }
}
```

#### E5.2 [B] Contare all'indietro

Stampare i numeri da 0 a -10 (estremi inclusi): 0, -1, -2, ..., -10.

**Soluzione** (file `E5_2.java`)

```java
public class E5_2 {
    public static void main(String[] args) {
        int i = 0;
        while (i >= -10) {
            System.out.println(i);
            i = i - 1;
        }
    }
}
```

#### E5.3 [B] Numeri pari

Stampare i numeri pari da 0 a 10 (estremi inclusi).

```text
0 2 4 6 8 10
```

> **Suggerimento:** Due soluzioni possibili: aumentare la variabile di 2 a ogni ripetizione, oppure aumentarla di 1 e stampare solo quando `i % 2 == 0`. Per stampare sulla stessa riga usare `System.out.print(i + " ");`.

**Soluzione** (file `E5_3.java`)

```java
public class E5_3 {
    public static void main(String[] args) {
        int i = 0;
        while (i <= 10) {
            System.out.print(i + " ");
            i = i + 2;
        }
        System.out.println();
    }
}
```

#### E5.4 [B] Multipli di 5

Stampare i multipli di 5 minori di 30, partendo da 0.

```text
0 5 10 15 20 25
```

**Soluzione** (file `E5_4.java`)

```java
public class E5_4 {
    public static void main(String[] args) {
        int i = 0;
        while (i < 30) {
            System.out.print(i + " ");
            i = i + 5;
        }
        System.out.println();
    }
}
```

#### E5.4a [B] Somma dei primi N numeri

Leggere un intero positivo n e stampare la somma dei numeri da 1 a n. In questo esercizio c'è un **accumulatore**, ma i numeri da sommare li produce il contatore.

```text
> 4
Somma: 10
```

**Soluzione** (file `E5_4a.java`)

```java
import java.util.Scanner;

public class E5_4a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int somma = 0;
        int i = 1;
        while (i <= n) {
            somma = somma + i;
            i = i + 1;
        }
        System.out.println("Somma: " + somma);
    }
}
```

#### E5.4b [B] Ripetere fino a 0

Leggere numeri interi finché l'utente inserisce 0. Per ogni numero diverso da 0 stampare `hai scritto` seguito dal numero. Alla fine stampare `fine`.

```text
> 4
hai scritto 4
> 7
hai scritto 7
> 0
fine
```

> **Suggerimento:** leggere il primo numero **prima** del ciclo; leggere il successivo alla **fine** del corpo del ciclo.

**Soluzione** (file `E5_4b.java`)

```java
import java.util.Scanner;

public class E5_4b {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n != 0) {
            System.out.println("hai scritto " + n);
            n = sc.nextInt();
        }
        System.out.println("fine");
    }
}
```

#### E5.4c [B] Contare i numeri inseriti

Come E5.4b, ma senza stampare i singoli numeri: alla fine stampare quanti numeri sono stati inseriti, escluso lo 0.

```text
> 4
> 7
> 2
> 0
Numeri inseriti: 3
```

> **Suggerimento:** aggiungere un **contatore** che parte da 0.

**Soluzione** (file `E5_4c.java`)

```java
import java.util.Scanner;

public class E5_4c {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int conta = 0;
        int n = sc.nextInt();
        while (n != 0) {
            conta = conta + 1;
            n = sc.nextInt();
        }
        System.out.println("Numeri inseriti: " + conta);
    }
}
```

#### E5.5 [B] Somma dei numeri inseriti

Leggere numeri interi finché l'utente inserisce 0, poi stampare la somma dei numeri inseriti.

```text
> 4
> 7
> 2
> 0
Somma: 13
```

> **Suggerimento:** Leggere il primo numero prima del ciclo; nel corpo del ciclo sommare il numero e leggere il successivo. Il valore 0 che termina l'inserimento si chiama **sentinella**.

**Soluzione** (file `E5_5.java`)

```java
import java.util.Scanner;

public class E5_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int somma = 0;
        int n = sc.nextInt();
        while (n != 0) {
            somma = somma + n;
            n = sc.nextInt();
        }
        System.out.println("Somma: " + somma);
    }
}
```

#### E5.6 [B] Moltiplicazione con le somme

Leggere due interi non negativi `m` e `n` e calcolare `m * n` sommando `n` volte `m`, senza usare l'operatore `*`.

```text
> 4
> 3
4 * 3 = 12
```

**Soluzione** (file `E5_6.java`)

```java
import java.util.Scanner;

public class E5_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int risultato = 0;
        int i = 0;
        while (i < n) {
            risultato = risultato + m;
            i = i + 1;
        }
        System.out.println(m + " * " + n + " = " + risultato);
    }
}
```

#### E5.7 [A] Divisione con le sottrazioni

Leggere due interi positivi `a` e `b` e calcolare quoziente e resto della divisione intera sottraendo `b` da `a` finché è possibile, senza usare `/` e `%`.

```text
> 17
> 5
Quoziente: 3, resto: 2
```

> **Suggerimento:** Il quoziente è il numero di sottrazioni eseguite (un contatore); il resto è il valore rimasto in `a` alla fine.

**Soluzione** (file `E5_7.java`)

```java
import java.util.Scanner;

public class E5_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int quoziente = 0;
        while (a >= b) {
            a = a - b;
            quoziente = quoziente + 1;
        }
        System.out.println("Quoziente: " + quoziente + ", resto: " + a);
    }
}
```

#### E5.7a [B] Le cifre una alla volta

Leggere un intero positivo e stampare le sue cifre, una per riga, partendo dall'ultima.

```text
> 472
2
7
4
```

> **Suggerimento:** ripetere finché il numero è maggiore di 0 i due passi di E2.4a.

**Soluzione** (file `E5_7a.java`)

```java
import java.util.Scanner;

public class E5_7a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while (n > 0) {
            System.out.println(n % 10);
            n = n / 10;
        }
    }
}
```

#### E5.8 [A] Conteggio delle cifre

Leggere un intero positivo e stampare quante cifre ha.

**Soluzione** (file `E5_8.java`)

```java
import java.util.Scanner;

public class E5_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cifre = 0;
        while (n > 0) {
            cifre = cifre + 1;
            n = n / 10;
        }
        System.out.println("Cifre: " + cifre);
    }
}
```

---

## Tappa 6 - Iterazione con do-while

### Obiettivi

- ripetere istruzioni almeno una volta  
- usare il ciclo per controllare i dati inseriti dall'utente  

### Concetto

Il ciclo `do-while` controlla la condizione **dopo** ogni ripetizione: il corpo viene eseguito **almeno una volta**. È lo schema naturale quando bisogna prima chiedere un dato e poi decidere se ripetere.

![Diagramma di flusso del ciclo do-while](./img/do_while_01.jpg)

![Sintassi del ciclo do-while](./img/do_while_02.jpg)

Attenzione al punto e virgola dopo `while (condizione)`: nel `do-while` è obbligatorio.

### Esempio svolto

Problema: chiedere un numero da 1 a 10, ripetendo la richiesta finché il valore non è valido.

```text
ESEGUI
    SCRIVI "Numero da 1 a 10: "
    LEGGI n
MENTRE n < 1 O n > 10
SCRIVI "Hai scelto ", n
```

```java
import java.util.Scanner;

public class EsempioTappa6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Numero da 1 a 10: ");
            n = sc.nextInt();
        } while (n < 1 || n > 10);
        System.out.println("Hai scelto " + n);
    }
}
```

```text
Numero da 1 a 10: 
> 15
Numero da 1 a 10: 
> 0
Numero da 1 a 10: 
> 7
Hai scelto 7
```

La condizione descrive quando **ripetere**, cioè quando il dato è sbagliato. La variabile `n` è dichiarata prima del `do`, perché una variabile dichiarata dentro le graffe non è visibile nella condizione.

### Esercizi

#### E6.1 [B] Numero positivo

Chiedere un intero positivo, ripetendo la richiesta finché il valore inserito è minore o uguale a zero. Alla fine stamparlo.

**Soluzione** (file `E6_1.java`)

```java
import java.util.Scanner;

public class E6_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Inserisci un intero positivo: ");
            n = sc.nextInt();
        } while (n <= 0);
        System.out.println(n);
    }
}
```

#### E6.2 [B] Indovinello semplice

Il numero segreto è 10. Chiedere un numero con il messaggio `Inserisci un numero per indovinare: ` e ripetere la richiesta finché l'utente non inserisce 10; a quel punto stampare `Hai indovinato` e terminare.

**Soluzione** (file `E6_2.java`)

```java
import java.util.Scanner;

public class E6_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.print("Inserisci un numero per indovinare: ");
            n = sc.nextInt();
        } while (n != 10);
        System.out.println("Hai indovinato");
    }
}
```

#### E6.3 [B] Indovinello con messaggi

Come E6.2, ma dopo ogni tentativo sbagliato stampare `Non hai indovinato`.

```text
Inserisci un numero per indovinare: 
> 4
Non hai indovinato
Inserisci un numero per indovinare: 
> 10
Hai indovinato
```

**Soluzione** (file `E6_3.java`)

```java
import java.util.Scanner;

public class E6_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Inserisci un numero per indovinare: ");
            n = sc.nextInt();
            if (n != 10) {
                System.out.println("Non hai indovinato");
            }
        } while (n != 10);
        System.out.println("Hai indovinato");
    }
}
```

#### E6.4 [A] Indovinello con aiuto e tentativi

Come E6.3, ma dopo ogni tentativo sbagliato stampare `troppo alto` o `troppo basso`; alla fine stampare il numero di tentativi.

**Soluzione** (file `E6_4.java`)

```java
import java.util.Scanner;

public class E6_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int segreto = 10;
        int tentativi = 0;
        int n;
        do {
            System.out.println("Inserisci un numero per indovinare: ");
            n = sc.nextInt();
            tentativi++;
            if (n > segreto) {
                System.out.println("troppo alto");
            } else if (n < segreto) {
                System.out.println("troppo basso");
            }
        } while (n != segreto);
        System.out.println("Hai indovinato. Tentativi: " + tentativi);
    }
}
```

#### E6.5 [A] Menu ripetuto

Mostrare un menu con le voci `1. Saluta`, `2. Stampa la data di oggi (scritta nel codice)`, `0. Esci`; eseguire la voce scelta e ripresentare il menu finché l'utente non sceglie 0. Usare `do-while` per la ripetizione e `switch` per la scelta.

**Soluzione** (file `E6_5.java`)

```java
import java.util.Scanner;

public class E6_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int scelta;
        do {
            System.out.println("1. Saluta");
            System.out.println("2. Stampa la data di oggi");
            System.out.println("0. Esci");
            scelta = sc.nextInt();
            switch (scelta) {
                case 1:
                    System.out.println("Ciao!");
                    break;
                case 2:
                    System.out.println("15/4/2027");
                    break;
                case 0:
                    System.out.println("Arrivederci");
                    break;
                default:
                    System.out.println("scelta non valida");
            }
        } while (scelta != 0);
    }
}
```

---

## Tappa 7 - Iterazione con for

### Obiettivi

- ripetere istruzioni un numero di volte noto  
- scegliere tra `while`, `do-while` e `for`  

### Concetto

Il `for` raccoglie in una sola riga i tre elementi del ciclo:

```java
for (int i = 0; i <= 10; i++) {
    System.out.println(i);
}
```

| Parte | Esempio | Quando viene eseguita |
|---|---|---|
| inizializzazione | `int i = 0` | una volta, all'inizio |
| condizione | `i <= 10` | prima di ogni ripetizione |
| aggiornamento | `i++` | dopo ogni ripetizione |

`i++` equivale a `i = i + 1`; `i += 2` equivale a `i = i + 2`.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart TD
    A[inizializzazione] --> B{condizione}
    B -- vera --> C[corpo del ciclo]
    C --> D[aggiornamento]
    D --> B
    B -- falsa --> E[istruzioni successive]
```

Il `for` è un `while` con i tre elementi scritti nello stesso punto: i due cicli seguenti sono equivalenti.

```java
int i = 0;
while (i < n) {
    // corpo
    i++;
}

for (int j = 0; j < n; j++) {
    // corpo
}
```

Scelta del ciclo:

| Situazione | Ciclo |
|---|---|
| numero di ripetizioni noto prima di iniziare | `for` |
| ripetizione finché vale una condizione, anche zero volte | `while` |
| almeno una ripetizione, per esempio chiedere un dato | `do-while` |

### Esempio svolto

Problema: stampare la tabellina di un numero letto da tastiera.

```text
LEGGI n
PER i DA 1 A 10
    SCRIVI n, " x ", i, " = ", n * i
FINE PER
```

```java
import java.util.Scanner;

public class EsempioTappa7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }
    }
}
```

### Esercizi

Negli esercizi di questa tappa usare una costante con nome invece di scrivere il numero direttamente nel codice:

```java
final int N = 10;
```

`final` indica che il valore non può più essere modificato. Così, per cambiare il limite, basta modificare una sola riga.

#### E7.1 [B] Contare da 0 a N

Stampare i numeri da 0 a N (estremi inclusi).

**Soluzione** (file `E7_1.java`)

```java
public class E7_1 {
    public static void main(String[] args) {
        final int N = 10;
        for (int i = 0; i <= N; i++) {
            System.out.println(i);
        }
    }
}
```

#### E7.2 [B] Pari con passo 2

Stampare i numeri pari da 0 a N usando `i += 2` come aggiornamento.

**Soluzione** (file `E7_2.java`)

```java
public class E7_2 {
    public static void main(String[] args) {
        final int N = 10;
        for (int i = 0; i <= N; i += 2) {
            System.out.println(i);
        }
    }
}
```

#### E7.3 [B] Multipli di 5 con passo 5

Stampare i multipli di 5 da 0 a N usando `i += 5`.

**Soluzione** (file `E7_3.java`)

```java
public class E7_3 {
    public static void main(String[] args) {
        final int N = 30;
        for (int i = 0; i <= N; i += 5) {
            System.out.println(i);
        }
    }
}
```

#### E7.4 [B] Pari con if

Stampare i numeri pari da 0 a N aumentando `i` di 1 e controllando con un `if` nel corpo del ciclo se il numero è pari.

**Soluzione** (file `E7_4.java`)

```java
public class E7_4 {
    public static void main(String[] args) {
        final int N = 10;
        for (int i = 0; i <= N; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}
```

#### E7.5 [B] Multipli di 5 con if

Come E7.4, per i multipli di 5.

**Soluzione** (file `E7_5.java`)

```java
public class E7_5 {
    public static void main(String[] args) {
        final int N = 30;
        for (int i = 0; i <= N; i++) {
            if (i % 5 == 0) {
                System.out.println(i);
            }
        }
    }
}
```

#### E7.6 [B] Conto alla rovescia

Stampare i numeri da N-1 a 0.

```text
9 8 7 6 5 4 3 2 1 0
```

**Soluzione** (file `E7_6.java`)

```java
public class E7_6 {
    public static void main(String[] args) {
        final int N = 10;
        for (int i = N - 1; i >= 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
```

#### E7.7 [B] Dispari all'indietro

Stampare i numeri dispari da N-1 a 0 usando `i -= 2`.

**Soluzione** (file `E7_7.java`)

```java
public class E7_7 {
    public static void main(String[] args) {
        final int N = 10;
        int primo = N - 1;
        if (primo % 2 == 0) {
            primo = primo - 1;
        }
        for (int i = primo; i > 0; i -= 2) {
            System.out.println(i);
        }
    }
}
```

**Spiegazione:** Il primo valore è il più grande dispari minore di N.

#### E7.7a [B] Somma con il for

Leggere un intero positivo n e calcolare la somma dei numeri da 1 a n con un ciclo `for`.

```text
> 4
Somma: 10
```

**Soluzione** (file `E7_7a.java`)

```java
import java.util.Scanner;

public class E7_7a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int somma = 0;
        for (int i = 1; i <= n; i++) {
            somma += i;
        }
        System.out.println("Somma: " + somma);
    }
}
```

#### E7.8 [B] Moltiplicazione con le somme

Riscrivere E5.6 con un ciclo `for`. Quale delle due versioni è più naturale, e perché?

**Soluzione** (file `E7_8.java`)

```java
import java.util.Scanner;

public class E7_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();
        int risultato = 0;
        for (int i = 0; i < n; i++) {
            risultato += m;
        }
        System.out.println(m + " * " + n + " = " + risultato);
    }
}
```

**Spiegazione:** Il `for` è più naturale: il numero di ripetizioni (n) è noto prima di iniziare.

#### E7.9 [B] Potenza

Leggere base e esponente (intero non negativo) e calcolare la potenza con un ciclo `for`, senza usare `Math.pow`.

```text
> 2
> 5
2^5 = 32
```

> **Suggerimento:** È un accumulatore per il prodotto: va inizializzato a 1. Con esponente 0 il ciclo non si esegue e il risultato è correttamente 1.

**Soluzione** (file `E7_9.java`)

```java
import java.util.Scanner;

public class E7_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int esponente = sc.nextInt();
        int potenza = 1;
        for (int i = 0; i < esponente; i++) {
            potenza = potenza * base;
        }
        System.out.println(base + "^" + esponente + " = " + potenza);
    }
}
```

#### E7.10 [A] Fattoriale

Leggere un intero n da 0 a 20 e calcolare n! = 1 * 2 * ... * n (0! vale 1). Usare una variabile di tipo `long`: con `int` il risultato è sbagliato già per 13!.

**Soluzione** (file `E7_10.java`)

```java
import java.util.Scanner;

public class E7_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n < 0 || n > 20) {
            System.out.println("valore non valido");
        } else {
            long fattoriale = 1;
            for (int i = 2; i <= n; i++) {
                fattoriale *= i;
            }
            System.out.println(n + "! = " + fattoriale);
        }
    }
}
```

#### E7.11 [A] for senza condizione e break

Completare il codice in modo che il ciclo termini dopo 10 ripetizioni, usando l'istruzione `break` (che esce immediatamente dal ciclo).

```java
int i = 0;
for ( ; ; ) {
    System.out.println(i + " questo ciclo non termina da solo");
    // aggiungere qui il codice per uscire dopo 10 ripetizioni
}
```

**Soluzione** (file `E7_11.java`)

```java
public class E7_11 {
    public static void main(String[] args) {
        int i = 0;
        for ( ; ; ) {
            System.out.println(i + " questo ciclo non termina da solo");
            i++;
            if (i == 10) {
                break;
            }
        }
    }
}
```

---

## Tappa 8 - Cicli annidati

### Obiettivi

- usare un ciclo dentro un altro ciclo  
- prevedere quante volte viene eseguito il ciclo interno  

### Concetto

Quando un ciclo è dentro un altro, per **ogni** ripetizione del ciclo esterno il ciclo interno viene eseguito **completamente**. Lo schema tipico è quello delle righe e colonne:

```java
for (int riga = 1; riga <= 3; riga++) {
    for (int col = 1; col <= 4; col++) {
        System.out.print("* ");
    }
    System.out.println();   // a capo alla fine di ogni riga
}
```

```text
* * * * 
* * * * 
* * * * 
```

Il ciclo interno viene eseguito 3 x 4 = 12 volte in totale. Le due variabili devono avere nomi diversi.

### Esercizi

#### E8.0 [B] Una riga di asterischi

Leggere un numero n e stampare **una sola riga** con n asterischi separati da spazi. Serve un solo ciclo.

```text
> 4
* * * * 
```

**Soluzione** (file `E8_0.java`)

```java
import java.util.Scanner;

public class E8_0 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("* ");
        }
        System.out.println();
    }
}
```

#### E8.1 [B] Rettangolo

Leggere numero di righe e di colonne e stampare un rettangolo di asterischi.

**Soluzione** (file `E8_1.java`)

```java
import java.util.Scanner;

public class E8_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int righe = sc.nextInt();
        int colonne = sc.nextInt();
        for (int r = 1; r <= righe; r++) {
            for (int c = 1; c <= colonne; c++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

#### E8.1a [B] Righe di numeri

Leggere un numero n e stampare n righe. Ogni riga contiene i numeri 1, 2, 3.

```text
> 2
1 2 3 
1 2 3 
```

> **Suggerimento:** il ciclo esterno conta le righe; il ciclo interno stampa i numeri; dopo il ciclo interno si va a capo.

**Soluzione** (file `E8_1a.java`)

```java
import java.util.Scanner;

public class E8_1a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int r = 1; r <= n; r++) {
            for (int c = 1; c <= 3; c++) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
```

#### E8.2 [B] Triangolo

Leggere un numero n e stampare un triangolo di n righe: la riga 1 ha un asterisco, la riga 2 ne ha due, e così via.

```text
> 4
* 
* * 
* * * 
* * * * 
```

> **Suggerimento:** Il ciclo interno non ha un limite fisso: il suo limite è il numero della riga corrente.

**Soluzione** (file `E8_2.java`)

```java
import java.util.Scanner;

public class E8_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int riga = 1; riga <= n; riga++) {
            for (int col = 1; col <= riga; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

#### E8.3 [B] Tavola pitagorica

Stampare la tavola pitagorica da 1 a 10.

**Soluzione** (file `E8_3.java`)

```java
public class E8_3 {
    public static void main(String[] args) {
        for (int r = 1; r <= 10; r++) {
            for (int c = 1; c <= 10; c++) {
                System.out.print(r * c + "\t");
            }
            System.out.println();
        }
    }
}
```

**Spiegazione:** Il carattere `\t` è una tabulazione: serve ad allineare le colonne.

#### E8.4 [A] Triangolo rovesciato

Come E8.2, ma con la riga più lunga in alto.

**Soluzione** (file `E8_4.java`)

```java
import java.util.Scanner;

public class E8_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int riga = n; riga >= 1; riga--) {
            for (int col = 1; col <= riga; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
```

---

## Tappa 9 - Verifica sulle strutture di controllo

### Obiettivi

- usare insieme selezione e cicli  
- controllare di avere capito le tappe da 1 a 8  

### Esercizi

#### E9.1 [B] Esercizio riassuntivo

Scrivere un programma che:

- chieda all'utente un intero positivo, ripetendo la richiesta finché il valore non è positivo (`do-while`)  
- stampi tutti i numeri da 1 fino al numero inserito (`while` o `for`)  
- accanto a ogni numero scriva `pari` o `dispari` (`if`)  

```text
Inserisci un intero positivo: 
> -2
Inserisci un intero positivo: 
> 4
1 dispari
2 pari
3 dispari
4 pari
```

**Soluzione** (file `E9_1.java`)

```java
import java.util.Scanner;

public class E9_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        do {
            System.out.println("Inserisci un intero positivo: ");
            n = sc.nextInt();
        } while (n <= 0);
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " pari");
            } else {
                System.out.println(i + " dispari");
            }
        }
    }
}
```

#### E9.1a [B] Quanti e quanto

Leggere numeri interi finché l'utente inserisce 0. Stampare quanti numeri sono stati inseriti e la loro somma, escluso lo 0.

```text
> 5
> -2
> 7
> 0
Quanti: 3
Somma: 10
```

**Soluzione** (file `E9_1a.java`)

```java
import java.util.Scanner;

public class E9_1a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quanti = 0;
        int somma = 0;
        int n = sc.nextInt();
        while (n != 0) {
            quanti++;
            somma += n;
            n = sc.nextInt();
        }
        System.out.println("Quanti: " + quanti);
        System.out.println("Somma: " + somma);
    }
}
```

#### E9.2 [A] Statistiche

Leggere numeri interi finché l'utente inserisce 0 e stampare: quanti numeri sono stati inseriti (escluso lo 0), la somma, il massimo, quanti sono pari.

**Soluzione** (file `E9_2.java`)

```java
import java.util.Scanner;

public class E9_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int quanti = 0;
        int somma = 0;
        int pari = 0;
        int massimo = 0;
        int n = sc.nextInt();
        while (n != 0) {
            if (quanti == 0 || n > massimo) {
                massimo = n;
            }
            quanti++;
            somma += n;
            if (n % 2 == 0) {
                pari++;
            }
            n = sc.nextInt();
        }
        System.out.println("Quanti: " + quanti);
        System.out.println("Somma: " + somma);
        if (quanti > 0) {
            System.out.println("Massimo: " + massimo);
        }
        System.out.println("Pari: " + pari);
    }
}
```

**Spiegazione:** Il massimo parte dal primo numero inserito: così funziona anche con soli numeri negativi.

---

## Tappa 10 - Metodi statici (funzioni)

### Obiettivi

- scrivere e chiamare un metodo  
- passare parametri e restituire un valore  
- distinguere un metodo che restituisce un valore da uno che stampa  

### Concetto

In Java le funzioni si chiamano **metodi** e stanno sempre dentro una classe. Per ora si scrivono come metodi `static`, nella stessa classe del `main`.

Un metodo è un blocco di istruzioni con un nome, che si può eseguire (chiamare) più volte. Serve a dividere un problema in parti più piccole e a non ripetere codice.

```java
static int quadrato(int x) {    // tipo restituito, nome, parametri
    return x * x;               // valore restituito
}
```

- **Parametri**: i dati che il metodo riceve, tra parentesi. Un metodo può non averne: `()`.  
- **Valore restituito**: il risultato, indicato con `return`. Se il metodo non restituisce nulla il tipo è `void`.  
- **Chiamata**: `int r = quadrato(5);` esegue il metodo con `x` uguale a 5 e mette 25 in `r`.  

Restituire un valore e stamparlo sono cose diverse: un metodo che restituisce un valore non stampa nulla; è chi lo chiama a decidere cosa fare del risultato.

```text
FUNZIONE quadrato(x)
    RESTITUISCI x * x
FINE FUNZIONE
```

Tutti gli esercizi di questa tappa richiedono un programma completo, con un `main` che chiama il metodo e stampa il risultato.

### Esempio svolto

Problema: metodo che riceve due interi e restituisce il maggiore.

```java
import java.util.Scanner;

public class Maggiore {

    static int maggiore(int a, int b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int y = sc.nextInt();
        System.out.println("Il maggiore e' " + maggiore(x, y));
        System.out.println("Prova: " + maggiore(3, 8) + " " + maggiore(8, 3));
    }
}
```

Il `main` contiene anche una riga di prova con valori fissi: è un modo semplice per verificare il metodo. In Java l'ordine dei metodi nella classe non conta: `maggiore` potrebbe stare anche dopo il `main`.

### Esercizi

#### E10.1 [B] Metodo senza parametri

Scrivere un metodo `saluta()` che non riceve parametri, non restituisce valori (`void`) e stampa `Hello world`. Chiamarlo tre volte dal `main`.

**Soluzione** (file `E10_1.java`)

```java
public class E10_1 {
    static void saluta() {
        System.out.println("Hello world");
    }

    public static void main(String[] args) {
        saluta();
        saluta();
        saluta();
    }
}
```

#### E10.1a [B] Metodo con un parametro

Scrivere un metodo `static void saluta(String nome)` che stampa `Ciao ` seguito dal nome. Chiamarlo dal `main` con due nomi diversi.

```text
Ciao Anna
Ciao Luca
```

**Soluzione** (file `E10_1a.java`)

```java
public class E10_1a {
    static void saluta(String nome) {
        System.out.println("Ciao " + nome);
    }

    public static void main(String[] args) {
        saluta("Anna");
        saluta("Luca");
    }
}
```

#### E10.2 [B] Successivo

Scrivere un metodo che riceve un intero e restituisce il valore aumentato di 1.

**Soluzione** (file `E10_2.java`)

```java
public class E10_2 {
    static int successivo(int n) {
        return n + 1;
    }

    public static void main(String[] args) {
        System.out.println(successivo(5));
    }
}
```

#### E10.3 [B] Calcolo

Scrivere un metodo che riceve un intero, gli aggiunge 10 e restituisce il risultato moltiplicato per 2. Con 5 deve restituire 30.

**Soluzione** (file `E10_3.java`)

```java
public class E10_3 {
    static int calcolo(int n) {
        return (n + 10) * 2;
    }

    public static void main(String[] args) {
        System.out.println(calcolo(5));
    }
}
```

#### E10.4 [B] Non negativo

Scrivere un metodo che riceve un intero e restituisce un `boolean`: `true` se l'intero è maggiore o uguale a zero, `false` se è negativo.

**Soluzione** (file `E10_4.java`)

```java
public class E10_4 {
    static boolean nonNegativo(int n) {
        return n >= 0;
    }

    public static void main(String[] args) {
        System.out.println(nonNegativo(0));
        System.out.println(nonNegativo(-3));
    }
}
```

#### E10.5 [B] Pari

Scrivere un metodo `pari(n)` che restituisce `true` se n è pari. Usarlo nel `main` per stampare i numeri pari da 1 a 20.

**Soluzione** (file `E10_5.java`)

```java
public class E10_5 {
    static boolean pari(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 20; i++) {
            if (pari(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
```

#### E10.6 [B] Due parametri

Scrivere un metodo che riceve due interi e restituisce il primo moltiplicato per 2 più il secondo moltiplicato per 3. Con 4 e 5 deve restituire 23.

**Soluzione** (file `E10_6.java`)

```java
public class E10_6 {
    static int combina(int a, int b) {
        return a * 2 + b * 3;
    }

    public static void main(String[] args) {
        System.out.println(combina(4, 5));
    }
}
```

#### E10.7 [B] Minore di due

Scrivere un metodo che riceve due numeri `double` e restituisce il minore.

**Soluzione** (file `E10_7.java`)

```java
public class E10_7 {
    static double minore(double a, double b) {
        if (a < b) {
            return a;
        }
        return b;
    }

    public static void main(String[] args) {
        System.out.println(minore(3.5, 2.0));
    }
}
```

#### E10.8 [B] Maggiore di tre

Scrivere un metodo che riceve tre numeri `double` e restituisce il maggiore.

> **Suggerimento:** Si può usare al suo interno un metodo "maggiore di due" già scritto.

**Soluzione** (file `E10_8.java`)

```java
public class E10_8 {
    static double maggioreDiDue(double a, double b) {
        if (a > b) {
            return a;
        }
        return b;
    }

    static double maggioreDiTre(double a, double b, double c) {
        return maggioreDiDue(maggioreDiDue(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println(maggioreDiTre(3.0, 9.5, 4.0));
    }
}
```

#### E10.9 [B] Potenza come metodo

Trasformare E7.9 in un metodo `potenza(base, esponente)` e usarlo per stampare le potenze di 2 da 2^0 a 2^10.

**Soluzione** (file `E10_9.java`)

```java
public class E10_9 {
    static int potenza(int base, int esponente) {
        int risultato = 1;
        for (int i = 0; i < esponente; i++) {
            risultato *= base;
        }
        return risultato;
    }

    public static void main(String[] args) {
        for (int e = 0; e <= 10; e++) {
            System.out.println("2^" + e + " = " + potenza(2, e));
        }
    }
}
```

#### E10.10 [A] Aggiungere testo a una stringa

Scrivere un metodo che riceve una `String` e restituisce una stringa formata dai caratteri del parametro seguiti da `xxx`. Con `"hello"` deve restituire `"helloxxx"`.

**Soluzione** (file `E10_10.java`)

```java
public class E10_10 {
    static String aggiungi(String testo) {
        return testo + "xxx";
    }

    public static void main(String[] args) {
        System.out.println(aggiungi("hello"));
    }
}
```

#### E10.10a [A] Contare i divisori

Scrivere un metodo `static int contaDivisori(int n)` che restituisce quanti numeri tra 1 e n dividono n. Per esempio 6 ha 4 divisori: 1, 2, 3 e 6. Provare con 6 e con 7.

> **Suggerimento:** un contatore e un ciclo; `i` divide `n` se `n % i == 0`.

**Soluzione** (file `E10_10a.java`)

```java
public class E10_10a {
    static int contaDivisori(int n) {
        int conta = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                conta++;
            }
        }
        return conta;
    }

    public static void main(String[] args) {
        System.out.println(contaDivisori(6));
        System.out.println(contaDivisori(7));
    }
}
```

#### E10.11 [A] Numero primo

Scrivere un metodo `primo(n)` che restituisce `true` se n è un numero primo (divisibile solo per 1 e per sé stesso). Usarlo per stampare i numeri primi minori di 50.

**Soluzione** (file `E10_11.java`)

```java
public class E10_11 {
    static boolean primo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        for (int i = 2; i < 50; i++) {
            if (primo(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
```

---

## Tappa 11 - Array

### Obiettivi

- creare un array e accedere ai suoi elementi tramite l'indice  
- scorrere un array con un ciclo  
- applicare gli schemi ricorrenti: somma, conteggio, massimo, ricerca  

### Concetto

Un **array** (vettore) è una sequenza di variabili dello stesso tipo, con un solo nome, numerate da un **indice** che parte da 0.

```java
final int DIM = 5;
int[] v = new int[DIM];          // 5 interi, tutti inizialmente 0
int[] w = {7, 3, 5, 2, 4};       // creazione con valori iniziali
```

| Indice | 0 | 1 | 2 | 3 | 4 |
|---|---|---|---|---|---|
| Valore di w | 7 | 3 | 5 | 2 | 4 |

- `w[0]` è il primo elemento; `w.length` è il numero di elementi; `w[w.length - 1]` è l'ultimo.  
- Usare un indice fuori dall'intervallo (per esempio `w[5]`) interrompe il programma con `ArrayIndexOutOfBoundsException`.  
- Per scorrere tutti gli elementi si usa un `for` con l'indice da 0 a `length - 1`:  

```java
for (int i = 0; i < w.length; i++) {
    System.out.println("w[" + i + "] = " + w[i]);
}
```

**Popolare** un array significa assegnare un valore a tutti i suoi elementi: con valori iniziali `{...}` come sopra, oppure leggendoli da tastiera.

### Esempio svolto

Problema: leggere 5 numeri e stampare il massimo.

```text
PER i DA 0 A DIM-1
    LEGGI v[i]
FINE PER
massimo ← v[0]
PER i DA 1 A DIM-1
    SE v[i] > massimo ALLORA
        massimo ← v[i]
    FINE SE
FINE PER
SCRIVI massimo
```

```java
import java.util.Scanner;

public class EsempioTappa11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int DIM = 5;
        int[] v = new int[DIM];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        int massimo = v[0];
        for (int i = 1; i < v.length; i++) {
            if (v[i] > massimo) {
                massimo = v[i];
            }
        }
        System.out.println("Massimo: " + massimo);
    }
}
```

`massimo` parte dal primo elemento e non da 0: se tutti i valori fossero negativi, partire da 0 darebbe un risultato sbagliato.

### Esercizi

Dove non indicato diversamente, usare un array di 5 interi.

#### E11.0 [B] Un array già pronto

Creare l'array `int[] v = {7, 3, 5};`. Stampare il primo elemento, l'ultimo e poi tutti gli elementi con un ciclo `for`.

```text
Primo: 7
Ultimo: 5
7
3
5
```

**Soluzione** (file `E11_0.java`)

```java
public class E11_0 {
    public static void main(String[] args) {
        int[] v = {7, 3, 5};
        System.out.println("Primo: " + v[0]);
        System.out.println("Ultimo: " + v[v.length - 1]);
        for (int i = 0; i < v.length; i++) {
            System.out.println(v[i]);
        }
    }
}
```

#### E11.1 [B] Inserire e stampare

Leggere 5 numeri da tastiera, assegnarli agli elementi dell'array e stamparli con il loro indice.

```text
v[0] = 7
v[1] = 3
...
```

**Soluzione** (file `E11_1.java`)

```java
import java.util.Scanner;

public class E11_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        for (int i = 0; i < v.length; i++) {
            System.out.println("v[" + i + "] = " + v[i]);
        }
    }
}
```

#### E11.2 [B] Somma

Popolare l'array e stampare la somma degli elementi.

**Soluzione** (file `E11_2.java`)

```java
import java.util.Scanner;

public class E11_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        int somma = 0;
        for (int i = 0; i < v.length; i++) {
            somma += v[i];
        }
        System.out.println("Somma: " + somma);
    }
}
```

#### E11.3 [B] Media

Popolare l'array e stampare la media degli elementi, con la virgola.

**Soluzione** (file `E11_3.java`)

```java
import java.util.Scanner;

public class E11_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        int somma = 0;
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
            somma += v[i];
        }
        System.out.println("Media: " + (double) somma / v.length);
    }
}
```

#### E11.4 [B] Ricerca

Popolare l'array, leggere un numero da cercare e stampare `presente` o `non presente`.

**Soluzione** (file `E11_4.java`)

```java
import java.util.Scanner;

public class E11_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        int cercato = sc.nextInt();
        boolean trovato = false;
        for (int i = 0; i < v.length; i++) {
            if (v[i] == cercato) {
                trovato = true;
            }
        }
        if (trovato) {
            System.out.println("presente");
        } else {
            System.out.println("non presente");
        }
    }
}
```

#### E11.5 [B] Conteggio dei pari

Popolare un array di 6 interi e stampare quanti elementi sono pari.

**Soluzione** (file `E11_5.java`)

```java
import java.util.Scanner;

public class E11_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[6];
        int pari = 0;
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
            if (v[i] % 2 == 0) {
                pari++;
            }
        }
        System.out.println("Pari: " + pari);
    }
}
```

#### E11.6 [B] Positivi e negativi

Popolare un array di 6 interi e stampare quanti elementi sono positivi e quanti negativi (lo zero non si conta).

**Soluzione** (file `E11_6.java`)

```java
import java.util.Scanner;

public class E11_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[6];
        int positivi = 0;
        int negativi = 0;
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
            if (v[i] > 0) {
                positivi++;
            } else if (v[i] < 0) {
                negativi++;
            }
        }
        System.out.println("Positivi: " + positivi);
        System.out.println("Negativi: " + negativi);
    }
}
```

#### E11.7 [B] Massimo e minimo

Popolare l'array e stampare il massimo, il minimo e la differenza tra massimo e minimo.

```text
Valori: 7 3 5 2 4
Massimo: 7, minimo: 2, differenza: 5
```

**Soluzione** (file `E11_7.java`)

```java
public class E11_7 {
    public static void main(String[] args) {
        int[] v = {7, 3, 5, 2, 4};
        int massimo = v[0];
        int minimo = v[0];
        System.out.print("Valori: ");
        for (int i = 0; i < v.length; i++) {
            System.out.print(v[i] + " ");
            if (v[i] > massimo) {
                massimo = v[i];
            }
            if (v[i] < minimo) {
                minimo = v[i];
            }
        }
        System.out.println();
        System.out.println("Massimo: " + massimo + ", minimo: " + minimo + ", differenza: " + (massimo - minimo));
    }
}
```

**Spiegazione:** Qui i valori sono scritti nel codice per mostrare lo stesso risultato dell'esempio. Per leggerli da tastiera si usa il ciclo di E11.1.

#### E11.8 [B] Al contrario

Popolare l'array e stampare gli elementi con il loro indice, dall'ultimo al primo.

**Soluzione** (file `E11_8.java`)

```java
import java.util.Scanner;

public class E11_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        for (int i = v.length - 1; i >= 0; i--) {
            System.out.println("v[" + i + "] = " + v[i]);
        }
    }
}
```

#### E11.8a [B] Copia di un array

Creare due array di 5 elementi. Il primo contiene `7 3 5 2 4`. Copiare gli elementi nel secondo **nello stesso ordine**, con un ciclo, e stampare il secondo su una riga.

```text
7 3 5 2 4 
```

> **Suggerimento:** in ogni ripetizione: `copia[i] = v[i];`. Scrivere `copia = v;` **non** copia gli elementi.

**Soluzione** (file `E11_8a.java`)

```java
public class E11_8a {
    public static void main(String[] args) {
        int[] v = {7, 3, 5, 2, 4};
        int[] copia = new int[v.length];
        for (int i = 0; i < v.length; i++) {
            copia[i] = v[i];
        }
        for (int i = 0; i < copia.length; i++) {
            System.out.print(copia[i] + " ");
        }
        System.out.println();
    }
}
```

#### E11.9 [B] Copia rovesciata

Creare due array di 5 elementi e popolare il primo. Copiare nel secondo gli elementi del primo in ordine inverso, poi stampare il secondo. Se il primo contiene `7 3 5 2 4`, il secondo deve contenere `4 2 5 3 7`.

**Soluzione** (file `E11_9.java`)

```java
import java.util.Scanner;

public class E11_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        int[] rovesciato = new int[v.length];
        for (int i = 0; i < v.length; i++) {
            rovesciato[i] = v[v.length - 1 - i];
        }
        for (int i = 0; i < rovesciato.length; i++) {
            System.out.print(rovesciato[i] + " ");
        }
        System.out.println();
    }
}
```

#### E11.10 [A] Array e metodo

Scrivere un metodo `static int somma(int[] v)` che restituisce la somma degli elementi di un array e usarlo nel `main`. In Java la dimensione non va passata come parametro: il metodo la ricava con `v.length`.

**Soluzione** (file `E11_10.java`)

```java
public class E11_10 {
    static int somma(int[] v) {
        int totale = 0;
        for (int i = 0; i < v.length; i++) {
            totale += v[i];
        }
        return totale;
    }

    public static void main(String[] args) {
        int[] numeri = {7, 3, 5, 2, 4};
        System.out.println(somma(numeri));
    }
}
```

#### E11.11 [A] Ciclo for-each

Java ha una forma di `for` che scorre tutti gli elementi senza usare l'indice:

```java
int[] v = {0, 1, 2, 3};
for (int x : v) {
    System.out.println(x);
}
```

Riscrivere E11.2 con questa forma. Perché non è adatta a E11.8?

**Soluzione** (file `E11_11.java`)

```java
public class E11_11 {
    public static void main(String[] args) {
        int[] v = {7, 3, 5, 2, 4};
        int somma = 0;
        for (int x : v) {
            somma += x;
        }
        System.out.println("Somma: " + somma);
    }
}
```

**Spiegazione:** Il `for-each` non è adatto a E11.8 perché scorre dal primo all'ultimo e non fornisce l'indice.

#### E11.11a [A] Coppie di elementi vicini

Dato l'array `{2, 5, 4, 9}`, stampare ogni elemento insieme al successivo.

```text
2 5
5 4
4 9
```

> **Suggerimento:** il ciclo deve fermarsi a `i < v.length - 1`, perché si usa `v[i + 1]`.

**Soluzione** (file `E11_11a.java`)

```java
public class E11_11a {
    public static void main(String[] args) {
        int[] v = {2, 5, 4, 9};
        for (int i = 0; i < v.length - 1; i++) {
            System.out.println(v[i] + " " + v[i + 1]);
        }
    }
}
```

#### E11.12 [A] Array ordinato

Popolare l'array e stampare `ordinato` se ogni elemento è minore o uguale al successivo, altrimenti `NON ordinato`.

**Soluzione** (file `E11_12.java`)

```java
import java.util.Scanner;

public class E11_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[5];
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
        }
        boolean ordinato = true;
        for (int i = 0; i < v.length - 1; i++) {
            if (v[i] > v[i + 1]) {
                ordinato = false;
            }
        }
        if (ordinato) {
            System.out.println("ordinato");
        } else {
            System.out.println("NON ordinato");
        }
    }
}
```

---

## Tappa 12 - Stringhe

### Obiettivi

- leggere e stampare testo  
- accedere ai singoli caratteri di una stringa  
- confrontare correttamente due stringhe  

### Concetto

`String` rappresenta un testo. I caratteri sono numerati da 0, come in un array:

```java
String s = "ciao";
System.out.println(s.length());   // 4
System.out.println(s.charAt(0));  // c
s = s + "!";                      // concatenazione: "ciao!"
```

**Il confronto tra stringhe si fa con `equals`, non con `==`**:

```java
if (risposta.equals("si")) { ... }
```

`==` confronta se due variabili si riferiscono allo **stesso oggetto** in memoria, non se contengono lo stesso testo: con stringhe lette da tastiera dà spesso `false` anche quando il testo è uguale. Per ignorare maiuscole e minuscole: `equalsIgnoreCase`.

Lettura di una riga dopo un numero: `nextInt()` lascia nel buffer l'a capo digitato dall'utente, quindi un `nextLine()` subito dopo restituisce una riga vuota. Soluzione: chiamare un `sc.nextLine();` in più, a vuoto, prima di leggere la riga.

### Esercizi

#### E12.1 [B] Lunghezza

Leggere una parola e stamparne la lunghezza.

**Soluzione** (file `E12_1.java`)

```java
import java.util.Scanner;

public class E12_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next();
        System.out.println(parola.length());
    }
}
```

#### E12.2 [B] Un carattere per riga

Leggere una parola e stamparne i caratteri uno per riga.

**Soluzione** (file `E12_2.java`)

```java
import java.util.Scanner;

public class E12_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next();
        for (int i = 0; i < parola.length(); i++) {
            System.out.println(parola.charAt(i));
        }
    }
}
```

#### E12.2a [B] Contare una lettera

Leggere una parola e stampare quante volte contiene la lettera `a`.

```text
> banana
3
```

**Soluzione** (file `E12_2a.java`)

```java
import java.util.Scanner;

public class E12_2a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next();
        int conta = 0;
        for (int i = 0; i < parola.length(); i++) {
            if (parola.charAt(i) == 'a') {
                conta++;
            }
        }
        System.out.println(conta);
    }
}
```

#### E12.3 [B] Contare le vocali

Leggere una parola e stampare quante vocali contiene.

> **Suggerimento:** Scorrere i caratteri con un `for` e `charAt(i)`, e usare lo `switch` dell'esempio svolto della tappa 4.

**Soluzione** (file `E12_3.java`)

```java
import java.util.Scanner;

public class E12_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next().toLowerCase();
        int vocali = 0;
        for (int i = 0; i < parola.length(); i++) {
            switch (parola.charAt(i)) {
                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    vocali++;
                    break;
                default:
                    break;
            }
        }
        System.out.println(vocali);
    }
}
```

**Spiegazione:** La soluzione conta le vocali minuscole e maiuscole non accentate.

#### E12.3a [B] Due parole uguali?

Leggere due parole e stampare `uguali` oppure `diverse`.

```text
> sole
> sole
uguali
```

> **Suggerimento:** usare `equals`, non `==`.

**Soluzione** (file `E12_3a.java`)

```java
import java.util.Scanner;

public class E12_3a {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String prima = sc.next();
        String seconda = sc.next();
        if (prima.equals(seconda)) {
            System.out.println("uguali");
        } else {
            System.out.println("diverse");
        }
    }
}
```

#### E12.4 [B] Password

Il programma conosce una password scritta nel codice. Chiedere la password finché l'utente non inserisce quella corretta (`do-while` ed `equals`), poi stampare `accesso consentito`.

**Soluzione** (file `E12_4.java`)

```java
import java.util.Scanner;

public class E12_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final String PASSWORD = "gatto123";
        String tentativo;
        do {
            System.out.print("Password: ");
            tentativo = sc.next();
        } while (!tentativo.equals(PASSWORD));
        System.out.println("accesso consentito");
    }
}
```

**Spiegazione:** La password scritta nel codice è solo un esempio per esercitarsi: nei programmi veri non si fa.

#### E12.5 [A] Parola rovesciata

Leggere una parola e stamparla al contrario.

**Soluzione** (file `E12_5.java`)

```java
import java.util.Scanner;

public class E12_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next();
        for (int i = parola.length() - 1; i >= 0; i--) {
            System.out.print(parola.charAt(i));
        }
        System.out.println();
    }
}
```

#### E12.6 [A] Palindroma

Leggere una parola e stampare se è palindroma (si legge uguale nei due sensi, come `anna` o `radar`).

**Soluzione** (file `E12_6.java`)

```java
import java.util.Scanner;

public class E12_6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String parola = sc.next();
        boolean palindroma = true;
        for (int i = 0; i < parola.length() / 2; i++) {
            if (parola.charAt(i) != parola.charAt(parola.length() - 1 - i)) {
                palindroma = false;
            }
        }
        if (palindroma) {
            System.out.println("palindroma");
        } else {
            System.out.println("non palindroma");
        }
    }
}
```

---

## Tappa 13 - Classi come contenitori di dati

### Obiettivi

- raggruppare dati diversi che descrivono la stessa entità  
- creare oggetti con `new` e usarne i campi  
- usare array di oggetti  

### Concetto

Per raggruppare dati diversi che descrivono la stessa cosa (in altri linguaggi si usano le struct), in Java si definisce una **classe** con dei **campi** (attributi):

```java
class Studente {
    String nome;
    int eta;
}
```

Una variabile di tipo `Studente` si crea con `new`, che costruisce un **oggetto**:

```java
Studente s = new Studente();   // nuovo oggetto
s.nome = "Anna";               // accesso ai campi con il punto
s.eta = 16;
System.out.println(s.nome + " " + s.eta);
```

Dove scrivere la classe:

- per i primi esercizi, nello stesso file del programma, **dopo** la classe pubblica che contiene il `main` e **senza** `public` (in un file può esserci una sola classe pubblica); la classe con il `main` deve essere la prima del file se si esegue con la scorciatoia `java Esercizio.java`  
- nei programmi più grandi, in un proprio file `Studente.java` (vedi l'appendice sugli strumenti del JDK)  

### Esercizi

#### E13.1 [B] Prima classe di dati

Definire una classe `Studente` con i campi nome ed età. Nel `main` creare un oggetto `Studente`, assegnare valori a scelta ai campi e stamparli.

**Soluzione** (file `E13_1.java`)

```java
public class E13_1 {
    public static void main(String[] args) {
        Studente s = new Studente();
        s.nome = "Anna";
        s.eta = 16;
        System.out.println(s.nome + " " + s.eta);
    }
}

class Studente {
    String nome;
    int eta;
}
```

#### E13.2 [B] Inserimento da tastiera

Definire una classe `Libro` con titolo e numero di pagine. Leggere da tastiera i valori dei campi di un oggetto `Libro` e stamparli.

**Soluzione** (file `E13_2.java`)

```java
import java.util.Scanner;

public class E13_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Libro libro = new Libro();
        System.out.print("Titolo: ");
        libro.titolo = sc.nextLine();
        System.out.print("Pagine: ");
        libro.pagine = sc.nextInt();
        System.out.println(libro.titolo + ", " + libro.pagine + " pagine");
    }
}

class Libro {
    String titolo;
    int pagine;
}
```

#### E13.3 [B] Più campi

Definire una classe `Auto` con marca, modello e anno. Leggere i valori da tastiera e stampare una frase nel formato:

```text
Auto: Fiat Panda - 2018
```

**Soluzione** (file `E13_3.java`)

```java
import java.util.Scanner;

public class E13_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Auto a = new Auto();
        a.marca = sc.next();
        a.modello = sc.next();
        a.anno = sc.nextInt();
        System.out.println("Auto: " + a.marca + " " + a.modello + " - " + a.anno);
    }
}

class Auto {
    String marca;
    String modello;
    int anno;
}
```

**Spiegazione:** Con `next()` marca e modello devono essere di una sola parola.

#### E13.4 [B] Numeri con la virgola

Definire una classe `Prodotto` con nome e prezzo (`double`). Leggere i valori e stamparli.

**Soluzione** (file `E13_4.java`)

```java
import java.util.Scanner;

public class E13_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Prodotto p = new Prodotto();
        p.nome = sc.next();
        p.prezzo = sc.nextDouble();
        System.out.println(p.nome + ": " + p.prezzo);
    }
}

class Prodotto {
    String nome;
    double prezzo;
}
```

#### E13.5 [B] Calcolo con i campi

Definire una classe `Articolo` con nome, prezzo e quantità. Leggere i valori e stampare il costo totale (prezzo per quantità).

**Soluzione** (file `E13_5.java`)

```java
import java.util.Scanner;

public class E13_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Articolo a = new Articolo();
        a.nome = sc.next();
        a.prezzo = sc.nextDouble();
        a.quantita = sc.nextInt();
        System.out.println("Totale: " + (a.prezzo * a.quantita));
    }
}

class Articolo {
    String nome;
    double prezzo;
    int quantita;
}
```

#### E13.5a [B] Due oggetti a confronto

Usare la classe `Studente` con nome e voto. Creare due oggetti e assegnare i valori. Stampare il nome dello studente con il voto più alto; se i voti sono uguali stampare `parita'`.

**Soluzione** (file `E13_5a.java`)

```java
public class E13_5a {
    public static void main(String[] args) {
        Studente a = new Studente();
        a.nome = "Anna";
        a.voto = 8;
        Studente b = new Studente();
        b.nome = "Luca";
        b.voto = 7;
        if (a.voto > b.voto) {
            System.out.println(a.nome);
        } else if (b.voto > a.voto) {
            System.out.println(b.nome);
        } else {
            System.out.println("parita'");
        }
    }
}

class Studente {
    String nome;
    int voto;
}
```

#### E13.6 [B] Array di oggetti

Definire una classe `Studente` con nome e voto. Creare un array di 3 studenti, assegnare valori a tutti i campi e stampare tutti gli studenti.

> **Suggerimento:** `Studente[] classe = new Studente[3];` crea l'array, ma **non** gli oggetti: ogni elemento vale `null`. Prima di usarlo, ogni elemento va creato: `classe[0] = new Studente();`. Altrimenti si ottiene `NullPointerException`.

**Soluzione** (file `E13_6.java`)

```java
public class E13_6 {
    public static void main(String[] args) {
        Studente[] classe = new Studente[3];
        String[] nomi = {"Anna", "Luca", "Sara"};
        int[] voti = {8, 5, 6};
        for (int i = 0; i < classe.length; i++) {
            classe[i] = new Studente();      // crea l'oggetto
            classe[i].nome = nomi[i];
            classe[i].voto = voti[i];
        }
        for (int i = 0; i < classe.length; i++) {
            System.out.println(classe[i].nome + " " + classe[i].voto);
        }
    }
}

class Studente {
    String nome;
    int voto;
}
```

#### E13.7 [B] Ricerca in un array di oggetti

Partendo da E13.6, stampare solo gli studenti con voto maggiore o uguale a 6.

**Soluzione** (file `E13_7.java`)

```java
public class E13_7 {
    public static void main(String[] args) {
        Studente[] classe = new Studente[3];
        String[] nomi = {"Anna", "Luca", "Sara"};
        int[] voti = {8, 5, 6};
        for (int i = 0; i < classe.length; i++) {
            classe[i] = new Studente();
            classe[i].nome = nomi[i];
            classe[i].voto = voti[i];
        }
        for (int i = 0; i < classe.length; i++) {
            if (classe[i].voto >= 6) {
                System.out.println(classe[i].nome + " " + classe[i].voto);
            }
        }
    }
}

class Studente {
    String nome;
    int voto;
}
```

#### E13.8 [A] Oggetto dentro un oggetto

Definire una classe `Data` con giorno, mese e anno, e una classe `Evento` con il nome dell'evento e un campo di tipo `Data`. Creare un oggetto `Evento`, assegnare valori a tutti i campi e stamparli.

```text
Gita scolastica: 15/4/2027
```

> **Suggerimento:** Anche il campo di tipo `Data` va creato con `new`: `e.data = new Data();`. Poi si accede ai suoi campi con due punti: `e.data.giorno`.

**Soluzione** (file `E13_8.java`)

```java
public class E13_8 {
    public static void main(String[] args) {
        Evento e = new Evento();
        e.nome = "Gita scolastica";
        e.data = new Data();
        e.data.giorno = 15;
        e.data.mese = 4;
        e.data.anno = 2027;
        System.out.println(e.nome + ": " + e.data.giorno + "/" + e.data.mese + "/" + e.data.anno);
    }
}

class Data {
    int giorno;
    int mese;
    int anno;
}

class Evento {
    String nome;
    Data data;
}
```

#### E13.9 [A] Menu per un contatto

Definire una classe `Contatto` con nome e telefono. Realizzare un menu ripetuto con `do-while`:

```text
1. Inserisci contatto
2. Visualizza contatto
0. Esci
```

Il programma gestisce un solo contatto: la voce 1 lo inserisce o lo sostituisce, la voce 2 lo stampa (o stampa `nessun contatto` se non è ancora stato inserito).

**Soluzione** (file `E13_9.java`)

```java
import java.util.Scanner;

public class E13_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contatto contatto = null;
        int scelta;
        do {
            System.out.println("1. Inserisci contatto");
            System.out.println("2. Visualizza contatto");
            System.out.println("0. Esci");
            scelta = sc.nextInt();
            switch (scelta) {
                case 1:
                    contatto = new Contatto();
                    System.out.print("Nome: ");
                    contatto.nome = sc.next();
                    System.out.print("Telefono: ");
                    contatto.telefono = sc.next();
                    break;
                case 2:
                    if (contatto == null) {
                        System.out.println("nessun contatto");
                    } else {
                        System.out.println(contatto.nome + " " + contatto.telefono);
                    }
                    break;
                case 0:
                    break;
                default:
                    System.out.println("scelta non valida");
            }
        } while (scelta != 0);
    }
}

class Contatto {
    String nome;
    String telefono;
}
```

#### E13.10 [A] Mini rubrica

Definire una classe `Contatto` con nome, telefono ed email. Il programma deve:

- leggere 5 contatti e memorizzarli in un array  
- stamparli tutti  
- leggere un nome e stampare i dati del contatto con quel nome, oppure `non trovato`  

**Soluzione** (file `E13_10.java`)

```java
import java.util.Scanner;

public class E13_10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contatto[] rubrica = new Contatto[5];
        for (int i = 0; i < rubrica.length; i++) {
            rubrica[i] = new Contatto();
            System.out.print("Nome, telefono, email: ");
            rubrica[i].nome = sc.next();
            rubrica[i].telefono = sc.next();
            rubrica[i].email = sc.next();
        }
        for (int i = 0; i < rubrica.length; i++) {
            System.out.println(rubrica[i].nome + " " + rubrica[i].telefono + " " + rubrica[i].email);
        }
        System.out.print("Nome da cercare: ");
        String cercato = sc.next();
        boolean trovato = false;
        for (int i = 0; i < rubrica.length; i++) {
            if (rubrica[i].nome.equals(cercato)) {
                System.out.println(rubrica[i].telefono + " " + rubrica[i].email);
                trovato = true;
            }
        }
        if (!trovato) {
            System.out.println("non trovato");
        }
    }
}

class Contatto {
    String nome;
    String telefono;
    String email;
}
```

**Spiegazione:** Nome, telefono ed email devono essere scritti senza spazi.

#### E13.11 [A] Record (Java 16 e successivi)

Per classi che contengono solo dati, Java offre i **record**: `record Punto(int x, int y) {}` definisce una classe con due campi, un costruttore e i metodi `x()` e `y()` per leggerli. Riscrivere E13.4 con un record.

**Soluzione** (file `E13_11.java`)

```java
import java.util.Scanner;

public class E13_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Prodotto p = new Prodotto(sc.next(), sc.nextDouble());
        System.out.println(p.nome() + ": " + p.prezzo());
    }
}

record Prodotto(String nome, double prezzo) {
}
```

---

## Tappa 14 - Riferimenti e memoria

### Obiettivi

- distinguere variabili di tipo primitivo e variabili riferimento  
- capire `null` e la `NullPointerException`  
- creare array di dimensione decisa durante l'esecuzione  

### Concetto

In Java ci sono due categorie di variabili:

- **tipi primitivi** (`int`, `double`, `char`, `boolean`, ...): la variabile contiene direttamente il valore  
- **tipi riferimento** (array, `String`, oggetti di qualunque classe): la variabile contiene un **riferimento**, cioè l'indicazione di dove si trova l'oggetto in memoria; l'oggetto vero e proprio viene creato con `new`  

Conseguenze pratiche:

```java
int a = 5;
int b = a;      // b riceve una copia del valore
b = 10;         // a vale ancora 5

int[] v = {1, 2, 3};
int[] w = v;    // w si riferisce allo STESSO array di v
w[0] = 99;      // anche v[0] vale ora 99
```

- un riferimento che non indica nessun oggetto vale **`null`**; usarlo (per esempio leggendone un campo) provoca `NullPointerException`  
- `==` tra riferimenti controlla se indicano **lo stesso oggetto**, non se gli oggetti hanno lo stesso contenuto (per questo le stringhe si confrontano con `equals`)  
- un metodo che riceve un array riceve un riferimento: se modifica gli elementi, la modifica è visibile anche a chi lo ha chiamato; un metodo che riceve un `int` riceve invece una copia  
- la dimensione di un array può essere decisa durante l'esecuzione: `int[] v = new int[n];` con `n` letto da tastiera  
- la memoria degli oggetti non più raggiungibili da nessun riferimento viene liberata automaticamente dal **garbage collector**: in Java non esiste un'istruzione per liberare la memoria  

### Esercizi

#### E14.1 [B] Copia di valore e copia di riferimento

Eseguire il codice dell'esempio sopra stampando `a`, `b`, `v[0]` e `w[0]` alla fine. Prima di eseguirlo, scrivere su carta i valori previsti.

**Soluzione** (file `E14_1.java`)

```java
public class E14_1 {
    public static void main(String[] args) {
        int a = 5;
        int b = a;
        b = 10;
        int[] v = {1, 2, 3};
        int[] w = v;
        w[0] = 99;
        System.out.println(a);
        System.out.println(b);
        System.out.println(v[0]);
        System.out.println(w[0]);
    }
}
```

**Spiegazione:** Alla fine: `a` = 5, `b` = 10, `v[0]` = 99, `w[0]` = 99.

#### E14.2 [B] Array di dimensione scelta

Leggere un numero n, creare un array di n interi, leggere i valori, stampare la loro somma.

**Soluzione** (file `E14_2.java`)

```java
import java.util.Scanner;

public class E14_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] v = new int[n];
        int somma = 0;
        for (int i = 0; i < v.length; i++) {
            v[i] = sc.nextInt();
            somma += v[i];
        }
        System.out.println("Somma: " + somma);
    }
}
```

#### E14.2a [B] Controllare null

Definire una classe `Cane` con il campo `nome`. Dichiarare `Cane c = null;`. Scrivere un `if` che stampa `nessun cane` se `c` è `null`, altrimenti il nome. Poi creare l'oggetto con `new`, assegnare il nome e ripetere il controllo.

```text
nessun cane
Fido
```

**Soluzione** (file `E14_2a.java`)

```java
public class E14_2a {
    public static void main(String[] args) {
        Cane c = null;
        if (c == null) {
            System.out.println("nessun cane");
        } else {
            System.out.println(c.nome);
        }
        c = new Cane();
        c.nome = "Fido";
        if (c == null) {
            System.out.println("nessun cane");
        } else {
            System.out.println(c.nome);
        }
    }
}

class Cane {
    String nome;
}
```

#### E14.3 [A] Metodo che modifica un array

Scrivere un metodo `static void azzera(int[] v)` che mette a 0 tutti gli elementi, e un metodo `static void azzeraNumero(int x)` che esegue `x = 0;`. Chiamarli dal `main` e stampare i valori prima e dopo: perché il primo ha effetto e il secondo no?

**Soluzione** (file `E14_3.java`)

```java
public class E14_3 {
    static void azzera(int[] v) {
        for (int i = 0; i < v.length; i++) {
            v[i] = 0;
        }
    }

    static void azzeraNumero(int x) {
        x = 0;
    }

    public static void main(String[] args) {
        int[] v = {1, 2, 3};
        int x = 5;
        System.out.println(v[0] + " " + x);
        azzera(v);
        azzeraNumero(x);
        System.out.println(v[0] + " " + x);
    }
}
```

**Spiegazione:** `azzera` riceve una copia del **riferimento**: modifica lo stesso array. `azzeraNumero` riceve una copia del **valore**: modifica solo la copia.

#### E14.4 [A] Copia vera di un array

Scrivere un metodo che riceve un array e restituisce un **nuovo** array con gli stessi valori. Verificare che, modificando la copia, l'originale non cambia.

**Soluzione** (file `E14_4.java`)

```java
public class E14_4 {
    static int[] copia(int[] v) {
        int[] nuovo = new int[v.length];
        for (int i = 0; i < v.length; i++) {
            nuovo[i] = v[i];
        }
        return nuovo;
    }

    public static void main(String[] args) {
        int[] originale = {1, 2, 3};
        int[] duplicato = copia(originale);
        duplicato[0] = 99;
        System.out.println(originale[0]);
        System.out.println(duplicato[0]);
    }
}
```

---

## Tappa 15 - Classi, package e jar

### Obiettivi

- definire una classe con attributi privati e metodi pubblici  
- scrivere costruttori, metodi getter e setter  
- organizzare un programma in più file e in package  
- compilare con `javac -d`, eseguire con il classpath, creare un jar  

### Concetto

Una **classe** contiene, oltre ai dati (**attributi**), anche i metodi che operano su di essi. A differenza della tappa 13, gli attributi si dichiarano di solito `private` e si accede a essi solo tramite metodi: questo principio si chiama **incapsulamento** e permette alla classe di controllare i valori che riceve.

- `private`: accessibile solo dai metodi della classe  
- `public`: accessibile anche dall'esterno, per esempio dal `main` di un'altra classe  
- **getter**: metodo che restituisce il valore di un attributo privato  
- **setter**: metodo che modifica il valore di un attributo privato  
- **costruttore**: metodo con lo stesso nome della classe e senza tipo restituito, eseguito automaticamente da `new`, che serve a inizializzare l'oggetto  
- **`this`**: indica l'oggetto corrente; serve a distinguere un attributo da un parametro con lo stesso nome (`this.x = x;`)  

I metodi di questa tappa **non** sono `static`: appartengono a ogni singolo oggetto e si chiamano con la notazione `oggetto.metodo()`.

```java
public class Contatore {
    private int valore;

    public Contatore() {           // costruttore
        valore = 0;
    }

    public void incrementa() {
        valore++;
    }

    public int getValore() {       // getter
        return valore;
    }
}
```

```java
public class Main {
    public static void main(String[] args) {
        Contatore c = new Contatore();
        c.incrementa();
        c.incrementa();
        System.out.println(c.getValore());   // 2
    }
}
```

Ogni classe pubblica sta nel proprio file: `Contatore.java` e `Main.java`. Si compilano insieme con `javac Contatore.java Main.java` e si esegue `java Main`.

In Java non esiste il distruttore: quando un oggetto non è più raggiungibile, il garbage collector ne libera la memoria.

### Esercizi

#### E15.1 [B] Prima classe

Scrivere una classe `ClasseSemplicissima` con:

- un attributo intero `x` **privato**  
- un metodo setter `public void setX(int val)` che imposta il valore di `x`  
- un metodo getter `public int getX()` che restituisce il valore di `x`  

Scrivere la classe nel file `ClasseSemplicissima.java` e il `main` in un file `Main.java`. Nel `main` creare un oggetto, impostare `x` a 10 con il setter e stampare il valore usando il getter. Compilare ed eseguire da linea di comando.

**Soluzione** (file `E15_1.java`)

```java
public class E15_1 {
    public static void main(String[] args) {
        ClasseSemplicissima c = new ClasseSemplicissima();
        c.setX(10);
        System.out.println(c.getX());
    }
}

class ClasseSemplicissima {
    private int x;

    public void setX(int val) {
        x = val;
    }

    public int getX() {
        return x;
    }
}
```

#### E15.2 [B] Costruttore

Aggiungere a `ClasseSemplicissima` un costruttore che riceve come parametro il valore iniziale di `x`. Nel `main` creare un oggetto passando 10 al costruttore e stampare il valore con `getX()`.

**Soluzione** (file `E15_2.java`)

```java
public class E15_2 {
    public static void main(String[] args) {
        ClasseSemplicissima c = new ClasseSemplicissima(10);
        System.out.println(c.getX());
    }
}

class ClasseSemplicissima {
    private int x;

    public ClasseSemplicissima(int x) {
        this.x = x;
    }

    public void setX(int val) {
        x = val;
    }

    public int getX() {
        return x;
    }
}
```

#### E15.2a [B] Un metodo che cambia l'oggetto

Aggiungere a `ClasseSemplicissima` un metodo `public void incrementa()` che aumenta `x` di 1. Nel `main` creare un oggetto con valore 10, chiamare il metodo due volte e stampare il valore.

```text
12
```

**Soluzione** (file `E15_2a.java`)

```java
public class E15_2a {
    public static void main(String[] args) {
        ClasseSemplicissima c = new ClasseSemplicissima(10);
        c.incrementa();
        c.incrementa();
        System.out.println(c.getX());
    }
}

class ClasseSemplicissima {
    private int x;

    public ClasseSemplicissima(int x) {
        this.x = x;
    }

    public void incrementa() {
        x++;
    }

    public int getX() {
        return x;
    }
}
```

#### E15.2b [B] Un setter che controlla

Scrivere una classe `Eta` con l'attributo privato `anni`. Il metodo `setAnni` accetta solo valori da 0 a 120: gli altri vengono ignorati. Nel `main` impostare 16, poi -3, e stampare il valore.

```text
16
```

**Soluzione** (file `E15_2b.java`)

```java
public class E15_2b {
    public static void main(String[] args) {
        Eta e = new Eta();
        e.setAnni(16);
        e.setAnni(-3);
        System.out.println(e.getAnni());
    }
}

class Eta {
    private int anni;

    public void setAnni(int valore) {
        if (valore >= 0 && valore <= 120) {
            anni = valore;
        }
    }

    public int getAnni() {
        return anni;
    }
}
```

#### E15.3 [B] Punto nel piano

Scrivere una classe `PuntoNelPiano` con:

- attributi privati `x` e `y` di tipo `double`  
- un costruttore pubblico che riceve le due coordinate  
- getter e setter per entrambi gli attributi  

Nel `main` creare due punti e stamparne le coordinate.

**Soluzione** (file `E15_3.java`)

```java
public class E15_3 {
    public static void main(String[] args) {
        PuntoNelPiano a = new PuntoNelPiano(0, 0);
        PuntoNelPiano b = new PuntoNelPiano(3, 4);
        System.out.println(a.getX() + " " + a.getY());
        System.out.println(b.getX() + " " + b.getY());
    }
}

class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
```

#### E15.3a [B] Distanza dall'origine

Aggiungere a `PuntoNelPiano` il metodo `public double distanzaOrigine()`, che restituisce la distanza dal punto (0, 0). Per il punto (3, 4) il risultato è 5.0.

> **Suggerimento:** la distanza è la radice quadrata di `x * x + y * y`; usare `Math.sqrt()`.

**Soluzione** (file `E15_3a.java`)

```java
public class E15_3a {
    public static void main(String[] args) {
        PuntoNelPiano p = new PuntoNelPiano(3, 4);
        System.out.println(p.distanzaOrigine());
    }
}

class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanzaOrigine() {
        return Math.sqrt(x * x + y * y);
    }
}
```

#### E15.4 [B] Distanza tra due punti

Aggiungere a `PuntoNelPiano` un metodo `public double distanza(PuntoNelPiano altro)` che restituisce la distanza dal punto passato come parametro. La distanza tra (0, 0) e (3, 4) è 5.

> **Suggerimento:** Distanza = radice quadrata di (dx * dx + dy * dy), con dx e dy differenze tra le coordinate. La radice quadrata si calcola con `Math.sqrt()`.

**Soluzione** (file `E15_4.java`)

```java
public class E15_4 {
    public static void main(String[] args) {
        PuntoNelPiano a = new PuntoNelPiano(0, 0);
        PuntoNelPiano b = new PuntoNelPiano(3, 4);
        System.out.println(a.distanza(b));
    }
}

class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanza(PuntoNelPiano altro) {
        double dx = x - altro.x;
        double dy = y - altro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
```

#### E15.5 [B] Package

Spostare `PuntoNelPiano` nel package `it.scuola.geometria` e la classe con il `main` nel package `it.scuola.app`, con la struttura di directory vista nell'appendice sugli strumenti del JDK (`src/it/scuola/...`). Compilare con `javac -d out` ed eseguire con `java -cp out it.scuola.app.Main`.

> **Suggerimento:** Ogni file inizia con la riga `package ...;`. La classe `Main` deve importare `it.scuola.geometria.PuntoNelPiano`. Il costruttore e i metodi di `PuntoNelPiano` usati da `Main` devono essere `public`, perché le due classi sono in package diversi.

**Soluzione**

Sono due file. I comandi si danno dalla cartella `progetto`, che contiene `src`.

```java
// File: src/it/scuola/geometria/PuntoNelPiano.java
package it.scuola.geometria;

public class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double distanza(PuntoNelPiano altro) {
        double dx = x - altro.x;
        double dy = y - altro.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
```

```java
// File: src/it/scuola/app/Main.java
package it.scuola.app;

import it.scuola.geometria.PuntoNelPiano;

public class Main {
    public static void main(String[] args) {
        PuntoNelPiano a = new PuntoNelPiano(0, 0);
        PuntoNelPiano b = new PuntoNelPiano(3, 4);
        System.out.println(a.distanza(b));
    }
}
```

```text
javac -d out src/it/scuola/geometria/PuntoNelPiano.java src/it/scuola/app/Main.java
java -cp out it.scuola.app.Main
```

Output: `5.0`

#### E15.6 [B] Jar eseguibile

Partendo da E15.5, creare un jar eseguibile `geometria-app.jar` ed eseguirlo con `java -jar`. Controllare il contenuto con `jar --list`.

**Soluzione** (dopo E15.5)

```text
jar --create --file geometria-app.jar --main-class it.scuola.app.Main -C out .
java -jar geometria-app.jar
jar --list --file geometria-app.jar
```

**Spiegazione:** `-C out .` inserisce nel jar il contenuto della cartella `out`. L'elenco contiene il manifest e i file `.class` nelle cartelle dei package.

#### E15.7 [A] Libreria in un jar e classpath

Partendo da E15.5:

- mettere solo il package `it.scuola.geometria` in un jar `geometria.jar`  
- compilare `Main` in una directory separata `outapp`, indicando `geometria.jar` nel classpath di `javac`  
- eseguire il programma con un classpath che contiene `outapp` e `geometria.jar`  
- eseguirlo di nuovo senza `geometria.jar` nel classpath e annotare l'errore che si ottiene  
- comprimere la directory `out` in un file `classi.zip` (con un qualunque programma zip, partendo dal contenuto di `out`) ed eseguire il programma con `java -cp classi.zip it.scuola.app.Main`  

**Soluzione** (dopo E15.5, in Linux e macOS)

```text
jar --create --file geometria.jar -C out it/scuola/geometria
javac -d outapp -cp geometria.jar src/it/scuola/app/Main.java
java -cp "outapp:geometria.jar" it.scuola.app.Main
java -cp outapp it.scuola.app.Main
(cd out && zip -r ../classi.zip .)
java -cp classi.zip it.scuola.app.Main
```

In Windows, nel classpath si usa `;` al posto di `:`. Lo zip si può creare con il programma di compressione del sistema, selezionando il **contenuto** della cartella `out`.

**Spiegazione:** il quarto comando fallisce con `NoClassDefFoundError`, perché manca la classe `it.scuola.geometria.PuntoNelPiano`.

#### E15.7a [A] Tre punti in un array

Creare un array di 3 oggetti `PuntoNelPiano` con coordinate a scelta e stamparle, una riga per punto, con un ciclo.

> **Suggerimento:** come in E13.6, ogni elemento va creato con `new`.

**Soluzione** (file `E15_7a.java`)

```java
public class E15_7a {
    public static void main(String[] args) {
        PuntoNelPiano[] punti = new PuntoNelPiano[3];
        punti[0] = new PuntoNelPiano(1, 2);
        punti[1] = new PuntoNelPiano(3, 4);
        punti[2] = new PuntoNelPiano(5, 6);
        for (int i = 0; i < punti.length; i++) {
            System.out.println(punti[i].getX() + " " + punti[i].getY());
        }
    }
}

class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}
```

#### E15.8 [A] Collezione di punti

Scrivere una classe `Collezione` che contiene un array di 10 oggetti `PuntoNelPiano`. Il costruttore crea il punto di indice i con le coordinate x = i * 10 e y = 100 - i * 10. Un metodo `stampa()` stampa i punti, uno per riga:

```text
x = 0.0, y = 100.0
x = 10.0, y = 90.0
...
x = 90.0, y = 10.0
```

**Soluzione** (file `E15_8.java`)

```java
public class E15_8 {
    public static void main(String[] args) {
        Collezione c = new Collezione();
        c.stampa();
    }
}

class PuntoNelPiano {
    private double x;
    private double y;

    public PuntoNelPiano(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }
}

class Collezione {
    private PuntoNelPiano[] punti = new PuntoNelPiano[10];

    public Collezione() {
        for (int i = 0; i < punti.length; i++) {
            punti[i] = new PuntoNelPiano(i * 10, 100 - i * 10);
        }
    }

    public void stampa() {
        for (int i = 0; i < punti.length; i++) {
            System.out.println("x = " + punti[i].getX() + ", y = " + punti[i].getY());
        }
    }
}
```

#### E15.9 [A] Vettore dinamico di dimensione fissa

Scrivere una classe `VettoreDinamico` che:

- ha come attributo privato un array di interi, creato nel costruttore con 10 elementi  
- ha un metodo `set(indice, valore)` e un metodo `get(indice)`  

Nel `main` usare i metodi per assegnare 1 alla prima posizione e 100 all'ultima, poi stampare i due valori.

**Soluzione** (file `E15_9.java`)

```java
public class E15_9 {
    public static void main(String[] args) {
        VettoreDinamico v = new VettoreDinamico();
        v.set(0, 1);
        v.set(9, 100);
        System.out.println(v.get(0));
        System.out.println(v.get(9));
    }
}

class VettoreDinamico {
    private int[] dati;

    public VettoreDinamico() {
        dati = new int[10];
    }

    public void set(int indice, int valore) {
        dati[indice] = valore;
    }

    public int get(int indice) {
        return dati[indice];
    }
}
```

**Spiegazione:** Con un indice fuori dall'intervallo il programma si interrompe con `ArrayIndexOutOfBoundsException`.

#### E15.10 [A] Vettore dinamico di dimensione scelta

Modificare `VettoreDinamico` in modo che la dimensione dell'array sia passata come parametro al costruttore. Aggiungere un metodo `getDimensione()`.

**Soluzione** (file `E15_10.java`)

```java
public class E15_10 {
    public static void main(String[] args) {
        VettoreDinamico v = new VettoreDinamico(5);
        v.set(0, 1);
        v.set(v.getDimensione() - 1, 100);
        System.out.println(v.get(0));
        System.out.println(v.get(4));
        System.out.println(v.getDimensione());
    }
}

class VettoreDinamico {
    private int[] dati;

    public VettoreDinamico(int dimensione) {
        dati = new int[dimensione];
    }

    public void set(int indice, int valore) {
        dati[indice] = valore;
    }

    public int get(int indice) {
        return dati[indice];
    }

    public int getDimensione() {
        return dati.length;
    }
}
```

#### E15.11 [A] Vettore dinamico ordinato

Aggiungere a `VettoreDinamico` un metodo `public boolean ordinato()` (vedi E11.12). Nel `main` creare un oggetto, leggere i valori da tastiera, stampare tutti gli indici e i valori e poi `ordinato` oppure `NON ordinato`.

**Soluzione** (file `E15_11.java`)

```java
import java.util.Scanner;

public class E15_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        VettoreDinamico v = new VettoreDinamico(5);
        for (int i = 0; i < v.getDimensione(); i++) {
            v.set(i, sc.nextInt());
        }
        for (int i = 0; i < v.getDimensione(); i++) {
            System.out.println(i + ": " + v.get(i));
        }
        if (v.ordinato()) {
            System.out.println("ordinato");
        } else {
            System.out.println("NON ordinato");
        }
    }
}

class VettoreDinamico {
    private int[] dati;

    public VettoreDinamico(int dimensione) {
        dati = new int[dimensione];
    }

    public void set(int indice, int valore) {
        dati[indice] = valore;
    }

    public int get(int indice) {
        return dati[indice];
    }

    public int getDimensione() {
        return dati.length;
    }

    public boolean ordinato() {
        for (int i = 0; i < dati.length - 1; i++) {
            if (dati[i] > dati[i + 1]) {
                return false;
            }
        }
        return true;
    }
}
```

---

# Appendice: gli strumenti del JDK

## Dal codice sorgente all'esecuzione

Un programma Java passa per tre fasi:

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    A["Ciao.java<br/>codice sorgente"] -- javac --> B["Ciao.class<br/>bytecode"]
    B -- java --> C["esecuzione<br/>nella JVM"]
    B -- jar --> D["programma.jar<br/>archivio"]
    D -- "java -jar" --> C
```

- **Codice sorgente**: file di testo con estensione `.java`, scritto dal programmatore.  
- **Bytecode**: file `.class` prodotto dal compilatore `javac`. Non è codice macchina di un processore specifico, ma istruzioni per la **JVM** (Java Virtual Machine).  
- **Esecuzione**: il comando `java` avvia la JVM, che carica i file `.class` ed esegue il programma. Per questo lo stesso `.class` funziona su Windows, Linux e macOS.  
- **Archivio jar**: un unico file che raccoglie molti `.class`, per distribuire il programma.  

Strumenti principali del JDK:

| Comando | Funzione |
|---|---|
| `javac` | compila i file `.java` e produce i file `.class` |
| `java` | esegue un programma |
| `jar` | crea, elenca ed estrae archivi `.jar` |

Documentazione ufficiale (Oracle, JDK 21):

- comando javac: <https://docs.oracle.com/en/java/javase/21/docs/specs/man/javac.html>  
- comando jar: <https://docs.oracle.com/en/java/javase/21/docs/specs/man/jar.html>  

## Il primo programma: javac e java

```java
public class Ciao {
    public static void main(String[] args) {
        System.out.println("Ciao");
    }
}
```

Regole fondamentali:

- ogni programma Java è contenuto in una **classe**  
- l'esecuzione parte dal metodo `public static void main(String[] args)`  
- una classe dichiarata `public` deve stare in un file con **lo stesso nome**, maiuscole comprese: la classe `Ciao` va nel file `Ciao.java`  

Compilazione ed esecuzione, dalla cartella che contiene `Ciao.java`:

```text
javac Ciao.java
java Ciao
```

- `javac` riceve il **nome del file**, con l'estensione `.java`  
- `java` riceve il **nome della classe**, senza estensione: `java Ciao.class` è un errore  

Se nome del file e nome della classe non coincidono, `javac` segnala:

```text
Ciao2.java:1: error: class Saluto is public, should be declared in a file named Saluto.java
```

Scorciatoia per i programmi di un solo file (JDK 11 e successivi): `java Ciao.java` compila in memoria ed esegue, senza produrre il file `.class`. Se il file contiene più classi, quella con il `main` deve essere la prima. È comoda per i primi esercizi, ma non sostituisce `javac` quando il programma è formato da più file.

## Programmi su più file

Quando un programma usa più classi, la regola è **una classe pubblica per file**:

```text
esercizio/
    Punto.java       contiene public class Punto
    Main.java        contiene public class Main, con il metodo main
```

Si compilano tutti i file insieme e si esegue la classe che contiene `main`:

```text
javac Punto.java Main.java
java Main
```

Oppure, in modo equivalente: `javac *.java`.

## Package e directory

Un **package** è un gruppo di classi con un nome, per esempio `it.scuola.geometria`. Serve a organizzare programmi grandi e a evitare conflitti tra classi con lo stesso nome.

Il package si dichiara nella prima riga del file:

```java
package it.scuola.geometria;

public class Punto {
    // ...
}
```

Il nome completo della classe diventa `it.scuola.geometria.Punto`. Per usarla da un altro package si scrive `import it.scuola.geometria.Punto;` all'inizio del file.

**Il nome del package determina la posizione del file nelle directory**: ogni parte del nome, separata da un punto, corrisponde a una directory.

| Package | Directory |
|---|---|
| `it.scuola.geometria` | `it/scuola/geometria/` |
| `it.scuola.app` | `it/scuola/app/` |

Organizzazione tipica di un progetto, con i sorgenti in `src` e i file compilati in `out`:

```text
progetto/
    src/
        it/scuola/geometria/Punto.java    package it.scuola.geometria;
        it/scuola/app/Main.java           package it.scuola.app;
    out/
        it/scuola/geometria/Punto.class
        it/scuola/app/Main.class
```

Per la JVM questa corrispondenza è **obbligatoria**: cerca la classe `it.scuola.app.Main` nel file `it/scuola/app/Main.class` a partire dalla cartella indicata con l'opzione `-cp`, spiegata più avanti in questa parte. Se il file `.class` si trova in un'altra posizione, la classe non viene trovata:

```text
Error: Could not find or load main class it.scuola.app.Main
```

Per i file `.java` la stessa organizzazione è la convenzione seguita da tutti gli IDE e serve a `javac` per trovare da solo i sorgenti delle classi usate.

Documentazione: Oracle Java Tutorials, "Managing Source and Class Files": <https://docs.oracle.com/javase/tutorial/java/package/managingfiles.html>

### Compilare con i package: l'opzione -d

Dalla cartella `progetto`:

```text
javac -d out src/it/scuola/geometria/Punto.java src/it/scuola/app/Main.java
java -cp out it.scuola.app.Main
```

- `-d out` indica a `javac` la directory di destinazione: i `.class` vengono creati in `out`, nelle sottodirectory corrispondenti al package, create automaticamente se non esistono  
- senza `-d`, ogni `.class` viene scritto accanto al suo `.java`; con i package questo produce file in posizioni che spesso non corrispondono a quelle attese dalla JVM  
- `java` riceve il **nome completo** della classe, con il package: `it.scuola.app.Main`, non `Main` e non `it/scuola/app/Main`  

Con l'opzione `-sourcepath src` basta indicare il file con `main`: `javac` trova e compila da solo le altre classi usate, cercandole in `src` secondo la struttura dei package.

```text
javac -d out -sourcepath src src/it/scuola/app/Main.java
```

## Il classpath

Il **classpath** è l'elenco dei posti in cui `java` e `javac` cercano i file `.class`. Si indica con l'opzione `-cp` (o la forma lunga `-classpath`, o `--class-path`).

Ogni voce del classpath può essere:

- una **directory**: le classi si cercano al suo interno, secondo la struttura dei package (`out/it/scuola/app/Main.class`)  
- un **file jar**  
- un **file zip**: un archivio zip che contiene i `.class` con la struttura delle directory dei package funziona esattamente come una directory  

Esempi, tutti provati e funzionanti con il progetto dell'esempio precedente:

```text
java -cp out it.scuola.app.Main
java -cp classi.zip it.scuola.app.Main
java -cp outapp:geometria.jar it.scuola.app.Main
```

Nel terzo esempio le classi del programma sono nella directory `outapp` e la libreria `Punto` è nel file `geometria.jar`: le due voci sono separate da `:`.

| Sistema operativo | Separatore tra le voci |
|---|---|
| Linux, macOS | `:` (due punti) |
| Windows | `;` (punto e virgola) |

Altre regole:

- se non si indica `-cp`, il classpath è la directory corrente; se si indica `-cp`, la directory corrente **non** è più inclusa, a meno di aggiungerla con `.` (per esempio `-cp .:lib.jar`)  
- la voce `lib/*` indica tutti i file `.jar` della directory `lib`, ma non i `.class` sciolti né le sottodirectory  
- il classpath si può impostare anche con la variabile d'ambiente `CLASSPATH`; l'opzione `-cp` ha la precedenza ed è preferibile, perché rende esplicito il classpath di ogni comando  
- `javac` usa il classpath per trovare le classi **già compilate** usate dal codice, per esempio una libreria in un jar: `javac -d outapp -cp geometria.jar src/it/scuola/app/Main.java`  

Se una classe necessaria non è nel classpath, l'errore è diverso a seconda del momento:

| Momento | Messaggio tipico |
|---|---|
| compilazione | `error: package it.scuola.geometria does not exist` oppure `cannot find symbol` |
| avvio | `Error: Could not find or load main class ...` (la classe con `main` non si trova) |
| esecuzione | `NoClassDefFoundError: it/scuola/geometria/Punto` (una classe usata dal programma non si trova) |

Documentazione: Oracle, "Setting the Class Path" (JDK 8, ancora valida per i concetti di base, compresi file zip e jar): <https://docs.oracle.com/javase/8/docs/technotes/tools/unix/classpath.html>

## Lo strumento jar

Un file **jar** (Java ARchive) è un archivio in formato zip che contiene i file `.class`, con la struttura delle directory dei package, e un file descrittivo `META-INF/MANIFEST.MF`. Serve a distribuire un programma o una libreria come un unico file.

Comandi principali, dalla cartella `progetto` dopo la compilazione in `out`:

```text
jar --create --file geometria.jar -C out it/scuola/geometria
jar --list --file geometria.jar
jar --extract --file geometria.jar
```

- `--create --file nome.jar` crea l'archivio  
- `-C out` significa "entra nella directory `out`" prima di aggiungere i file: così nell'archivio i percorsi iniziano da `it/`, come richiede la struttura dei package; `-C out .` aggiunge tutto il contenuto di `out`  
- `--list` elenca il contenuto, utile per controllare che i percorsi siano corretti  

Forme brevi equivalenti, molto diffuse: `jar cf`, `jar tf`, `jar xf` (create, list, extract con il nome del file).

### Jar eseguibile

Indicando la classe con `main` (punto di ingresso), il jar si può eseguire direttamente:

```text
jar --create --file app.jar --main-class it.scuola.app.Main -C out .
java -jar app.jar
```

Forma breve equivalente: `jar cfe app.jar it.scuola.app.Main -C out .`

L'opzione `--main-class` scrive nel manifest la riga:

```text
Main-Class: it.scuola.app.Main
```

Con `java -jar` **l'opzione `-cp` viene ignorata**: il classpath è il jar stesso. Se il programma usa classi contenute in altri jar, vanno indicate nel manifest con la riga `Class-Path`:

```text
Class-Path: geometria.jar
```

Il manifest si scrive in un file di testo (per esempio `manifest.txt`, terminato da un a capo) e si passa a `jar` con l'opzione `--manifest manifest.txt`. In alternativa si esegue senza `-jar`, indicando tutto nel classpath: `java -cp app.jar:geometria.jar it.scuola.app.Main`.

## Riepilogo dei comandi

| Obiettivo | Comando |
|---|---|
| compilare un file senza package | `javac Ciao.java` |
| eseguire una classe senza package | `java Ciao` |
| eseguire un singolo file sorgente | `java Ciao.java` |
| compilare un progetto con package | `javac -d out -sourcepath src src/it/scuola/app/Main.java` |
| eseguire una classe in un package | `java -cp out it.scuola.app.Main` |
| usare una libreria jar | `java -cp out:lib/libreria.jar it.scuola.app.Main` |
| creare un jar eseguibile | `jar --create --file app.jar --main-class it.scuola.app.Main -C out .` |
| eseguire un jar | `java -jar app.jar` |
| controllare il contenuto di un jar | `jar --list --file app.jar` |

Su Windows il separatore del classpath è `;` invece di `:`.
