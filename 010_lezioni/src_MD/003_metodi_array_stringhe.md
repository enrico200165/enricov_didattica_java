# 003 - Metodi, array e stringhe

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- scomporre un problema in metodi con parametri e valore restituito;  
- spiegare come Java passa gli argomenti ai metodi;  
- usare array a una e due dimensioni;  
- cercare, aggregare e ordinare i dati di un array;  
- elaborare stringhe con i metodi di `String` e `StringBuilder`.  

## Prerequisiti

- Lezione 002.  

## 1. Metodi

Un metodo è un blocco di istruzioni con un nome. Serve a:

- dividere un problema in parti più piccole;  
- riusare il codice senza copiarlo;  
- rendere il programma più leggibile e più facile da provare.  

In questa lezione si usano metodi `static`, che si possono chiamare senza creare oggetti. Il significato di `static` è spiegato nella lezione 005.

### Dichiarazione e chiamata

```text
static tipoRestituito nome(tipo1 parametro1, tipo2 parametro2) {
    // corpo
    return valore;
}
```

```java
// File: Metodi.java
public class Metodi {

    static int quadrato(int x) {
        return x * x;
    }

    static void stampaSeparatore() {          // void: non restituisce valori
        System.out.println("----------");
    }

    static boolean isPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int d = 2; d <= n / d; d++) {
            if (n % d == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int q = quadrato(5);
        System.out.println(q);
        stampaSeparatore();
        for (int i = 1; i <= 20; i++) {
            if (isPrimo(i)) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
```

- I **parametri** sono le variabili scritte nella dichiarazione (`x`); gli **argomenti** sono i valori passati nella chiamata (`5`).  
- `return` termina il metodo e, se il metodo non è `void`, restituisce un valore. Ogni percorso di un metodo non `void` deve restituire un valore, a meno che non termini con un'eccezione.  
- La **firma** di un metodo è formata dal nome e dall'elenco dei tipi dei parametri. Il tipo restituito non ne fa parte.  

In `isPrimo` il ciclo si ferma quando `d` supera la radice quadrata di `n`: se `n` ha un divisore più grande della radice, ne ha anche uno più piccolo. La condizione `d <= n / d` equivale a `d * d <= n` ma non rischia l'overflow.

### Buone regole

- Un metodo svolge **un solo compito**.  
- Il nome descrive il compito: un verbo (`calcolaMedia`) o, per i `boolean`, una domanda (`isPrimo`, `contiene`).  
- Separare il **calcolo** dall'**input/output**: un metodo che calcola riceve i dati come parametri e restituisce il risultato, senza leggere da tastiera né stampare. Così si può riusare e provare più facilmente.  

### Overloading

Più metodi possono avere lo stesso nome se hanno **liste di parametri diverse** (numero, tipo o ordine dei tipi). Il compilatore sceglie il metodo in base agli argomenti.

```java
// File: Sovraccarico.java
public class Sovraccarico {

    static int somma(int a, int b) {
        return a + b;
    }

    static double somma(double a, double b) {
        return a + b;
    }

    static int somma(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        System.out.println(somma(2, 3));        // 5
        System.out.println(somma(2.5, 3));      // 5.5
        System.out.println(somma(1, 2, 3));     // 6
    }
}
```

Non si possono avere due metodi che differiscono solo per il tipo restituito. Le regole di scelta nei casi difficili sono trattate nell'approfondimento 901.

### Passaggio degli argomenti

In Java gli argomenti sono passati **sempre per valore**: il parametro riceve una **copia**.

```java
// File: PassaggioPrimitivi.java
public class PassaggioPrimitivi {

    static void incrementa(int n) {
        n++;                              // modifica solo la copia
    }

    static int incrementato(int n) {
        return n + 1;
    }

    public static void main(String[] args) {
        int x = 10;
        incrementa(x);
        System.out.println(x);            // 10
        x = incrementato(x);
        System.out.println(x);            // 11
    }
}
```

