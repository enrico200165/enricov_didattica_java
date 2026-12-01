# 002 - Basi del linguaggio: tipi, operatori, selezioni e cicli

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- dichiarare variabili e costanti scegliendo il tipo adatto;  
- prevedere il risultato di un'espressione, comprese le divisioni intere e le conversioni di tipo;  
- leggere dati da tastiera e stampare risultati;  
- usare `if`, `switch`, `while`, `do-while` e `for`;  
- controllare i casi limite di un programma.  

## Prerequisiti

- Lezione 001.  
- Concetti di variabile, selezione e ciclo. Questa lezione è un ripasso in Java di concetti già noti.  

## 1. Struttura di un programma e commenti

```java
// File: Struttura.java
public class Struttura {
    public static void main(String[] args) {
        // commento su una riga

        /* commento
           su più righe */

        System.out.println("Fine");
    }
}
```

Esiste anche il commento **Javadoc**, che inizia con `/**`, precede classi e metodi e permette di generare la documentazione con lo strumento `javadoc`.

Un commento utile spiega **perché** il codice fa una cosa. Un commento che ripete l'istruzione (`i++; // incrementa i`) non aggiunge informazioni.

## 2. Variabili e tipi

Una variabile ha un **nome**, un **tipo** e un **valore**. Va dichiarata prima di essere usata, e il suo tipo non cambia.

```text
int eta;          // dichiarazione
eta = 17;         // assegnazione
int anni = 5;     // dichiarazione con inizializzazione
```

I tipi di Java si dividono in due categorie:

- **tipi primitivi**: la variabile contiene direttamente il valore;  
- **tipi riferimento**: la variabile contiene un riferimento a un oggetto (per esempio `String`, gli array e le classi; si studiano nelle lezioni 003 e 004).  

### I tipi primitivi

