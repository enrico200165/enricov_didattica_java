# Verifica PDP 1: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Cosa fa questa riga di codice?  

```java
Persona p = new Persona("Anna");
```

Suggerimento: La parola `new` crea un oggetto.  

A) Crea un oggetto Persona e la variabile `p` lo indica.  
B) Cancella un oggetto Persona.  
C) Non fa nulla: è solo un commento.

### Risposta

**A**: crea un oggetto `Persona` e la variabile `p` lo indica.

### Spiegazione

La parola `new` **crea** un oggetto. La variabile **indica** (fa riferimento a) quell'oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pdp1_D01.java`

```java
public class Pdp1_D01 {
    static class Persona {
        String nome;

        Persona(String nome) { this.nome = nome; }
    }

    public static void main(String[] args) {
        Persona x = new Persona("Anna");      // crea un oggetto
        System.out.println(x.nome);
    }
}
```

Output:

```text
Anna
```

---

## Domanda 2

### Testo

Quale è il costruttore corretto della classe Cane?  

Suggerimento: Il costruttore ha lo stesso nome della classe e non ha `void` davanti.  

A) `public void Cane(String nome)`  (con void non è un costruttore)  
B) `public cucciolo(String nome)`  (il nome è diverso da quello della classe)  
C) `public Cane(String nome)`  (stesso nome della classe, senza void)

### Risposta

**C**: `public Cane(String nome)`

### Spiegazione

Il costruttore ha lo **stesso nome della classe** (`Cane`) e **non ha un tipo di ritorno**, nemmeno `void`.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  

### Programma: `Pdp1_D02.java`

```java
public class Pdp1_D02 {
    static class Cane {
        String valore;

        public Cane(String nome) { valore = nome; }
    }

    public static void main(String[] args) {
        Cane x = new Cane("Rex");
        System.out.println(x.valore);
    }
}
```

Output:

```text
Rex
```

---

## Domanda 3

### Testo

Quanti oggetti Contatore ci sono dopo queste due righe?  

```java
Contatore a = new Contatore(3);
Contatore b = a;
```

Suggerimento: La parola `new` compare una sola volta.  

A) Due oggetti: uno per ogni variabile.  
B) Un solo oggetto: `a` e `b` sono due nomi dello stesso oggetto.  
C) Nessun oggetto.

### Risposta

**B**: c'è **un solo oggetto**: `a` e `b` sono due nomi dello stesso oggetto.

### Spiegazione

`new` compare una volta, quindi si crea un oggetto. `b = a` copia il **riferimento**, non l'oggetto.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

### Programma: `Pdp1_D03.java`

```java
public class Pdp1_D03 {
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

Suggerimento: `==` confronta i riferimenti, `equals` confronta il contenuto.  

A) `s == t`  (confronta i riferimenti, cioè se sono lo stesso oggetto)  
B) `s = t`  (assegna `t` a `s`, non confronta)  
C) `s.equals(t)`  (confronta il contenuto delle stringhe)

### Risposta

**C**: `s.equals(t)`

### Spiegazione

`equals` confronta il **contenuto**. `==` controlla se sono **lo stesso oggetto**. `=` assegna un valore, non confronta.

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `Pdp1_D04.java`

```java
public class Pdp1_D04 {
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

La classe Libro ha un metodo `toString()` che restituisce il titolo "Dune". Cosa stampa questa riga?  

```java
System.out.println(l);
```

Suggerimento: `println` chiama da solo il metodo `toString()`.  

A) Dune  
B) Libro  
C) Un errore

### Risposta

**A**: stampa **`Dune`**.

### Spiegazione

`println` chiama **da solo** il metodo `toString()` dell'oggetto e stampa il testo restituito.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  

### Programma: `Pdp1_D05.java`