Per array e oggetti il valore copiato è il **riferimento**: vedi la sezione sugli array.

### Ricorsione

Un metodo può chiamare se stesso. Servono un **caso base**, che termina senza altre chiamate, e un **passo ricorsivo** che si avvicina al caso base.

```java
// File: Ricorsione.java
public class Ricorsione {

    static long fattoriale(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n negativo");
        }
        if (n <= 1) {
            return 1;                     // caso base
        }
        return n * fattoriale(n - 1);     // passo ricorsivo
    }

    public static void main(String[] args) {
        System.out.println(fattoriale(5));   // 120
    }
}
```

`throw new IllegalArgumentException(...)` segnala che il metodo ha ricevuto un argomento non accettabile e interrompe l'esecuzione del metodo. Le eccezioni si studiano nella lezione 010.

Se il caso base manca o non viene raggiunto si ottiene `StackOverflowError`.

## 2. Array

Un array è una sequenza di elementi **dello stesso tipo**, di **lunghezza fissa**, a cui si accede con un indice che parte da 0.

### Creazione e accesso

```text
int[] voti = new int[5];              // cinque elementi, tutti 0
int[] numeri = {4, 8, 15, 16, 23};    // elementi indicati subito
numeri[0] = 7;
int primo = numeri[0];
int ultimo = numeri[numeri.length - 1];
```

Gli elementi di un array creato con `new` hanno un valore iniziale: `0` per i numeri, `false` per i `boolean`, il carattere di codice 0 per i `char`, `null` per i riferimenti.

`length` indica il numero di elementi. Un indice fuori dall'intervallo da `0` a `length - 1` genera `ArrayIndexOutOfBoundsException`.

### Scorrere un array

```java
// File: Scansione.java
public class Scansione {
    public static void main(String[] args) {
        int[] numeri = {4, 8, 15};

        for (int i = 0; i < numeri.length; i++) {    // serve l'indice
            numeri[i] *= 2;
        }

        for (int n : numeri) {                       // for-each: solo i valori
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
```

Nel `for-each` la variabile `n` è una copia dell'elemento: assegnarle un valore non modifica l'array. Per modificare l'array o per usare la posizione serve il `for` con indice.

### Gli array sono riferimenti

La variabile di tipo array non contiene gli elementi: contiene il **riferimento** all'array. Assegnare una variabile a un'altra copia il riferimento, non gli elementi.

```java
// File: Riferimenti.java
import java.util.Arrays;

public class Riferimenti {

    static void azzeraPrimo(int[] dati) {
        dati[0] = 0;                         // modifica l'array del chiamante
    }

    static void sostituisci(int[] dati) {
        dati = new int[] {100, 200};         // cambia solo la variabile locale
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        int[] b = a;                         // stesso array
        int[] c = Arrays.copyOf(a, a.length); // nuovo array con gli stessi valori

        b[1] = 99;
        System.out.println(Arrays.toString(a));   // [1, 99, 3]
        System.out.println(Arrays.toString(c));   // [1, 2, 3]

        azzeraPrimo(a);
        System.out.println(Arrays.toString(a));   // [0, 99, 3]

        sostituisci(a);
        System.out.println(Arrays.toString(a));   // [0, 99, 3]
    }
}
```

Il metodo riceve una copia del riferimento. Può modificare l'oggetto a cui il riferimento punta, ma non può far puntare la variabile del chiamante a un altro oggetto.

Per lo stesso motivo `a == b` confronta i riferimenti. Per confrontare il contenuto si usa `Arrays.equals(a, b)`.

### La classe `Arrays`

La classe si importa con `import java.util.Arrays;`.

