# 901 - Approfondimento: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. I parametri sono copie: scambiandole non cambiano le variabili del chiamante.  
2. In compilazione si sceglie la firma; in esecuzione l'implementazione.  
3. Il tipo dichiarato di `p` è `Padrone`, che non ha `nutri(Cane)`; e quel metodo non ridefinisce `nutri(Animale)`.  
4. Prima il widening, poi boxing e unboxing, infine i varargs.  
5. Quando tra i metodi applicabili non ce n'è uno più specifico di tutti gli altri.  
6. Il codice ereditato è stato compilato in `Figura`, dove `this` ha tipo statico `Figura`.  
7. In ogni classe `this` ha il tipo di quella classe, che permette di scegliere l'overload corretto.  
8. La simmetria il 22, la transitività il 23.  

## E901.1

```java
// File: ParametriArray.java
import java.util.Arrays;

public class ParametriArray {
    static void modifica(int[] a) {
        a[0] = 99;
    }

    static void riassegna(int[] a) {
        a = new int[] {0, 0};
    }

    public static void main(String[] args) {
        int[] dati = {1, 2};
        modifica(dati);
        System.out.println(Arrays.toString(dati));   // [99, 2]
        riassegna(dati);
        System.out.println(Arrays.toString(dati));   // [99, 2]
    }
}
```

## E901.2

```java
// File: Combinazioni.java
public class Combinazioni {
    static class A {
        String f(A x) {
            return "A.f(A)";
        }
    }

    static class B extends A {
        @Override
        String f(A x) {
            return "B.f(A)";
        }

        String f(B x) {
            return "B.f(B)";
        }
    }

    public static void main(String[] args) {
        A a = new B();
        B b = new B();
        A argA = new B();
        B argB = new B();

        System.out.println(a.f(argA));   // B.f(A)
        System.out.println(a.f(argB));   // B.f(A): in A esiste solo f(A)
        System.out.println(b.f(argA));   // B.f(A)
        System.out.println(b.f(argB));   // B.f(B)
    }
}
```

## E901.3

Per un nuovo operatore basta una nuova classe `implements Visitatore`, con un metodo per ogni animale. Per un nuovo animale occorre creare la classe con il metodo `accetta`, aggiungere un metodo `visita` all'interfaccia `Visitatore` e implementarlo in **tutti** gli operatori. Il compilatore segnala quelli mancanti. Lo schema è quindi comodo quando le classi visitate sono stabili e si aggiungono spesso operazioni.

## E901.4

```java
// File: SimmetriaCorretta.java
public class SimmetriaCorretta {
    record Punto(int x, int y) {
    }

    record PuntoColorato(Punto punto, String colore) {
    }

    public static void main(String[] args) {
        Punto p = new Punto(1, 2);
        PuntoColorato pc = new PuntoColorato(new Punto(1, 2), "rosso");
        System.out.println(p.equals(pc));          // false
        System.out.println(pc.equals(p));          // false
        System.out.println(p.equals(pc.punto()));  // true
    }
}
```
