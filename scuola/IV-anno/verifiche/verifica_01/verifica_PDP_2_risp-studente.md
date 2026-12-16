# Verifica PDP 2: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Quale affermazione è vera?  

```java
class Gatto extends Animale
```

Suggerimento: `extends` vuol dire "eredita da".  

A) Animale eredita da Gatto.  
B) `extends` serve a creare un nuovo oggetto.  
C) Gatto eredita i metodi di Animale.

### Risposta

**C**: `Gatto` eredita i metodi di `Animale`.

### Spiegazione

`extends` significa **eredita da**: `Gatto` è un tipo di `Animale` e può usare i metodi ereditati.

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `Pdp2_D01.java`

```java
public class Pdp2_D01 {
    static class Animale {
        void mangia() { System.out.println("mangia"); }
    }

    static class Gatto extends Animale { }

    public static void main(String[] args) {
        Gatto x = new Gatto();
        x.mangia();          // metodo ereditato da Animale
    }
}
```

Output:

```text
mangia
```

---

## Domanda 2

### Testo

Quale riga stampa `true` se le stringhe `a` e `b` hanno lo stesso contenuto?  

Suggerimento: `equals` confronta il contenuto; `==` confronta i riferimenti.  

A) `System.out.println(a == b);`  (confronta i riferimenti)  
B) `System.out.println(a.equals(b));`  (confronta il contenuto)  
C) `System.out.println(a = b);`  (assegna, non confronta)

### Risposta

**B**: `System.out.println(a.equals(b));`

### Spiegazione

`equals` confronta il **contenuto**. `==` controlla se sono **lo stesso oggetto**. `=` assegna un valore, non confronta.

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `Pdp2_D02.java`

```java
public class Pdp2_D02 {
    public static void main(String[] args) {
        String a = new String("ciao");
        String b = new String("ciao");
        System.out.println(a.equals(b));   // true: stesso contenuto
        System.out.println(a == b);        // false: oggetti diversi
    }
}
```

Output:

```text
true
false
```

---

## Domanda 3

### Testo

Quale è il costruttore corretto della classe Auto?  

Suggerimento: Il costruttore ha lo stesso nome della classe e non ha `void` davanti.  

A) `public Auto(String marca)`  (stesso nome della classe, senza void)  
B) `public void Auto(String marca)`  (con void non è un costruttore)  
C) `public vai(String marca)`  (il nome è diverso da quello della classe)

### Risposta

**A**: `public Auto(String marca)`

### Spiegazione

Il costruttore ha lo **stesso nome della classe** (`Auto`) e **non ha un tipo di ritorno**, nemmeno `void`.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  

### Programma: `Pdp2_D03.java`

```java
public class Pdp2_D03 {
    static class Auto {
        String valore;

        public Auto(String marca) { valore = marca; }
    }

    public static void main(String[] args) {
        Auto x = new Auto("Rex");
        System.out.println(x.valore);
    }
}
```

Output:

```text
Rex
```

---

## Domanda 4

### Testo

Quanti litri ha `a` dopo queste righe?  

```java
Serbatoio a = new Serbatoio(5);
Serbatoio b = a;
b.setLitri(9);
```

Suggerimento: `a` e `b` indicano lo stesso oggetto.  

A) 5  
B) 0  
C) 9

### Risposta

**C**: `a` ha **9** litri.

### Spiegazione

`b = a` non crea un nuovo oggetto: `a` e `b` indicano **lo stesso** serbatoio. Modificandolo tramite `b`, il cambiamento si vede anche tramite `a`.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

### Programma: `Pdp2_D04.java`

```java
public class Pdp2_D04 {
    static class Serbatoio {
        private int litri;

        Serbatoio(int litri) { this.litri = litri; }

        int getLitri() { return litri; }

        void setLitri(int l) { litri = l; }
    }

    public static void main(String[] args) {
        Serbatoio a = new Serbatoio(5);
        Serbatoio b = a;
        b.setLitri(9);
        System.out.println(a.getLitri());
    }
}
```

Output:

```text
9
```

---

## Domanda 5

