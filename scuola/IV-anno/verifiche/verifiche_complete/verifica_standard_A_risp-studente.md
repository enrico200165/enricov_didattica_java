# Verifica standard A: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Data la classe `Persona`, il seguente frammento compila?  

```java
class Persona {
    private String nome, cognome;
    public Persona(String nome, String cognome) {
        this.nome = nome;
        this.cognome = cognome;
    }
}
// nel main:
Persona p = Persona("Mario", "Bianchi");
```

A) Compila con la seguente modifica: ______________________________  
B) Compila così com'è.  
C) Non compila in nessun caso.

### Risposta

**A** (compila con una modifica): scrivere `new Persona("Mario", "Bianchi")`.

### Spiegazione

In Java un costruttore si invoca **solo** con `new`. Senza `new`, la scrittura `Persona(...)` è la chiamata a un metodo di nome `Persona`, che non esiste: il compilatore segnala `cannot find symbol`. In C++ la forma senza `new` è lecita, in Java no.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdA_D01.java`

```java
public class StdA_D01 {
    static class Persona {
        private String nome;
        private String cognome;

        public Persona(String nome, String cognome) {
            this.nome = nome;
            this.cognome = cognome;
        }

        @Override
        public String toString() {
            return nome + " " + cognome;
        }
    }

    public static void main(String[] args) {
        // Persona x = Persona("Mario", "Bianchi");     // NON compila: cannot find symbol
        Persona x = new Persona("Mario", "Bianchi");
        System.out.println(x);
    }
}
```

Output:

```text
Mario Bianchi
```

---

## Domanda 2

### Testo

Cosa accade eseguendo l'istruzione `System.out.println(somma(a, 4));`?  

```java
static int somma(int[] v, int n) {
    int s = 0;
    for (int i = 0; i < n; i++) s += v[i];
    return s;
}
// nel main:
int[] a = {1, 2, 3};
System.out.println(somma(a, 4));
```

### Risposta

Si verifica un **errore durante l'esecuzione** (`ArrayIndexOutOfBoundsException`) e il risultato **non viene stampato**.

### Spiegazione

Il codice compila, ma l'array ha 3 elementi (indici da 0 a 2) mentre viene passato `n = 4`. Quando `i` vale 3, l'accesso `v[3]` è fuori dai limiti: Java controlla ogni indice e lancia l'eccezione, quindi non restituisce un valore casuale. Poiché l'eccezione nasce dentro il metodo, `println` non viene mai eseguita. Il parametro `n` è inutile: si usa `v.length`.

### Tutorial Oracle

- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdA_D02.java`

```java
public class StdA_D02 {
    static int somma(int[] v, int n) {
        int s = 0;
        for (int i = 0; i < n; i++) s += v[i];
        return s;
    }

    // versione corretta: la lunghezza si chiede all'array
    static int sommaCorretto(int[] v) {
        int s = 0;
        for (int i = 0; i < v.length; i++) s += v[i];
        return s;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        try {
            System.out.println(somma(a, 4));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Errore: " + e.getMessage());   // senza try il programma terminerebbe
        }
        System.out.println("Versione corretta: " + sommaCorretto(a));
    }
}
```

Output:

```text
Errore: Index 3 out of bounds for length 3
Versione corretta: 6
```

---

## Domanda 3

### Testo

Cosa stampa il seguente frammento?  

```java
String s = "ciao";
String t = new String(s);
String u = s;
System.out.println((s == t) + " " + (s == u) + " " + s.equals(t));
```

### Risposta

Stampa **`false true true`**.

### Spiegazione

`t` è un oggetto nuovo con lo stesso contenuto di `s` (`s == t` è `false`, `equals` è `true`); `u` è un alias di `s` (`true`). `==` tra oggetti controlla se sono **lo stesso oggetto**; `equals` di `String` confronta il **contenuto**. `new String(...)` crea sempre un oggetto nuovo; un'assegnazione tra variabili copia solo il riferimento (alias).

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `StdA_D03.java`

```java
public class StdA_D03 {
    public static void main(String[] args) {
        String s = "ciao";
        String t = new String(s);
        String u = s;
        System.out.println((s == t) + " " + (s == u) + " " + s.equals(t));
    }
}
```