| Tipo | Dimensione | Valori | Esempio |
|---|---|---|---|
| `byte` | 8 bit | interi da -128 a 127 | `byte b = 10;` |
| `short` | 16 bit | interi da -32 768 a 32 767 | `short s = 200;` |
| `int` | 32 bit | interi da circa -2,1 a 2,1 miliardi | `int n = 3000;` |
| `long` | 64 bit | interi molto grandi | `long g = 4_000_000_000L;` |
| `float` | 32 bit | numeri con virgola, circa 7 cifre significative | `float f = 3.14f;` |
| `double` | 64 bit | numeri con virgola, circa 15-16 cifre significative | `double d = 2.71828;` |
| `char` | 16 bit | un carattere (un'unità di codice Unicode) | `char c = 'A';` |
| `boolean` | non specificata | `true` o `false` | `boolean ok = true;` |

Di norma si usano `int` per gli interi, `double` per i numeri con virgola e `boolean` per le condizioni.

- Il suffisso `L` indica un valore `long`, il suffisso `f` un valore `float`.  
- Il carattere `_` può separare le cifre per rendere leggibile un numero.  
- I `char` usano apici singoli (`'A'`), le stringhe virgolette doppie (`"A"`).  

### Variabili locali, ambito e inizializzazione

Una variabile dichiarata in un metodo è **locale**. Esiste solo dal punto di dichiarazione fino alla fine del blocco `{ }` che la contiene: questo è il suo **ambito** (*scope*). Il compilatore non permette di leggere una variabile locale senza averle prima assegnato un valore.

### Costanti

Con `final` il valore si può assegnare una volta sola. Per convenzione il nome di una costante è in maiuscolo con le parole separate da `_`.

```text
final double ALIQUOTA_IVA = 0.22;
```

Dare un nome a un valore fisso rende il codice più chiaro e permette di modificarlo in un solo punto.

### `var`

Per le variabili locali inizializzate si può scrivere `var`: il compilatore ricava il tipo dal valore.

```text
var contatore = 0;       // int
var prezzo = 12.5;       // double
```

La variabile ha comunque un tipo fisso. Finché si stanno imparando i tipi conviene scriverli per esteso.

### Convenzioni sui nomi

- variabili e metodi: *camelCase* (`mediaVoti`);  
- classi: iniziale maiuscola (`RegistroVoti`);  
- costanti: `MAX_STUDENTI`;  
- nomi significativi: `totale` è meglio di `t`.  

## 3. Operatori ed espressioni

| Categoria | Operatori |
|---|---|
| aritmetici | `+` `-` `*` `/` `%` |
| confronto | `==` `!=` `<` `<=` `>` `>=` |
| logici | `&&` `\|\|` `!` |
| assegnazione | `=` `+=` `-=` `*=` `/=` `%=` |
| incremento e decremento | `++` `--` |
| condizionale | `condizione ? valore1 : valore2` |

### Divisione intera e resto

Se entrambi gli operandi sono interi, `/` produce un risultato intero: la parte decimale viene eliminata. `%` produce il resto.

```java
// File: Divisioni.java
public class Divisioni {
    public static void main(String[] args) {
        System.out.println(7 / 2);        // 3
        System.out.println(7 % 2);        // 1
        System.out.println(7.0 / 2);      // 3.5
        System.out.println(-7 / 2);       // -3
        System.out.println(-7 % 2);       // -1

        int somma = 15;
        int quanti = 2;
        double mediaSbagliata = somma / quanti;          // 7.0
        double mediaCorretta = (double) somma / quanti;  // 7.5
        System.out.println(mediaSbagliata);
        System.out.println(mediaCorretta);
    }
}
```

La divisione intera per zero genera `ArithmeticException`. La divisione con numeri `double` per zero non genera errori: produce `Infinity` oppure `NaN` (*Not a Number*).

### Conversioni di tipo

La conversione verso un tipo più ampio è **implicita**: `byte` → `short` → `int` → `long` → `float` → `double`. Anche `char` si converte implicitamente in `int`. Passando da `long` a `float`, o da `int` a `float`, si possono perdere cifre.

La conversione nel verso opposto richiede un **cast** esplicito, perché si possono perdere informazioni.

```text
int n = 10;
double d = n;            // implicita: 10.0
double x = 12.9;
int y = (int) x;         // cast: 12 (la parte decimale è eliminata, non arrotondata)
long r = Math.round(x);  // arrotondamento: 13
```

### Overflow

Se un risultato intero supera i limiti del tipo, Java non segnala errori: il valore "ricomincia" dall'altro estremo.

```java
// File: Overflow.java
public class Overflow {
    public static void main(String[] args) {
        int grande = Integer.MAX_VALUE;
        System.out.println(grande);       // 2147483647
        System.out.println(grande + 1);   // -2147483648
        System.out.println(grande + 1L);  // 2147483648
    }
}
```

### Precisione dei numeri con virgola

I numeri `float` e `double` sono memorizzati in binario e molti decimali non sono rappresentabili in modo esatto.

```java
// File: Precisione.java
public class Precisione {
    public static void main(String[] args) {
        double somma = 0.1 + 0.2;
        System.out.println(somma);                           // 0.30000000000000004
        System.out.println(somma == 0.3);                    // false
        System.out.println(Math.abs(somma - 0.3) < 1e-9);    // true
    }
}
```

Non confrontare i `double` con `==`: controllare che la differenza sia più piccola di una tolleranza. Per gli importi in denaro nei programmi reali si usa la classe `BigDecimal`, oppure si contano i centesimi con un tipo intero.

### Valutazione abbreviata

`&&` e `||` valutano il secondo operando solo se serve. Questo permette di proteggere un'operazione.

```text
if (n != 0 && totale / n > 6) { ... }   // se n vale 0, la divisione non viene eseguita
```

### Incremento prefisso e postfisso

```text
int a = 5;
int b = a++;   // b vale 5, poi a diventa 6
int c = ++a;   // a diventa 7, poi c vale 7
```

Evitare di usare `++` dentro espressioni complesse: il codice diventa difficile da leggere.

### Concatenazione

Se uno dei due operandi di `+` è una stringa, `+` concatena. L'espressione è valutata da sinistra a destra.

```text
System.out.println("Totale: " + 2 + 3);     // Totale: 23
System.out.println("Totale: " + (2 + 3));   // Totale: 5
System.out.println(2 + 3 + " totale");      // 5 totale
```

## 4. Input e output

### Output

- `System.out.print(x)` stampa senza andare a capo;  
- `System.out.println(x)` stampa e va a capo;  
- `System.out.printf(formato, valori...)` stampa secondo un formato.  

| Specificatore | Uso |
|---|---|
| `%d` | numeri interi |
| `%f`, `%.2f` | numeri con virgola; `.2` indica due decimali |
| `%s` | stringhe (e qualsiasi valore) |
| `%c` | caratteri |
| `%b` | boolean |
| `%n` | a capo |

`printf` segue le impostazioni locali del sistema: su un computer configurato in italiano `%.2f` stampa `12,50`, su uno configurato in inglese `12.50`. `println` usa sempre il punto.

### Input con `Scanner`

La classe `Scanner` va importata con `import java.util.Scanner;`.

```java
// File: Anagrafica.java
import java.util.Scanner;

public class Anagrafica {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);

        System.out.print("Nome: ");
        String nome = tastiera.nextLine();

        System.out.print("Età: ");
        int eta = tastiera.nextInt();

        System.out.printf("%s, tra dieci anni avrai %d anni.%n", nome, eta + 10);
    }
}
```

| Metodo | Legge |
|---|---|
| `nextInt()` | un intero |
| `nextDouble()` | un numero con virgola, con il separatore delle impostazioni locali |
| `next()` | una parola (fino al primo spazio) |
| `nextLine()` | il resto della riga |
| `hasNextInt()` | restituisce `true` se il prossimo dato è un intero, senza leggerlo |

**Attenzione:** `nextInt()` legge il numero ma lascia nel flusso il carattere di fine riga. Un `nextLine()` successivo legge quel resto, cioè una stringa vuota. Soluzione: dopo il numero, chiamare una volta `nextLine()` per consumare il resto della riga.

Se l'utente scrive un testo quando il programma si aspetta un numero, `nextInt()` genera `InputMismatchException`. Si può controllare prima con `hasNextInt()` (vedi la sezione sui cicli). La gestione delle eccezioni si studia nella lezione 010.

Conviene creare **un solo** `Scanner` su `System.in` per tutto il programma.

## 5. Selezione

### `if`, `else if`, `else`

```java
// File: Giudizio.java
public class Giudizio {
    public static void main(String[] args) {
        int voto = 7;

        if (voto < 1 || voto > 10) {
            System.out.println("Voto non valido");
        } else if (voto < 6) {
            System.out.println("Insufficiente");
        } else if (voto < 8) {
            System.out.println("Sufficiente o discreto");
        } else {
            System.out.println("Buono o ottimo");
        }
    }
}
```

- La condizione deve essere di tipo `boolean`.  
- Le condizioni di una catena sono controllate in ordine e viene eseguito **un solo** ramo.  
- Usare sempre le parentesi graffe, anche con una sola istruzione.  

### Operatore condizionale

```text
String esito = voto >= 6 ? "promosso" : "non promosso";
```

È adatto quando si deve scegliere tra due valori. Per logiche più articolate è più chiaro un `if`.

### `switch` tradizionale

```text
switch (giorno) {
    case 1:
        System.out.println("Lunedì");
        break;
    case 2:
        System.out.println("Martedì");
        break;
    default:
        System.out.println("Altro giorno");
}
```

Senza `break` l'esecuzione prosegue nel caso successivo (*fall-through*). È una causa frequente di errori.

### `switch` con la freccia

La forma con `->` non ha il *fall-through*, permette più valori per caso e può **produrre un valore**.

```java
// File: Giorni.java
public class Giorni {
    public static void main(String[] args) {
        int giorno = 6;

        String tipo = switch (giorno) {
            case 1, 2, 3, 4, 5 -> "feriale";
            case 6, 7 -> "fine settimana";
            default -> "giorno non valido";
        };

        System.out.println(tipo);
    }
}
```

Quando lo `switch` produce un valore deve coprire tutti i casi possibili: con un `int` serve `default`. In Java si può usare `switch` con interi (non `long`), caratteri, stringhe ed `enum`.

## 6. Cicli

| Ciclo | Quando usarlo |
|---|---|
| `while` | il numero di ripetizioni non è noto; il corpo può non essere eseguito mai |
| `do-while` | il corpo va eseguito almeno una volta |
| `for` | il numero di ripetizioni è determinato, oppure c'è un contatore |

### `while` e `do-while`

Entrambi ripetono il corpo finché una condizione è vera. Il `while` controlla la condizione **prima** di ogni ripetizione:

```text
while (condizione) {
    // corpo
}
```

Il `do-while` la controlla **dopo**. Nell'esempio si contano le cifre di un numero.

```java
// File: ContaCifre.java
public class ContaCifre {
    public static void main(String[] args) {
        int numero = 5083;
        int cifre = 0;

        do {
            cifre++;
            numero /= 10;
        } while (numero != 0);

        System.out.println("Cifre: " + cifre);
    }
}
```

Qui è stato scelto `do-while` perché anche il numero 0 ha una cifra: con un `while (numero != 0)` il risultato per 0 sarebbe sbagliato.

### Controllare l'input

```java
// File: LeggiVoto.java
import java.util.Scanner;

public class LeggiVoto {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int voto;

        do {
            System.out.print("Voto (da 1 a 10): ");
            while (!tastiera.hasNextInt()) {
                tastiera.next();                      // scarta il dato non numerico
                System.out.print("Serve un numero intero: ");
            }
            voto = tastiera.nextInt();
        } while (voto < 1 || voto > 10);

        System.out.println("Voto inserito: " + voto);
    }
}
```

### `for`

```text
for (inizializzazione; condizione; aggiornamento) {
    // corpo
}
```

1. l'inizializzazione è eseguita una volta;  
2. se la condizione è falsa il ciclo termina;  
3. si esegue il corpo;  
4. si esegue l'aggiornamento e si torna al punto 2.  

La variabile dichiarata nel `for` esiste solo dentro il ciclo.

### Contatori, accumulatori e massimo

```java
// File: Statistiche.java
import java.util.Scanner;

public class Statistiche {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int quanti = 0;                    // contatore
        int somma = 0;                     // accumulatore
        int massimo = Integer.MIN_VALUE;

        System.out.println("Inserire numeri interi positivi, 0 per terminare.");
        int n = tastiera.nextInt();

        while (n != 0) {                   // 0 è il valore sentinella
            quanti++;
            somma += n;
            if (n > massimo) {
                massimo = n;
            }
            n = tastiera.nextInt();
        }

        if (quanti == 0) {
            System.out.println("Nessun dato.");
        } else {
            System.out.println("Media: " + (double) somma / quanti);
            System.out.println("Massimo: " + massimo);
        }
    }
}
```

### Cicli annidati

Per ogni ripetizione del ciclo esterno, il ciclo interno viene eseguito per intero.

```java
// File: Triangolo.java
public class Triangolo {
    public static void main(String[] args) {
        for (int riga = 1; riga <= 5; riga++) {
            for (int colonna = 1; colonna <= riga; colonna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
```

### `break` e `continue`

- `break` esce dal ciclo (o dallo `switch`) più interno;  
- `continue` passa alla ripetizione successiva.  

Sono utili in alcuni casi, ma molti salti rendono difficile seguire il flusso. Spesso una condizione di ciclo ben scritta è più chiara.

## 7. Provare un programma

Un programma che funziona con un dato non è necessariamente corretto. Provarlo con:

- un caso **normale**;  
- i casi **limite**: 0, 1, il minimo e il massimo ammessi, nessun dato;  
- i casi **non validi**: numeri negativi, valori fuori intervallo, testo al posto di un numero.  

Per trovare un errore logico si possono aggiungere stampe temporanee che mostrano i valori delle variabili, oppure usare il **debugger** dell'IDE: si mette un *breakpoint* e si esegue un'istruzione alla volta.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| divisione tra interi per calcolare una media | si perdono i decimali | convertire un operando con `(double)` |
| `=` al posto di `==` | errore di compilazione, oppure con un `boolean` il programma assegna invece di confrontare | usare `==`; per un boolean scrivere `if (ok)` |
| `;` subito dopo `if (...)`, `while (...)` o `for (...)` | il blocco non fa parte dell'istruzione; con `while` si può avere un ciclo infinito | togliere il `;` |
| `break` dimenticato nello `switch` tradizionale | si eseguono anche i casi successivi | aggiungere `break` o usare la forma con `->` |
| `<=` al posto di `<` | una ripetizione di troppo | controllare il primo e l'ultimo valore del contatore |
| condizione del `while` che non cambia mai | ciclo infinito (si interrompe con `Ctrl+C`) | modificare nel corpo ciò da cui dipende la condizione |
| `0 < x < 10` | errore di compilazione | scrivere `x > 0 && x < 10` |
| confronto di stringhe con `==` | risultato non affidabile | usare `equals` (lezione 003) |

## Domande di verifica

1. Quanto vale `17 / 5`? E `17 % 5`? E `17 / 5.0`?  
2. Perché `double m = 15 / 2;` assegna `7.0`?  
3. Che cosa stampa `System.out.println("A" + 1 + 2);`?  
4. Che differenza c'è tra `(int) 2.9` e `Math.round(2.9)`?  
5. Che cosa succede sommando 1 al massimo valore di un `int`?  
6. Qual è la differenza principale tra `while` e `do-while`?  
7. Perché la condizione `n != 0 && 100 / n > 5` non genera mai una divisione per zero?  
8. Perché un `nextLine()` dopo un `nextInt()` può restituire una stringa vuota?  

## Esercizi

Le soluzioni sono in `002_basi_del_linguaggio_soluzioni.md`.

### Base

- **E002.1** Dichiarare una variabile per ciascun tipo primitivo, assegnarle un valore e stamparla.  
- **E002.2** Dati due interi, stampare somma, differenza, prodotto, quoziente, resto e quoziente con i decimali. Gestire il caso in cui il secondo valga zero.  
- **E002.3** Leggere un intero e stampare se è pari o dispari.  
- **E002.4** Leggere l'anno di nascita e l'anno corrente e stampare se la persona compie almeno 18 anni nell'anno corrente.  
- **E002.5** Dato il ruolo (`"studente"`, `"docente"`, `"amministratore"`), usare uno `switch` per stampare il livello di accesso. Gestire i ruoli sconosciuti.  
- **E002.6** Stampare i numeri da 1 a 10, poi da 10 a 1.  

### Intermedio

- **E002.7** Leggere `n >= 0` e calcolare la somma dei primi `n` numeri naturali con un ciclo. Rifiutare i valori negativi.  
- **E002.8** Leggere un numero di secondi e stamparlo come ore, minuti e secondi.  
- **E002.9** Leggere un anno e dire se è bisestile: è divisibile per 4 e non per 100, oppure è divisibile per 400.  
- **E002.10** Stampare la tavola pitagorica da 1 a 10, allineata in colonne.  
- **E002.11** Leggere un intero non negativo e calcolare la somma delle sue cifre.  

### Avanzato

- **E002.12** Scrivere un gioco: il programma sceglie un numero da 1 a 100 e l'utente deve indovinarlo; a ogni tentativo il programma dice "troppo alto" o "troppo basso" e alla fine il numero di tentativi. Per il numero casuale: `new java.util.Random().nextInt(100) + 1`.  
- **E002.13** Calcolare il fattoriale di `n` usando `long`. Trovare sperimentalmente il più grande `n` per cui il risultato è corretto e spiegare che cosa succede oltre.  
