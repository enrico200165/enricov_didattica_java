# Verifica PEI: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Cosa fa la parola `new`?  

```java
Cane c = new Cane();
```

Suggerimento: `new` in inglese significa "nuovo".  

A) Crea un nuovo oggetto.  
B) Cancella un oggetto.  
C) Stampa un messaggio.

### Risposta

**A**: crea un nuovo oggetto.

### Spiegazione

La parola `new` **crea** un nuovo oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pei_D01.java`

```java
public class Pei_D01 {
    static class Cane {
        String verso() { return "Bau"; }
    }

    public static void main(String[] args) {
        Cane c = new Cane();      // crea un oggetto
        System.out.println(c.verso());
    }
}
```

Output:

```text
Bau
```

---

## Domanda 2

### Testo

Il costruttore ha lo stesso nome della classe. Quale è il costruttore della classe Auto?  

Suggerimento: Cerca la riga con il nome `Auto`.  

A) `public vai()`  
B) `public Auto()`  (ha il nome della classe)  
C) `public stampa()`

### Risposta

**B**: `public Auto()`

### Spiegazione

Il costruttore ha lo **stesso nome della classe** (`Auto`) e **non ha un tipo di ritorno**, nemmeno `void`.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  

### Programma: `Pei_D02.java`

```java
public class Pei_D02 {
    static class Auto {
        public Auto() { }
    }

    public static void main(String[] args) {
        Auto x = new Auto();
        System.out.println("Oggetto creato");
    }
}
```

Output:

```text
Oggetto creato
```

---

## Domanda 3

### Testo

Quanti oggetti ci sono dopo queste due righe?  

```java
Contatore a = new Contatore(3);
Contatore b = a;
```

Suggerimento: La parola `new` compare una sola volta.  

A) Uno solo: `a` e `b` sono due nomi dello stesso oggetto.  
B) Due.  
C) Nessuno.

### Risposta

**A**: c'è **un solo oggetto**: `a` e `b` sono due nomi dello stesso oggetto.

### Spiegazione

`new` compare una volta, quindi si crea un oggetto. `b = a` copia il **riferimento**, non l'oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

### Programma: `Pei_D03.java`

```java
public class Pei_D03 {
    static class Contatore {
        private int valore;

        Contatore(int valore) { this.valore = valore; }

        Contatore(Contatore altro) { this.valore = altro.valore; }   // costruttore di copia

        int getValore() { return valore; }

        void setValore(int v) { valore = v; }
    }

    public static void main(String[] args) {
        Contatore a = new Contatore(3);
        Contatore b = a;
        System.out.println(a == b);          // true: stesso oggetto
        b.setValore(10);
        System.out.println(a.getValore());    // 10
    }
}
```

Output:

```text
true
10
```

---

## Domanda 4

### Testo

Quale riga confronta il contenuto di due stringhe `s` e `t`?  

Suggerimento: `equals` in inglese significa "è uguale a".  

A) `s = t`  (assegna, non confronta)  
B) `s == t`  (confronta se sono lo stesso oggetto)  
C) `s.equals(t)`  (confronta il contenuto)

### Risposta

**C**: `s.equals(t)`

### Spiegazione

`equals` confronta il **contenuto**. `==` controlla se sono **lo stesso oggetto**. `=` assegna un valore, non confronta.

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `Pei_D04.java`

```java
public class Pei_D04 {
    public static void main(String[] args) {
        String s = new String("ciao");
        String t = new String("ciao");
        System.out.println(s.equals(t));   // true: stesso contenuto
        System.out.println(s == t);        // false: oggetti diversi
    }
}
```

Output:

```text
true
false
```

---

## Domanda 5

### Testo

Il metodo `toString()` della classe Libro restituisce "Dune". Cosa stampa questa riga?  

```java
System.out.println(l);
```

Suggerimento: `println` chiama da solo `toString()`.  

A) toString  
B) Dune  
C) Niente

### Risposta

**B**: stampa **`Dune`**.

### Spiegazione

`println` chiama **da solo** il metodo `toString()` dell'oggetto e stampa il testo restituito.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  

### Programma: `Pei_D05.java`

```java
public class Pei_D05 {
    static class Libro {
        @Override
        public String toString() { return "Dune"; }
    }

    public static void main(String[] args) {
        Libro l = new Libro();
        System.out.println(l);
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

Quale riga crea una copia dell'oggetto `a`?  

Suggerimento: Per copiare si usa `new` con `a` fra parentesi.  

A) `Contatore b = new Contatore(a);`  (crea una copia)  
B) `Contatore b = a;`  (b è un altro nome per lo stesso oggetto)  
C) `Contatore b = 0;`  (non è una copia)

### Risposta

**A**: `Contatore b = new Contatore(a);`

### Spiegazione

Il **costruttore di copia**, chiamato con `new`, crea un **nuovo oggetto** con gli stessi dati. `b = a` invece non copia niente.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pei_D06.java`

```java
public class Pei_D06 {
    static class Contatore {
        private int valore;

        Contatore(int valore) { this.valore = valore; }

        Contatore(Contatore altro) { this.valore = altro.valore; }   // costruttore di copia

        int getValore() { return valore; }

        void setValore(int v) { valore = v; }
    }