Output:

```text
false true true
```

---

## Domanda 4

### Testo

Cosa stampa il seguente frammento?  

```java
class Punto {
    int x, y;
    Punto(int x, int y) { this.x = x; this.y = y; }
    public boolean equals(Punto p) { return x == p.x && y == p.y; }
}
// nel main:
Punto p1 = new Punto(1, 2);
Punto p2 = new Punto(1, 2);
Object o = p2;
System.out.println(p1.equals(p2) + " " + p1.equals(o));
```

### Risposta

Stampa **`true false`**.

### Spiegazione

`p1.equals(p2)`: l'argomento è dichiarato `Punto`, si usa `equals(Punto)` e il risultato è `true`. `p1.equals(o)`: l'argomento è dichiarato `Object`, si usa `equals(Object)` ereditato da `Object`, che confronta i riferimenti: `false`. Il metodo `equals(Punto ...)` ha un parametro di tipo `Punto`: è un **overload**, non un override di `equals(Object)`. Il compilatore sceglie il metodo guardando i **tipi dichiarati** del ricevente e dell'argomento. Con `@Override` l'errore sarebbe stato segnalato in compilazione.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdA_D04.java`

```java
public class StdA_D04 {
    static class Punto {
        int x, y;

        Punto(int x, int y) { this.x = x; this.y = y; }

        // come nella verifica: OVERLOAD, non override
        public boolean equals(Punto o) { return x == o.x && y == o.y; }
    }

    // versione corretta: override di equals(Object)
    static class PuntoCorretto {
        int x, y;

        PuntoCorretto(int x, int y) { this.x = x; this.y = y; }

        @Override
        public boolean equals(Object o) {
            return o instanceof PuntoCorretto c && x == c.x && y == c.y;
        }

        @Override
        public int hashCode() { return 31 * x + y; }
    }

    public static void main(String[] args) {
        Punto p1 = new Punto(1, 2);
        Punto p2 = new Punto(1, 2);
        Object o = p2;
        System.out.println(p1.equals(p2) + " " + p1.equals(o));

        Object copia = new PuntoCorretto(1, 2);
        System.out.println("Corretto: " + new PuntoCorretto(1, 2).equals(copia));
    }
}
```

Output:

```text
true false
Corretto: true
```

---

## Domanda 5

### Testo

Il seguente codice compila?  

```java
abstract class Animale {
    abstract void verso() { System.out.println("..."); }
}
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): sostituire il corpo con `;`, cioè `abstract void verso();` (in alternativa si toglie `abstract` dal metodo).

### Spiegazione

Un metodo `abstract` non può avere un corpo: il compilatore segnala `abstract methods cannot have a body`. La forma `= 0;` è C++ e non è valida in Java.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `StdA_D05.java`

```java
public class StdA_D05 {
    abstract static class Animale {
        abstract void verso();                 // senza corpo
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

## Domanda 6

### Testo

Cosa stampa il seguente frammento?  

```java
class Libro {
    private String titolo;
    public Libro(String t) { titolo = t; }
    public String toString() { return "Libro " + titolo; }
}
class Romanzo extends Libro {
    public Romanzo(String t) { super(t); }
    public String toString() { return super.toString() + "!"; }
}
// nel main:
Libro l = new Romanzo("Dune");
System.out.println("Letto: " + l);
```

### Risposta

Stampa **`Letto: Libro Dune!`**.

### Spiegazione

Concatenando un oggetto a una stringa Java chiama **automaticamente** `toString()`. L'oggetto è un `Romanzo`, quindi si esegue la versione di `Romanzo` (polimorfismo), anche se la variabile è di tipo `Libro`. `super.toString()` produce `Libro Dune`, a cui si aggiunge `!`.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdA_D06.java`

```java
public class StdA_D06 {
    static class Libro {
        private String titolo;
        public Libro(String t) { titolo = t; }
        @Override public String toString() { return "Libro " + titolo; }
    }

    static class Romanzo extends Libro {
        public Romanzo(String t) { super(t); }
        @Override public String toString() { return super.toString() + "!"; }
    }

    public static void main(String[] args) {
        Libro l = new Romanzo("Dune");
        System.out.println("Letto: " + l);
    }
}
```