### Testo

Cosa fa questa riga di codice?  

```java
Libro l = new Libro("Dune");
```

Suggerimento: La parola `new` crea un oggetto.  

A) Cancella un oggetto Libro.  
B) Crea un oggetto Libro e la variabile `l` lo indica.  
C) Non fa nulla: è solo un commento.

### Risposta

**B**: crea un oggetto `Libro` e la variabile `l` lo indica.

### Spiegazione

La parola `new` **crea** un oggetto. La variabile **indica** (fa riferimento a) quell'oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pdp2_D05.java`

```java
public class Pdp2_D05 {
    static class Libro {
        String nome;

        Libro(String nome) { this.nome = nome; }
    }

    public static void main(String[] args) {
        Libro x = new Libro("Dune");      // crea un oggetto
        System.out.println(x.nome);
    }
}
```

Output:

```text
Dune
```

---

## Domanda 6

### Testo

`Animale.verso()` stampa "..." e `Gatto.verso()` stampa "Miao". Cosa stampa questo codice?  

```java
Animale a = new Gatto();
a.verso();
```

Suggerimento: Conta l'oggetto creato con `new`, cioè Gatto.  

A) Miao  
B) ...  
C) Un errore

### Risposta

**A**: stampa **`Miao`**.

### Spiegazione

La variabile è di tipo `Animale`, ma l'**oggetto** creato con `new` è un `Gatto`: viene eseguito il metodo di `Gatto`. Si chiama **polimorfismo**.

### Tutorial Oracle

- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `Pdp2_D06.java`

```java
public class Pdp2_D06 {
    static class Animale {
        void verso() { System.out.println("..."); }
    }

    static class Gatto extends Animale {
        @Override
        void verso() { System.out.println("Miao"); }
    }

    public static void main(String[] args) {
        Animale a = new Gatto();
        a.verso();
    }
}
```

Output:

```text
Miao
```

---

## Domanda 7

### Testo

La classe Gatto ha un metodo `toString()` che restituisce il nome "Tom". Cosa stampa questa riga?  

```java
System.out.println(g);
```

Suggerimento: `println` chiama da solo il metodo `toString()`.  

A) Tom  
B) Gatto  
C) Un errore

### Risposta

**A**: stampa **`Tom`**.

### Spiegazione

`println` chiama **da solo** il metodo `toString()` dell'oggetto e stampa il testo restituito.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  

### Programma: `Pdp2_D07.java`

```java
public class Pdp2_D07 {
    static class Gatto {
        @Override
        public String toString() { return "Tom"; }
    }

    public static void main(String[] args) {
        Gatto g = new Gatto();
        System.out.println(g);
    }
}
```

Output:

```text
Tom
```

---

## Domanda 8

### Testo

Quale riga NON crea un nuovo oggetto?  

Suggerimento: Un nuovo oggetto si crea solo con `new`.  

A) `Auto b = new Auto("Fiat");`  (nuovo oggetto)  
B) `Auto b = new Auto(a);`  (costruttore di copia: nuovo oggetto)  
C) `Auto b = a;`  (b è solo un altro nome per lo stesso oggetto)

### Risposta

**C**: `Auto b = a;`

### Spiegazione

Un nuovo oggetto si crea **solo con `new`**. `b = a` copia il riferimento: `b` è un altro nome per lo stesso oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pdp2_D08.java`

```java
public class Pdp2_D08 {
    static class Auto {
        String marca;

        Auto(String marca) { this.marca = marca; }

        Auto(Auto altra) { this.marca = altra.marca; }
    }

