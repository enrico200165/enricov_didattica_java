# 003 - Metodi, array e stringhe: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Il parametro è la variabile nella dichiarazione del metodo; l'argomento è il valore passato nella chiamata.  
2. Il metodo riceve copie dei valori.  
3. Riceve una copia del riferimento, che indica lo stesso array del chiamante.  
4. No: la firma è identica e il tipo restituito non ne fa parte.  
5. Tre valori `null`.  
6. Quando i dati sono ordinati secondo lo stesso criterio usato dalla ricerca.  
7. `abc`: `concat` restituisce una nuova stringa, che qui non viene usata.  
8. Quando una stringa si costruisce con molte modifiche successive, per esempio in un ciclo.  

## E003.1

```java
// File: Massimi.java
public class Massimi {

    static int massimoTra(int a, int b) {
        return a > b ? a : b;
    }

    static int massimoTra(int a, int b, int c) {
        return massimoTra(massimoTra(a, b), c);
    }

    public static void main(String[] args) {
        System.out.println(massimoTra(3, 9));
        System.out.println(massimoTra(-5, -2, -8));
    }
}
```

## E003.2

```java
// File: Saluti.java
public class Saluti {

    static void saluta() {
        System.out.println("Ciao!");
    }

    static void congedati() {
        System.out.println("Arrivederci!");
    }

    public static void main(String[] args) {
        saluta();
        congedati();
    }
}
```

## E003.3 e E003.4

```java
// File: SommaArray.java
public class SommaArray {

    static int somma(int[] a) {
        int totale = 0;
        for (int n : a) {
            totale += n;
        }
        return totale;
    }

    public static void main(String[] args) {
        int[] dati = {3, 7, 2, 9, 5};
        for (int n : dati) {
            System.out.println(n);
        }
        System.out.println("Somma: " + somma(dati));
        System.out.println("Somma di un array vuoto: " + somma(new int[0]));
    }
}
```

## E003.5

```java
// File: Vocali.java
public class Vocali {

    static int contaVocali(String testo) {
        int quante = 0;
        String minuscolo = testo.toLowerCase();
        for (int i = 0; i < minuscolo.length(); i++) {
            if ("aeiou".indexOf(minuscolo.charAt(i)) >= 0) {
                quante++;
            }
        }
        return quante;
    }

    public static void main(String[] args) {
        System.out.println(contaVocali("Programmazione"));   // 6
    }
}
```

## E003.6

```java
// File: Inverso.java
import java.util.Arrays;

public class Inverso {

    static int[] invertito(int[] a) {
        int[] risultato = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            risultato[i] = a[a.length - 1 - i];
        }
        return risultato;
    }

    public static void main(String[] args) {
        int[] dati = {1, 2, 3, 4};
        System.out.println(Arrays.toString(invertito(dati)));
        System.out.println(Arrays.toString(dati));
    }
}
```

## E003.7

```java
// File: Palindroma.java
public class Palindroma {

    static boolean isPalindroma(String testo) {
        StringBuilder pulito = new StringBuilder();
        for (int i = 0; i < testo.length(); i++) {
            char c = testo.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                pulito.append(Character.toLowerCase(c));
            }
        }
        String diritto = pulito.toString();
        String rovesciato = pulito.reverse().toString();
        return diritto.equals(rovesciato);
    }

    public static void main(String[] args) {
        System.out.println(isPalindroma("I topi non avevano nipoti"));   // true
        System.out.println(isPalindroma("Java"));                        // false
    }
}
```

`diritto` va calcolato prima di chiamare `reverse`, perché `reverse` modifica lo `StringBuilder`.

## E003.8