Output:

```text
Letto: Libro Dune!
```

---

## Domanda 7

### Testo

Data la classe `Persona`, il seguente frammento compila?  

```java
class Persona {
    private String nome;
    public Persona(String nome) { this.nome = nome; }
    public void saluta() { System.out.println("Ciao " + nome); }
}
// nel main:
Persona p = new Persona("Anna");
p.saluta();
delete p;
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________________  
C) Compila così com'è.

### Risposta

**B** (compila con una modifica): eliminare l'istruzione `delete p;`.

### Spiegazione

In Java non esistono `delete` né i distruttori. La memoria degli oggetti non più raggiungibili è recuperata automaticamente dal **garbage collector**; il programmatore non distrugge gli oggetti. Si tratta di sintassi C++, che il compilatore Java rifiuta.

### Tutorial Oracle

- Using Objects (comprende il garbage collector): <https://docs.oracle.com/javase/tutorial/java/javaOO/usingobject.html>  

### Programma: `StdA_D07.java`

```java
public class StdA_D07 {
    static class Persona {
        private String nome;
        public Persona(String nome) { this.nome = nome; }
        public void saluta() { System.out.println("Ciao " + nome); }
    }

    public static void main(String[] args) {
        Persona p = new Persona("Anna");
        p.saluta();
        // delete p;        // NON esiste in Java
    }
}
```

Output:

```text
Ciao Anna
```

---

## Domanda 8

### Testo

Cosa accade compilando ed eseguendo il programma?  

```java
abstract class Forma {
    abstract double area();
}
class Quadrato extends Forma {
    double l = 2;
    double area() { return l * l; }
}
class Rettangolo extends Forma {
    double b = 2, h = 3;
    double area() { return b * h; }
}
public class Prova {
    public static void main(String[] args) {
        Forma[] v = new Forma[2];
        v[0] = new Quadrato();
        v[1] = new Rettangolo();
        double somma = 0;
        for (int i = 0; i < v.length; i++) somma += v[i].area();
        System.out.println(somma);
    }
}
```

### Risposta

Compila e stampa **`10.0`**.

### Spiegazione

`Quadrato` vale 2×2 = 4, `Rettangolo` 2×3 = 6; la somma `double` è 10.0. Creare un array di tipo astratto è lecito: `new ...[n]` crea **n riferimenti** (inizialmente `null`), non oggetti della classe astratta. Ogni posizione indica poi un oggetto di una sottoclasse concreta, e la JVM esegue il metodo della classe reale (polimorfismo).

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  
- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  

### Programma: `StdA_D08.java`

```java
public class StdA_D08 {
    abstract static class Forma {
        abstract double area();
    }

    static class Quadrato extends Forma {
        double l = 2;
        double area() { return l * l; }
    }

    static class Rettangolo extends Forma {
        double b = 2, h = 3;
        double area() { return b * h; }
    }

    public static void main(String[] args) {
        Forma[] v = new Forma[2];
        v[0] = new Quadrato();
        v[1] = new Rettangolo();
        double somma = 0;
        for (int i = 0; i < v.length; i++) somma += v[i].area();
        System.out.println(somma);
    }
}
```

Output:

```text
10.0
```

---

## Domanda 9

### Testo

Scrivere nella classe `Studente` il costruttore di copia, in modo che modificare i voti di una copia non modifichi i voti dell'originale.  

```java
class Studente {
    private String nome;
    private int[] voti;
    Studente(String nome, int[] voti) { this.nome = nome; this.voti = voti; }
    // scrivere qui il costruttore di copia
}
```

### Risposta

```java
Studente(Studente altro) {
    this.nome = altro.nome;
    this.voti = new int[altro.voti.length];
    for (int i = 0; i < altro.voti.length; i++) {
        this.voti[i] = altro.voti[i];
    }
}
```

In alternativa al ciclo: `this.voti = altro.voti.clone();`

### Spiegazione

Il nuovo oggetto deve avere un **proprio array**. Con `this.voti = altro.voti;` si copierebbe solo il riferimento: copia e originale condividerebbero l'array (*copia superficiale*) e modificando l'una si modificherebbe l'altro. Il costruttore ha il nome della classe, non ha tipo di ritorno (nemmeno `void`) e riceve un oggetto della stessa classe.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

Il tutorial Oracle non ha una pagina dedicata al costruttore di copia: i link riguardano i costruttori e il passaggio degli oggetti.

### Programma: `StdA_D09.java`

```java
public class StdA_D09 {
    static class Studente {
        private String nome;
        private int[] voti;