| Metodo | Effetto |
|---|---|
| `Arrays.toString(a)` | restituisce il contenuto come stringa |
| `Arrays.copyOf(a, n)` | nuovo array di lunghezza `n` con i primi elementi di `a` |
| `Arrays.equals(a, b)` | confronta il contenuto |
| `Arrays.fill(a, v)` | assegna `v` a tutti gli elementi |
| `Arrays.sort(a)` | ordina in modo crescente |
| `Arrays.binarySearch(a, v)` | cerca `v` in un array **già ordinato** |

### Algoritmi fondamentali

```java
// File: Algoritmi.java
import java.util.Arrays;

public class Algoritmi {

    /** Richiede un array con almeno un elemento. */
    static int massimo(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        return max;
    }

    /** Richiede un array con almeno un elemento. */
    static double media(int[] a) {
        int somma = 0;
        for (int n : a) {
            somma += n;
        }
        return (double) somma / a.length;
    }

    /** Ricerca lineare: restituisce la posizione, oppure -1. */
    static int posizione(int[] a, int cercato) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == cercato) {
                return i;
            }
        }
        return -1;
    }

    /** Ricerca binaria: l'array deve essere ordinato. */
    static int ricercaBinaria(int[] a, int cercato) {
        int inizio = 0;
        int fine = a.length - 1;
        while (inizio <= fine) {
            int centro = inizio + (fine - inizio) / 2;
            if (a[centro] == cercato) {
                return centro;
            } else if (a[centro] < cercato) {
                inizio = centro + 1;
            } else {
                fine = centro - 1;
            }
        }
        return -1;
    }

    static void bubbleSort(int[] a) {
        boolean scambiato = true;
        for (int passata = 0; passata < a.length - 1 && scambiato; passata++) {
            scambiato = false;
            for (int j = 0; j < a.length - 1 - passata; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                    scambiato = true;
                }
            }
        }
    }

    public static void main(String[] args) {
        int[] dati = {7, 2, 9, 4, 5};
        System.out.println(massimo(dati));              // 9
        System.out.println(media(dati));                // 5.4
        System.out.println(posizione(dati, 4));         // 3
        bubbleSort(dati);
        System.out.println(Arrays.toString(dati));      // [2, 4, 5, 7, 9]
        System.out.println(ricercaBinaria(dati, 7));    // 3
    }
}
```

La ricerca lineare controlla gli elementi uno per uno: nel caso peggiore ne esamina `n`. La ricerca binaria dimezza ogni volta l'intervallo: ne esamina circa log₂ `n`, ma richiede un array ordinato.

Il *bubble sort* è utile per capire l'ordinamento. Nei programmi reali si usa `Arrays.sort`.

Un array può contenere più valori di quelli realmente usati. In questo caso si tiene un contatore degli elementi occupati, e i cicli arrivano fino al contatore e non a `length`.

### Array a due dimensioni

Una matrice in Java è un array di array. Le righe possono avere lunghezze diverse.

```java
// File: Matrici.java
public class Matrici {
    public static void main(String[] args) {
        int[][] matrice = new int[3][4];             // 3 righe, 4 colonne
        int[][] voti = { {6, 7}, {8}, {5, 9, 7} };   // righe di lunghezza diversa

        for (int r = 0; r < matrice.length; r++) {
            for (int c = 0; c < matrice[r].length; c++) {
                matrice[r][c] = r * c;
            }
        }
        System.out.println(matrice[2][3]);           // 6

        for (int[] riga : voti) {
            int somma = 0;
            for (int v : riga) {
                somma += v;
            }
            System.out.println(somma);
        }
    }
}
```

`matrice.length` è il numero di righe, `matrice[r].length` il numero di elementi della riga `r`.

### Gli argomenti di `main`

Il parametro `String[] args` contiene gli argomenti scritti nella riga di comando.

```java
// File: Argomenti.java
public class Argomenti {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java Argomenti <a> <b>");
            return;
        }
        int a = Integer.parseInt(args[0]);
        int b = Integer.parseInt(args[1]);
        System.out.println(a + b);
    }
}
```