    public static void main(String[] args) {
        Auto a = new Auto("Fiat");
        Auto b = a;                     // nessun nuovo oggetto
        Auto c = new Auto(a);           // nuovo oggetto
        System.out.println(a == b);     // true
        System.out.println(a == c);     // false
    }
}
```

Output:

```text
true
false
```

---

## Domanda 9

### Testo

Animale ha l'attributo `private String nome`. Il metodo `f` di Cane (che estende Animale) compila?  

```java
class Cane extends Animale {
    void f() { nome = "Rex"; }
}
```

Suggerimento: `private` non si vede nelle sottoclassi.  

A) No: `nome` è private in Animale.  
B) Sì, sempre.  
C) Sì, ma solo se `f` è `public`.

### Risposta

**A**: **no, non compila**: `nome` è `private` in `Animale`.

### Spiegazione

`private` vuol dire che l'attributo si usa **solo dentro la classe** che lo dichiara. Dall'esterno si usa un metodo `public`, per esempio `getNome()`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  

### Programma: `Pdp2_D09.java`

```java
public class Pdp2_D09 {
    static class Animale {
        private String nome = "Rex";

        public String getNome() { return nome; }
    }

    static class Cane extends Animale {
        void f() {
            // nome = "Fido";                 // NON compila: nome è private
            System.out.println(getNome());   // corretto: metodo public
        }
    }

    public static void main(String[] args) {
        new Cane().f();
    }
}
```

Output:

```text
Rex
```

---

## Domanda 10

### Testo

Quale metodo `abstract` è scritto correttamente?  

Suggerimento: Un metodo `abstract` non ha corpo e finisce con `;`.  

A) `abstract void verso() = 0;`  (questa è sintassi del C++)  
B) `abstract void verso() { }`  (ha un corpo)  
C) `abstract void verso();`  (senza corpo, termina con `;`)

### Risposta

**C**: `abstract void verso();`

### Spiegazione

Un metodo `abstract` **non ha il corpo** (niente graffe) e finisce con `;`. La classe che lo contiene deve essere `abstract`.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `Pdp2_D10.java`

```java
public class Pdp2_D10 {
    abstract static class Animale {
        abstract void verso();
    }

    static class Gatto extends Animale {
        @Override
        void verso() { System.out.println("Miao"); }
    }

    public static void main(String[] args) {
        new Gatto().verso();
    }
}
```

Output:

```text
Miao
```

---

## Domanda 11

### Testo

Quale riga è corretta per una classe Pesce che realizza l'interfaccia Nuotatore?  

Suggerimento: `extends` si usa fra classi; per le interfacce si usa `implements`.  

A) `class Pesce implements Nuotatore`  (parola corretta per le interfacce)  
B) `class Pesce extends Nuotatore`  (extends è per le classi)  
C) `class Pesce interface Nuotatore`  (questa riga non è valida)

### Risposta

**A**: `class Pesce implements Nuotatore`

### Spiegazione

Una classe **realizza** un'interfaccia con `implements` e deve scrivere i suoi metodi. `extends` si usa tra due classi.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  

### Programma: `Pdp2_D11.java`

```java
public class Pdp2_D11 {
    interface Nuotatore {
        void nuota();
    }

    static class Pesce implements Nuotatore {
        @Override
        public void nuota() { System.out.println("nuota"); }
    }

    public static void main(String[] args) {
        Nuotatore x = new Pesce();
        x.nuota();
    }
}
```

Output:

```text
nuota
```

---

## Domanda 12

### Testo

Quando viene eseguito il blocco `finally`?  

```java
try {
    // istruzioni
} finally {
    // alla fine
}
```

Suggerimento: `finally` significa "alla fine", in ogni caso.  

A) Solo se c'è un errore.  
B) Sempre: sia se c'è un errore sia se non c'è.  
C) Mai.

### Risposta

**B**: **sempre**: sia se c'è un errore, sia se non c'è.

### Spiegazione

`finally` significa "alla fine": nel normale funzionamento del programma il blocco è eseguito sempre, quando si esce dal `try`.

### Tutorial Oracle

- The finally Block: <https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html>  

### Programma: `Pdp2_D12.java`

```java
public class Pdp2_D12 {
    static void prova(int divisore) {
        try {
            System.out.println(10 / divisore);
        } catch (ArithmeticException e) {
            System.out.println("errore");
        } finally {
            System.out.println("finally");
        }
    }

    public static void main(String[] args) {
        prova(2);     // senza errore
        prova(0);     // con errore
    }
}
```

Output:

```text
5
finally
errore
finally
```