        Studente(String nome, int[] voti) {
            this.nome = nome;
            this.voti = voti;
        }

        // costruttore di copia
        Studente(Studente altro) {
            this.nome = altro.nome;
            this.voti = new int[altro.voti.length];
            for (int i = 0; i < altro.voti.length; i++) {
                this.voti[i] = altro.voti[i];
            }
        }
    }

    public static void main(String[] args) {
        Studente originale = new Studente("Anna", new int[] {7, 8});
        Studente copia = new Studente(originale);
        copia.voti[0] = 2;
        System.out.println("originale: " + originale.voti[0]);
        System.out.println("copia:     " + copia.voti[0]);
    }
}
```

Output:

```text
originale: 7
copia:     2
```

---

## Domanda 10

### Testo

Cosa stampa il seguente frammento? La classe `Contatore` ha i costruttori `Contatore(int v)` e `Contatore(Contatore o)` (costruttore di copia) e i metodi `getValore()` e `setValore(int v)`, che funzionano nel modo atteso.  

```java
static void incrementa(Contatore x) {
    x.setValore(x.getValore() + 1);
}
// nel main:
Contatore a = new Contatore(1);
Contatore b = a;
Contatore c = new Contatore(a);
incrementa(b);
System.out.println(a.getValore() + " " + b.getValore() + " " + c.getValore());
```

### Risposta

Stampa **`2 2 1`**.

### Spiegazione

`b` è un alias di `a`, `c` è una copia creata **prima** della modifica. `incrementa(b)` modifica l'oggetto condiviso da `a` e `b`; `c` resta 1. `x = y` tra oggetti crea un **alias** (stesso oggetto); solo `new ...(...)` crea una copia. Java passa i parametri **per valore**: si copia il riferimento, e il costruttore di copia non viene mai chiamato automaticamente.

### Tutorial Oracle

- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdA_D10.java`

```java
public class StdA_D10 {
    static class Contatore {
        private int valore;

        Contatore(int valore) { this.valore = valore; }

        Contatore(Contatore altro) { this.valore = altro.valore; }   // costruttore di copia

        int getValore() { return valore; }

        void setValore(int v) { valore = v; }
    }

    static void incrementa(Contatore x) {
        x.setValore(x.getValore() + 1);
    }

    public static void main(String[] args) {
        Contatore a = new Contatore(1);
        Contatore b = a;
        Contatore c = new Contatore(a);
        incrementa(b);
        System.out.println(a.getValore() + " " + b.getValore() + " " + c.getValore());
    }
}
```

Output:

```text
2 2 1
```

---

## Domanda 11

### Testo

Il seguente codice compila?  

```java
class Veicolo {
    private int ruote;
    Veicolo() { }
    int getRuote() { return ruote; }
}
class Auto extends Veicolo {
    Auto() { ruote = 4; }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Non compila in nessun caso.  
C) Compila così com'è.

### Risposta

**A** (compila con una modifica). Soluzione consigliata: aggiungere in `Veicolo` un costruttore `Veicolo(int ruote)` e chiamare `super(4);` in `Auto`. Altre correzioni valide: dichiarare l'attributo `protected`, oppure usare un setter non `private`.

### Spiegazione

`ruote` è `private`: è accessibile **solo dal codice della classe `Veicolo`**. La sottoclasse `Auto` non può usarlo per nome, anche se i suoi oggetti lo contengono. Il compilatore segnala `ruote has private access in Veicolo`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdA_D11.java`