`java Argomenti 3 4` stampa `7`.

## 3. Stringhe

`String` è una classe: una variabile `String` contiene un riferimento a un oggetto.

### Immutabilità

Un oggetto `String` **non può essere modificato**. I metodi che sembrano modificarlo restituiscono una stringa nuova.

```java
// File: Immutabili.java
public class Immutabili {
    public static void main(String[] args) {
        String s = "ciao";
        s.toUpperCase();                 // il risultato va perso
        System.out.println(s);           // ciao
        s = s.toUpperCase();             // s fa riferimento alla nuova stringa
        System.out.println(s);           // CIAO
    }
}
```

### Metodi principali

| Metodo | Con `s = "Java 21"` | Risultato |
|---|---|---|
| `length()` | `s.length()` | `7` |
| `charAt(i)` | `s.charAt(0)` | `'J'` |
| `substring(i)` | `s.substring(5)` | `"21"` |
| `substring(i, f)` | `s.substring(0, 4)` | `"Java"` (la posizione `f` è esclusa) |
| `indexOf(x)` | `s.indexOf("a")` | `1` (`-1` se assente) |
| `contains(x)` | `s.contains("va")` | `true` |
| `startsWith(x)`, `endsWith(x)` | `s.startsWith("Ja")` | `true` |
| `toUpperCase()`, `toLowerCase()` | `s.toLowerCase()` | `"java 21"` |
| `replace(a, b)` | `s.replace("21", "25")` | `"Java 25"` |
| `split(sep)` | `s.split(" ")` | `{"Java", "21"}` |
| `isEmpty()`, `isBlank()` | `"  ".isBlank()` | `true` |
| `strip()` | `"  a  ".strip()` | `"a"` |
| `String.join(sep, parti...)` | `String.join("-", "a", "b")` | `"a-b"` |

L'argomento di `split` è un'**espressione regolare**: alcuni caratteri, come `.` e `|`, hanno un significato speciale e vanno scritti come `"\\."` e `"\\|"`.

Per convertire: `Integer.parseInt("42")`, `Double.parseDouble("3.5")` (con il punto) e `String.valueOf(42)`. Se il testo non è un numero valido, i metodi `parse` generano `NumberFormatException`.

### Confrontare le stringhe

- `==` controlla se due riferimenti indicano **lo stesso oggetto**;  
- `equals` controlla se due stringhe hanno **lo stesso contenuto**;  
- `equalsIgnoreCase` ignora la differenza tra maiuscole e minuscole;  
- `compareTo` confronta secondo l'ordine dei codici dei caratteri: restituisce un numero negativo, zero o positivo.  

```java
// File: Confronti.java
public class Confronti {
    public static void main(String[] args) {
        String a = "ciao";
        String b = new String("ciao");

        System.out.println(a == b);                    // false
        System.out.println(a.equals(b));               // true
        System.out.println(a.compareTo("zaino") < 0);  // true
        System.out.println("Zaino".compareTo("ape") < 0); // true: le maiuscole vengono prima
    }
}
```

A volte `==` tra stringhe uguali restituisce `true`, perché Java riusa gli oggetti delle stringhe scritte nel codice. Non ci si deve basare su questo: per il contenuto usare sempre `equals`.

### `char` e caratteri

Un `char` è anche un valore numerico, quindi si possono fare confronti e calcoli: `c >= 'a' && c <= 'z'`, oppure `c - '0'` per ottenere il valore di una cifra. La classe `Character` offre metodi come `isDigit`, `isLetter`, `isWhitespace`, `toUpperCase`.

### `StringBuilder`

Costruire una stringa con molte concatenazioni in un ciclo crea ogni volta nuovi oggetti. `StringBuilder` contiene una sequenza di caratteri **modificabile**.