```java
// File: Secondo.java
public class Secondo {

    static int secondoMassimo(int[] a) {
        int primo = a[0];
        for (int n : a) {
            if (n > primo) {
                primo = n;
            }
        }

        boolean trovato = false;
        int secondo = 0;
        for (int n : a) {
            if (n != primo && (!trovato || n > secondo)) {
                secondo = n;
                trovato = true;
            }
        }

        if (!trovato) {
            throw new IllegalArgumentException("servono due valori diversi");
        }
        return secondo;
    }

    public static void main(String[] args) {
        System.out.println(secondoMassimo(new int[] {5, 9, 9, 2, 7}));   // 7
        System.out.println(secondoMassimo(new int[] {-4, -1, -9}));      // -4
    }
}
```

## E003.9

```java
// File: MedieStudenti.java
public class MedieStudenti {

    static double media(int[] voti) {
        int somma = 0;
        for (int v : voti) {
            somma += v;
        }
        return (double) somma / voti.length;
    }

    /** Richiede almeno una riga e righe non vuote. */
    static int rigaMigliore(int[][] voti) {
        int migliore = 0;
        for (int r = 1; r < voti.length; r++) {
            if (media(voti[r]) > media(voti[migliore])) {
                migliore = r;
            }
        }
        return migliore;
    }

    public static void main(String[] args) {
        int[][] voti = { {6, 7, 8}, {9, 8}, {5, 6, 7, 6} };
        for (int r = 0; r < voti.length; r++) {
            System.out.println("Studente " + r + ": " + media(voti[r]));
        }
        System.out.println("Migliore: " + rigaMigliore(voti));   // 1
    }
}
```

## E003.10

```java
// File: SommaRicorsiva.java
public class SommaRicorsiva {

    static int somma(int[] a, int da) {
        if (da == a.length) {
            return 0;
        }
        return a[da] + somma(a, da + 1);
    }

    public static void main(String[] args) {
        System.out.println(somma(new int[] {3, 7, 2}, 0));   // 12
    }
}
```

## E003.11

```java
// File: Frequenze.java
public class Frequenze {

    static int[] frequenze(String testo) {
        int[] conta = new int[26];
        for (char c : testo.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                conta[c - 'a']++;
            }
        }
        return conta;
    }

    public static void main(String[] args) {
        int[] conta = frequenze("Mamma mia");
        for (int i = 0; i < conta.length; i++) {
            if (conta[i] > 0) {
                System.out.println((char) ('a' + i) + ": " + conta[i]);
            }
        }
    }
}
```

## E003.12

Il metodo `aggiungi` restituisce il nuovo numero di elementi, perché non può modificare la variabile `quanti` del chiamante. Nella lezione 004 array e contatore diventeranno gli attributi di una classe.

```java
// File: Elenco.java
public class Elenco {

    static int aggiungi(int[] voti, int quanti, int voto) {
        if (quanti == voti.length || voto < 1 || voto > 10) {
            return quanti;
        }
        voti[quanti] = voto;
        return quanti + 1;
    }

    static int rimuovi(int[] voti, int quanti, int voto) {
        for (int i = 0; i < quanti; i++) {
            if (voti[i] == voto) {
                for (int j = i; j < quanti - 1; j++) {
                    voti[j] = voti[j + 1];
                }
                return quanti - 1;
            }
        }
        return quanti;
    }

    static double media(int[] voti, int quanti) {
        if (quanti == 0) {
            return 0;
        }
        int somma = 0;
        for (int i = 0; i < quanti; i++) {
            somma += voti[i];
        }
        return (double) somma / quanti;
    }

    static void stampa(int[] voti, int quanti) {
        for (int i = 0; i < quanti; i++) {
            System.out.print(voti[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] voti = new int[100];
        int quanti = 0;
        quanti = aggiungi(voti, quanti, 7);
        quanti = aggiungi(voti, quanti, 15);   // rifiutato
        quanti = aggiungi(voti, quanti, 4);
        quanti = aggiungi(voti, quanti, 9);
        quanti = rimuovi(voti, quanti, 4);
        stampa(voti, quanti);                  // 7 9
        System.out.println(media(voti, quanti));   // 8.0
    }
}
```

In `media` il valore 0 per un elenco vuoto è una convenzione scelta qui: chi usa il metodo deve conoscerla.