```java
public class Pdp1_D05 {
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

Suggerimento: In Java la copia non è automatica: per copiare si usa `new`.  

A) `Contatore b = a;`  (b è solo un altro nome per lo stesso oggetto)  
B) `Contatore b = copia(a);`  (il metodo `copia` non esiste)  
C) `Contatore b = new Contatore(a);`  (costruttore di copia: crea un nuovo oggetto uguale ad `a`)

### Risposta

**C**: `Contatore b = new Contatore(a);`

### Spiegazione

Il **costruttore di copia**, chiamato con `new`, crea un **nuovo oggetto** con gli stessi dati. `b = a` invece non copia niente.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `Pdp1_D06.java`

```java
public class Pdp1_D06 {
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

Suggerimento: `extends` vuol dire "estende", cioè "eredita da".  

A) Cane eredita da Animale (Cane è un tipo di Animale).  
B) Animale eredita da Cane.  
C) Cane e Animale non hanno nessun rapporto.

### Risposta

**A**: `Cane` eredita da `Animale`.

### Spiegazione

`extends` significa **eredita da**: `Cane` è un tipo di `Animale` e può usare i metodi ereditati.

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `Pdp1_D07.java`

```java
public class Pdp1_D07 {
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

`Animale.verso()` stampa "..." e `Cane.verso()` stampa "Bau". Cosa stampa questo codice?  

```java
Animale a = new Cane();
a.verso();
```

Suggerimento: Conta l'oggetto creato con `new`, cioè Cane.  

A) ...  
B) Un errore  
C) Bau

### Risposta

**C**: stampa **`Bau`**.

### Spiegazione

La variabile è di tipo `Animale`, ma l'**oggetto** creato con `new` è un `Cane`: viene eseguito il metodo di `Cane`. Si chiama **polimorfismo**.

### Tutorial Oracle

- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `Pdp1_D08.java`

```java
public class Pdp1_D08 {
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

Animale è una classe `abstract`. Perché questa riga non compila?  

```java
Animale a = new Animale();
```

Suggerimento: Una classe `abstract` è incompleta: non si può creare con `new`.  

A) Manca un punto e virgola.  
B) Una classe `abstract` non si può istanziare con `new`.  
C) Il nome Animale è troppo corto.

### Risposta

**B**: una classe `abstract` non si può istanziare con `new`.

### Spiegazione

Una classe `abstract` è **incompleta**: non si può creare un oggetto con `new`. Si crea un oggetto di una **sottoclasse** completa.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `Pdp1_D09.java`

```java
public class Pdp1_D09 {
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

## Domanda 10

### Testo

Cane estende Animale, che ha l'attributo `private String nome`. Può Cane usare `nome` direttamente?  

Suggerimento: `private` significa visibile solo dentro la classe che lo dichiara.  

A) Sì, sempre.  
B) Sì, ma solo con `new`.  
C) No: `private` è visibile solo in Animale; serve un metodo `public` come `getNome()`.

### Risposta

**C**: **no**: `nome` si vede solo in `Animale`; serve un metodo `public` come `getNome()`.

### Spiegazione

`private` vuol dire che l'attributo si usa **solo dentro la classe** che lo dichiara. Dall'esterno si usa un metodo `public`, per esempio `getNome()`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  

### Programma: `Pdp1_D10.java`

```java
public class Pdp1_D10 {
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

## Domanda 11

### Testo

Quale parola si usa quando una classe realizza un'interfaccia?  

```java
class Aquila ______ Volante
```

Suggerimento: `extends` si usa fra classi; per le interfacce si usa un'altra parola.  

A) `extends`  
B) `implements`  
C) `abstract`

### Risposta

**B**: `implements`

### Spiegazione

Una classe **realizza** un'interfaccia con `implements` e deve scrivere i suoi metodi. `extends` si usa tra due classi.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  

### Programma: `Pdp1_D11.java`

```java
public class Pdp1_D11 {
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

A cosa serve il blocco `catch`?  

```java
try {
    // istruzioni
} catch (Exception e) {
    // gestione dell'errore
}
```

Suggerimento: `try` prova ad eseguire il codice, `catch` gestisce l'errore.  

A) A creare una nuova classe.  
B) A gestire l'errore, se si verifica nel blocco `try`.  
C) A cancellare il programma.

### Risposta

**B**: a gestire l'errore, se accade nel blocco `try`.

### Spiegazione

Nel blocco `try` c'è il codice che **può** dare un errore. Se l'errore accade, si esegue il blocco `catch` e il programma **continua**.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `Pdp1_D12.java`

```java
public class Pdp1_D12 {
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