```java
// File: Costruttore.java
public class Costruttore {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 5; i++) {
            sb.append(i);
            if (i < 5) {
                sb.append(", ");
            }
        }
        System.out.println(sb.toString());     // 1, 2, 3, 4, 5
        System.out.println(sb.reverse());      // 5 ,4 ,3 ,2 ,1
    }
}
```

Metodi utili: `append`, `insert`, `deleteCharAt`, `setCharAt`, `reverse`, `length`, `toString`. Per una concatenazione semplice, `+` va benissimo.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| `i <= a.length` | `ArrayIndexOutOfBoundsException` | usare `i < a.length` |
| `a.length()` per un array, oppure `s.length` per una stringa | errore di compilazione | array: `length`; stringa: `length()` |
| massimo inizializzato a `0` | risultato sbagliato se tutti i valori sono negativi | inizializzare con `a[0]` |
| copiare un array con `b = a` | le due variabili indicano lo stesso array | usare `Arrays.copyOf` |
| stampare un array con `println(a)` | compare un testo come `[I@1b6d3586` | usare `Arrays.toString(a)` |
| confrontare stringhe con `==` | risultato sbagliato con dati letti in esecuzione | usare `equals` |
| ignorare il risultato di un metodo di `String` | la stringa non cambia | assegnare il risultato |
| chiamare un metodo senza usare il valore restituito | il calcolo va perso | assegnare o usare il risultato |
| calcolare la media di un array vuoto | `NaN`, oppure divisione per zero | controllare `length` |

## Domande di verifica

1. Qual è la differenza tra parametro e argomento?  
2. Perché un metodo non può scambiare due variabili `int` del chiamante?  
3. Perché un metodo può modificare gli elementi di un array ricevuto come parametro?  
4. Due metodi `int leggi()` e `double leggi()` possono stare nella stessa classe?  
5. Quali valori contiene un array appena creato con `new String[3]`?  
6. Quando si può usare la ricerca binaria?  
7. Che cosa stampa il codice `String s = "abc"; s.concat("d"); System.out.println(s);`?  
8. Quando è preferibile usare `StringBuilder`?  

## Esercizi

Le soluzioni sono in `003_metodi_array_stringhe_soluzioni.md`.

### Base

- **E003.1** Scrivere il metodo `int massimoTra(int a, int b)` e usarlo per scrivere `int massimoTra(int a, int b, int c)`.  
- **E003.2** Scrivere due metodi senza parametri, `saluta` e `congedati`, e chiamarli dal `main`.  
- **E003.3** Creare un array di interi e stampare i suoi elementi, uno per riga.  
- **E003.4** Scrivere un metodo che restituisce la somma degli elementi di un array. Deve funzionare anche con un array vuoto.  
- **E003.5** Scrivere un metodo che conta quante vocali non accentate ci sono in una stringa.  

### Intermedio

- **E003.6** Scrivere un metodo che restituisce un **nuovo** array con gli elementi in ordine inverso, senza modificare l'originale.  
- **E003.7** Scrivere un metodo che dice se una stringa è palindroma, ignorando maiuscole, spazi e punteggiatura. Esempio: `"I topi non avevano nipoti"`.  
- **E003.8** Scrivere un metodo che restituisce il **secondo** valore più grande, diverso dal primo, di un array con almeno due valori diversi, senza ordinare l'array.  
- **E003.9** Data una matrice di voti (una riga per studente), calcolare la media di ogni studente e trovare la riga con la media più alta.  
- **E003.10** Scrivere la versione ricorsiva della somma degli elementi di un array.  

### Avanzato

- **E003.11** Scrivere un metodo che conta quante volte compare ciascuna lettera dalla `a` alla `z` in un testo, usando un array di 26 contatori.  
- **E003.12** Gestire un elenco di al massimo 100 voti con un array e un contatore. Realizzare con metodi distinti: aggiunta (che rifiuta voti non validi o elenco pieno), rimozione della prima occorrenza (compattando l'array), media e stampa.  