```java
public class StdA_D11 {
    static class Veicolo {
        private int ruote;

        Veicolo(int ruote) { this.ruote = ruote; }

        int getRuote() { return ruote; }
    }

    static class Auto extends Veicolo {
        Auto() { super(4); }        // inizializza tramite la superclasse
    }

    public static void main(String[] args) {
        System.out.println(new Auto().getRuote());
    }
}
```

Output:

```text
4
```

---

## Domanda 12

### Testo

Cosa stampa il seguente frammento?  

```java
class A {
    String nome = "A";
    String chi() { return "A"; }
    static String tipo() { return "tipoA"; }
}
class B extends A {
    String nome = "B";
    String chi() { return "B"; }
    static String tipo() { return "tipoB"; }
}
// nel main:
A x = new B();
System.out.println(x.nome + x.chi() + x.tipo());
```

### Risposta

Stampa **`ABtipoA`**.

### Spiegazione

`x` è dichiarata `A` ma indica un oggetto `B`. Gli **attributi** (qui nascosti) e i metodi **`static`** sono scelti secondo il **tipo dichiarato**: `x.nome` è `"A"` e `x.tipo()` è `"tipoA"`. I metodi di **istanza** sono polimorfi: `x.chi()` è `"B"`.

### Tutorial Oracle

- Hiding Fields: <https://docs.oracle.com/javase/tutorial/java/IandI/hidevariables.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdA_D12.java`

```java
public class StdA_D12 {
    static class A {
        String nome = "A";
        String chi() { return "A"; }
        static String tipo() { return "tipoA"; }
    }

    static class B extends A {
        String nome = "B";
        @Override String chi() { return "B"; }
        static String tipo() { return "tipoB"; }
    }

    public static void main(String[] args) {
        A x = new B();
        // x.tipo() è lecito ma sconsigliato: equivale ad A.tipo()
        System.out.println(x.nome + x.chi() + x.tipo());
    }
}
```

Output:

```text
ABtipoA
```

---

## Domanda 13

### Testo

Il seguente codice compila? In caso negativo indicare il motivo dell'errore e la correzione minima.  

```java
class Veicolo {
    protected int ruote;
    Veicolo(int ruote) { this.ruote = ruote; }
}
class Auto {
    Auto() { super(4); }
}
```

### Risposta

**Non compila.** `Auto` non estende `Veicolo`. Correzione minima: `class Auto extends Veicolo`.

### Spiegazione

I nomi delle classi non creano nessuna relazione: senza `extends`, `Auto` estende solo `Object`. Quindi `super(4)` cerca un costruttore di `Object` con un argomento, che non esiste (`Object` ha solo il costruttore senza parametri).

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdA_D13.java`

```java
public class StdA_D13 {
    static class Veicolo {
        protected int ruote;

        Veicolo(int ruote) { this.ruote = ruote; }
    }

    static class Auto extends Veicolo {       // aggiunto: extends Veicolo
        Auto() { super(4); }
    }

    public static void main(String[] args) {
        System.out.println(new Auto().ruote);
    }
}
```

Output:

```text
4
```

---

## Domanda 14

### Testo

Il seguente codice compila?  

```java
class Animale {
    void verso() { System.out.println("..."); }
}
class Gatto extends Animale {
    @Overload
    void verso() { System.out.println("Miao"); }
}
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________________  
C) Non compila in nessun caso.

### Risposta

**B** (compila con una modifica): sostituire `@Overload` con `@Override` (oppure eliminare l'annotazione).

### Spiegazione

L'annotazione `@Overload` **non esiste** in Java, quindi il compilatore segnala `cannot find symbol`. L'annotazione corretta è `@Override`: chiede al compilatore di controllare che il metodo ridefinisca davvero un metodo ereditato.

### Tutorial Oracle

- Predefined Annotation Types: <https://docs.oracle.com/javase/tutorial/java/annotations/predefined.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdA_D14.java`

```java
public class StdA_D14 {
    static class Animale {
        String verso() { return "..."; }
    }

    static class Gatto extends Animale {
        @Override                           // non @Overload
        String verso() { return "Miao"; }
    }

    public static void main(String[] args) {
        Animale x = new Gatto();
        System.out.println(x.verso());
    }
}
```

Output:

```text
Miao
```

---

## Domanda 15

### Testo

Il seguente codice compila?  

```java
class Persona {
    String nome;
}
class Studente implements Persona {
    int matricola;
}
```

A) Non compila in nessun caso.  
B) Compila così com'è.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): scrivere `class Studente extends Persona`.