    public static void main(String[] args) {
        Contatore a = new Contatore(3);
        Contatore b = new Contatore(a);       // copia
        b.setValore(10);
        System.out.println(a == b);            // false
        System.out.println(a.getValore());     // 3
        System.out.println(b.getValore());     // 10
    }
}
```

Output:

```text
false
3
10
```

---

## Domanda 7

### Testo

Cosa significa `extends` in questa riga?  

```java
class Cane extends Animale
```

Suggerimento: `extends` vuol dire "eredita da".  

A) Animale è un tipo di Cane.  
B) Cane è un tipo di Animale: eredita i suoi metodi.  
C) Cane e Animale sono la stessa cosa.

### Risposta

**B**: `Cane` è un tipo di `Animale`: eredita i suoi metodi.

### Spiegazione

`extends` significa **eredita da**: `Cane` è un tipo di `Animale` e può usare i metodi ereditati.

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `Pei_D07.java`

```java
public class Pei_D07 {
    static class Animale {
        void mangia() { System.out.println("mangia"); }
    }

    static class Cane extends Animale { }

    public static void main(String[] args) {
        Cane x = new Cane();
        x.mangia();          // metodo ereditato da Animale
    }
}
```

Output:

```text
mangia
```

---

## Domanda 8

### Testo

`Cane.verso()` stampa "Bau". Cosa stampa questo codice?  

```java
Animale a = new Cane();
a.verso();
```

Suggerimento: L'oggetto creato con `new` è un Cane.  

A) Niente  
B) Bau  
C) Un errore

### Risposta

**B**: stampa **`Bau`**.

### Spiegazione

La variabile è di tipo `Animale`, ma l'**oggetto** creato con `new` è un `Cane`: viene eseguito il metodo di `Cane`. Si chiama **polimorfismo**.

### Tutorial Oracle

- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `Pei_D08.java`

```java
public class Pei_D08 {
    static class Animale {
        void verso() { System.out.println("..."); }
    }

    static class Cane extends Animale {
        @Override
        void verso() { System.out.println("Bau"); }
    }

    public static void main(String[] args) {
        Animale a = new Cane();
        a.verso();
    }
}
```

Output:

```text
Bau
```

---

## Domanda 9

### Testo

Un attributo `private` si può usare direttamente fuori dalla sua classe?  

Suggerimento: `private` in inglese significa "privato".  

A) Sì, sempre.  
B) Sì, ma solo con `new`.  
C) No: si può usare solo dentro la sua classe.

### Risposta

**C**: **no**: si può usare solo dentro la sua classe.

### Spiegazione

`private` vuol dire che l'attributo si usa **solo dentro la classe** che lo dichiara. Dall'esterno si usa un metodo `public`, per esempio `getNome()`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  

### Programma: `Pei_D09.java`

```java
public class Pei_D09 {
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

Si può creare un oggetto di una classe `abstract` con `new`?  

Suggerimento: Una classe `abstract` è incompleta.  

A) No: una classe abstract è incompleta.  
B) Sì, sempre.  
C) Sì, ma solo se ha un costruttore.

### Risposta

**A**: **no**: una classe `abstract` è incompleta.

### Spiegazione

Una classe `abstract` è **incompleta**: non si può creare un oggetto con `new`. Si crea un oggetto di una **sottoclasse** completa.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `Pei_D10.java`

```java
public class Pei_D10 {
    abstract static class Animale {
        abstract String verso();
    }

    static class Cane extends Animale {
        @Override
        String verso() { return "Bau"; }
    }

    public static void main(String[] args) {
        // Animale a = new Animale();     // NON compila
        Animale a = new Cane();
        System.out.println(a.verso());
    }
}
```

Output:

```text
Bau
```

---

## Domanda 11

### Testo

Quale parola si usa quando una classe realizza un'interfaccia?  

```java
class Aquila ______ Volante
```

Suggerimento: È la parola che inizia con la lettera i.  

A) `extends`  
B) `abstract`  
C) `implements`

### Risposta

**C**: `implements`

### Spiegazione

Una classe **realizza** un'interfaccia con `implements` e deve scrivere i suoi metodi. `extends` si usa tra due classi.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  

### Programma: `Pei_D11.java`

```java
public class Pei_D11 {
    interface Volante {
        void vola();
    }

    static class Aquila implements Volante {
        @Override
        public void vola() { System.out.println("vola"); }
    }

    public static void main(String[] args) {
        Volante x = new Aquila();
        x.vola();
    }
}
```

Output:

```text
vola
```

---

## Domanda 12

### Testo

A cosa servono `try` e `catch`?  

```java
try {
    // istruzioni
} catch (Exception e) {
    // gestione dell'errore
}
```

Suggerimento: `try` in inglese significa "prova".  

A) A gestire un errore senza fermare il programma.  
B) A stampare dei numeri.  
C) A creare delle classi.

### Risposta

**A**: a gestire un errore senza fermare il programma.

### Spiegazione

Nel blocco `try` c'è il codice che **può** dare un errore. Se l'errore accade, si esegue il blocco `catch` e il programma **continua**.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `Pei_D12.java`

```java
public class Pei_D12 {
    public static void main(String[] args) {
        try {
            int x = 10 / 0;                     // errore
            System.out.println(x);
        } catch (Exception e) {
            System.out.println("Errore gestito");
        }
        System.out.println("Il programma continua");
    }
}
```

Output:

```text
Errore gestito
Il programma continua
```
