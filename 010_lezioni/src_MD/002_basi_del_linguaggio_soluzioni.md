# 002 - Basi del linguaggio: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. `3`, `2`, `3.4`.  
2. `15 / 2` è calcolata tra interi e vale `7`; solo dopo il risultato è convertito in `double`.  
3. `A12`: da sinistra a destra, `"A" + 1` è la stringa `"A1"`.  
4. Il cast elimina la parte decimale (`2`), `Math.round` arrotonda (`3`).  
5. Si ha un overflow: il risultato è il minimo valore di un `int`, senza segnalazioni.  
6. `do-while` esegue il corpo almeno una volta.  
7. Se `n` vale 0 il primo operando è falso e `&&` non valuta il secondo.  
8. `nextInt()` non consuma il carattere di fine riga, e `nextLine()` legge ciò che resta della riga.  

## E002.1

```java
// File: TipiPrimitivi.java
public class TipiPrimitivi {
    public static void main(String[] args) {
        byte a = 10;
        short b = 200;
        int c = 3000;
        long d = 40_000L;
        float e = 3.14f;
        double f = 2.71828;
        char g = 'A';
        boolean h = true;

        System.out.println(a + " " + b + " " + c + " " + d);
        System.out.println(e + " " + f + " " + g + " " + h);
    }
}
```

## E002.2

```java
// File: Operazioni.java
public class Operazioni {
    public static void main(String[] args) {
        int a = 12;
        int b = 5;

        System.out.println("Somma: " + (a + b));
        System.out.println("Differenza: " + (a - b));
        System.out.println("Prodotto: " + (a * b));

        if (b == 0) {
            System.out.println("Divisione non possibile");
        } else {
            System.out.println("Quoziente: " + (a / b));
            System.out.println("Resto: " + (a % b));
            System.out.println("Con decimali: " + (double) a / b);
        }
    }
}
```

## E002.3

```java
// File: PariDispari.java
import java.util.Scanner;

public class PariDispari {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int n = tastiera.nextInt();
        System.out.println(n % 2 == 0 ? "Pari" : "Dispari");
    }
}
```

La condizione `n % 2 == 0` funziona anche con i negativi. La condizione `n % 2 == 1` per riconoscere i dispari invece no, perché per un dispari negativo il resto è `-1`.

## E002.4

```java
// File: Maggiorenne.java
import java.util.Scanner;

public class Maggiorenne {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        System.out.print("Anno di nascita: ");
        int nascita = tastiera.nextInt();
        System.out.print("Anno corrente: ");
        int corrente = tastiera.nextInt();

        if (nascita > corrente) {
            System.out.println("Dati non validi");
        } else if (corrente - nascita >= 18) {
            System.out.println("Compie almeno 18 anni");
        } else {
            System.out.println("Non compie ancora 18 anni");
        }
    }
}
```

## E002.5

```java
// File: Accesso.java
public class Accesso {
    public static void main(String[] args) {
        String ruolo = "docente";

        String accesso = switch (ruolo) {
            case "studente" -> "Accesso limitato";
            case "docente" -> "Accesso alle sezioni didattiche";
            case "amministratore" -> "Accesso completo";
            default -> "Ruolo non riconosciuto";
        };

        System.out.println(accesso);
    }
}
```

## E002.6

```java
// File: Conteggio.java
public class Conteggio {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }
    }
}
```

## E002.7

```java
// File: SommaNaturali.java
import java.util.Scanner;

public class SommaNaturali {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int n = tastiera.nextInt();

        if (n < 0) {
            System.out.println("Il valore non può essere negativo");
        } else {
            long somma = 0;
            for (int i = 1; i <= n; i++) {
                somma += i;
            }
            System.out.println("Somma: " + somma);
        }
    }
}
```

## E002.8

```java
// File: Durata.java
import java.util.Scanner;

public class Durata {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int totale = tastiera.nextInt();

        int ore = totale / 3600;
        int minuti = (totale % 3600) / 60;
        int secondi = totale % 60;

        System.out.println(ore + " h " + minuti + " min " + secondi + " s");
    }
}
```

## E002.9

```java
// File: Bisestile.java
import java.util.Scanner;

public class Bisestile {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int anno = tastiera.nextInt();

        boolean bisestile = (anno % 4 == 0 && anno % 100 != 0) || anno % 400 == 0;

        System.out.println(bisestile ? "Bisestile" : "Non bisestile");
    }
}
```

Casi di prova: 2024 sì, 2023 no, 1900 no, 2000 sì.

## E002.10

```java
// File: Pitagorica.java
public class Pitagorica {
    public static void main(String[] args) {
        for (int riga = 1; riga <= 10; riga++) {
            for (int colonna = 1; colonna <= 10; colonna++) {
                System.out.printf("%4d", riga * colonna);
            }
            System.out.println();
        }
    }
}
```

`%4d` riserva quattro caratteri a ogni numero.

## E002.11

```java
// File: SommaCifre.java
import java.util.Scanner;

public class SommaCifre {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int n = tastiera.nextInt();

        if (n < 0) {
            System.out.println("Il valore non può essere negativo");
        } else {
            int somma = 0;
            while (n > 0) {
                somma += n % 10;
                n /= 10;
            }
            System.out.println("Somma delle cifre: " + somma);
        }
    }
}
```

## E002.12

```java
// File: Indovina.java
import java.util.Random;
import java.util.Scanner;

public class Indovina {
    public static void main(String[] args) {
        Scanner tastiera = new Scanner(System.in);
        int segreto = new Random().nextInt(100) + 1;
        int tentativi = 0;
        int scelta;

        do {
            System.out.print("Numero da 1 a 100: ");
            scelta = tastiera.nextInt();
            tentativi++;

            if (scelta > segreto) {
                System.out.println("Troppo alto");
            } else if (scelta < segreto) {
                System.out.println("Troppo basso");
            }
        } while (scelta != segreto);

        System.out.println("Indovinato in " + tentativi + " tentativi");
    }
}
```

## E002.13

```java
// File: Fattoriale.java
public class Fattoriale {
    public static void main(String[] args) {
        long risultato = 1;
        for (int n = 1; n <= 22; n++) {
            risultato *= n;
            System.out.println(n + "! = " + risultato);
        }
    }
}
```

L'ultimo risultato corretto è `20!`. `21!` supera il massimo valore di un `long` e si ha un overflow: il valore stampato è sbagliato e il programma non segnala errori. Per numeri più grandi si può usare `java.math.BigInteger`.