### Spiegazione

`implements` si usa per le **interfacce**. `Persona` è una classe, e tra due classi si usa `extends`. Il compilatore segnala `interface expected`.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `StdA_D15.java`

```java
public class StdA_D15 {
    static class Persona {
        String nome;
    }

    static class Studente extends Persona {      // extends, non implements
        int matricola;
    }

    public static void main(String[] args) {
        Studente s = new Studente();
        s.nome = "Anna";
        s.matricola = 1;
        System.out.println(s.nome + " " + s.matricola);
    }
}
```

Output:

```text
Anna 1
```

---

## Domanda 16

### Testo

Cosa produce il seguente codice?  

```java
interface Volante {
    void vola();
}
class Uccello {
    public void vola() { System.out.println("batte le ali"); }
}
class Aquila extends Uccello implements Volante { }
// nel main:
new Aquila().vola();
```

### Risposta

**Compila** e stampa **`batte le ali`**.

### Spiegazione

`Aquila` non scrive `vola()`, ma lo **eredita** da `Uccello`, dove è `public` e ha la stessa firma: il contratto dell'interfaccia `Volante` è quindi rispettato.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `StdA_D16.java`

```java
public class StdA_D16 {
    interface Volante {
        void vola();
    }

    static class Uccello {
        public void vola() { System.out.println("batte le ali"); }
    }

    static class Aquila extends Uccello implements Volante { }

    public static void main(String[] args) {
        new Aquila().vola();
    }
}
```

Output:

```text
batte le ali
```

---

## Domanda 17

### Testo

Cosa stampa il seguente frammento?  

```java
static int dividi(int a, int b) {
    try {
        return a / b;
    } catch (ArithmeticException e) {
        System.out.print("E");
        return -1;
    } finally {
        System.out.print("F");
    }
}
// nel main:
System.out.println(dividi(4, 0));
```

### Risposta

Stampa **`EF-1`**.

### Spiegazione

La divisione per zero lancia `ArithmeticException`: il `catch` stampa `E` e prepara il valore -1; il `finally` stampa `F`; infine viene stampato `-1`. Il blocco `finally` viene eseguito **prima che il metodo restituisca il controllo**, anche se nel `try` o nel `catch` c'è un `return`. Il valore restituito è stampato da `println` solo dopo.

### Tutorial Oracle

- The finally Block: <https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html>  

### Programma: `StdA_D17.java`

```java
public class StdA_D17 {
    static int dividi(int a, int b) {
        try {
            return a / b;
        } catch (ArithmeticException e) {
            System.out.print("E");
            return -1;
        } finally {
            System.out.print("F");
        }
    }

    public static void main(String[] args) {
        System.out.println(dividi(4, 0));
    }
}
```

Output:

```text
EF-1
```

---

## Domanda 18

### Testo

Cosa produce il seguente frammento?  

```java
try {
    int[] v = new int[2];
    v[2] = 1;
    System.out.print("A");
} catch (Exception e) {
    System.out.print("B");
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.print("C");
}
```

### Risposta

**Non compila.** Il secondo `catch` è irraggiungibile.

### Spiegazione

I `catch` sono esaminati nell'ordine in cui sono scritti. `ArrayIndexOutOfBoundsException` è una **sottoclasse** di `Exception`: tutte le eccezioni che potrebbe intercettare sono già catturate dal primo blocco. Il compilatore segnala `exception ArrayIndexOutOfBoundsException has already been caught`. Correzione: scrivere **prima** il tipo più specifico.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdA_D18.java`

```java
public class StdA_D18 {
    public static void main(String[] args) {
        try {
            int[] v = new int[2];
            v[2] = 1;
            System.out.print("A");
        } catch (ArrayIndexOutOfBoundsException e) {        // prima il più specifico
            System.out.print("C");
        } catch (Exception e) {                       // poi il più generale
            System.out.print("B");
        }
        System.out.println();
    }
}
```

Output:

```text
C
```
