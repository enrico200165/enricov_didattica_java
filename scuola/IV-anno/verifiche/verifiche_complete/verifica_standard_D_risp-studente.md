# Verifica standard D: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Cosa stampa il seguente frammento?  

```java
class Studente {
    protected String nome;
    public Studente(String nome) { this.nome = nome; }
    public String toString() { return nome; }
}
class Matricola extends Studente {
    private int num;
    public Matricola(String nome, int num) { super(nome); this.num = num; }
    public String toString() { return "n." + num + " " + super.toString(); }
}
// nel main:
Studente s = new Matricola("Ada", 7);
String r = "" + s + s;
System.out.println(r);
```

### Risposta

Stampa **`n.7 Adan.7 Ada`**.

### Spiegazione

Nell'espressione `"" + s + s` Java chiama `toString()` per ogni `s`. L'oggetto è una `Matricola`, quindi si usa la sua versione (polimorfismo), che produce `n.7 Ada`. Le due stringhe sono unite **senza spazi** in mezzo.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdD_D01.java`

```java
public class StdD_D01 {
    static class Studente {
        protected String nome;
        public Studente(String nome) { this.nome = nome; }
        @Override public String toString() { return nome; }
    }

    static class Matricola extends Studente {
        private int num;
        public Matricola(String nome, int num) { super(nome); this.num = num; }
        @Override public String toString() { return "n." + num + " " + super.toString(); }
    }

    public static void main(String[] args) {
        Studente s = new Matricola("Ada", 7);
        String r = "" + s + s;
        System.out.println(r);
    }
}
```

Output:

```text
n.7 Adan.7 Ada
```

---

## Domanda 2

### Testo

Il seguente codice compila?  

```java
class Libro {
    private int pagine;
    Libro() { }
}
class Romanzo extends Libro {
    Romanzo() { this.pagine = 300; }
}
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica). Soluzione consigliata: aggiungere in `Libro` un costruttore `Libro(int pagine)` e chiamare `super(300);` in `Romanzo`. Altre correzioni valide: dichiarare l'attributo `protected`, oppure usare un setter non `private`.

### Spiegazione

`pagine` è `private`: è accessibile **solo dal codice della classe `Libro`**. La sottoclasse `Romanzo` non può usarlo per nome, anche se i suoi oggetti lo contengono. Il compilatore segnala `pagine has private access in Libro`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdD_D02.java`

```java
public class StdD_D02 {
    static class Libro {
        private int pagine;

        Libro(int pagine) { this.pagine = pagine; }

        int getPagine() { return pagine; }
    }

    static class Romanzo extends Libro {
        Romanzo() { super(300); }        // inizializza tramite la superclasse
    }

    public static void main(String[] args) {
        System.out.println(new Romanzo().getPagine());
    }
}
```

Output:

```text
300
```

---

## Domanda 3

### Testo

Cosa accade compilando ed eseguendo il programma?  

```java
abstract class Documento {
    abstract String titolo();
    String stampa() { return "[" + titolo() + "]"; }
}
class Libro extends Documento {
    String titolo() { return "Dune"; }
}
class Rivista extends Documento {
    String titolo() { return "Focus"; }
}
public class Prova {
    public static void main(String[] args) {
        Documento[] v = new Documento[2];
        v[0] = new Libro();
        v[1] = new Rivista();
        System.out.println(v[0].stampa() + v[1].stampa());
    }
}
```

### Risposta

Compila e stampa **`[Dune][Focus]`**.

### Spiegazione

Una classe astratta può avere metodi **concreti**, come `stampa()`, che chiamano metodi astratti: viene eseguita la versione di `titolo()` della classe reale. Le due stringhe sono concatenate. Creare un array di tipo astratto è lecito: `new ...[n]` crea **n riferimenti** (inizialmente `null`), non oggetti della classe astratta. Ogni posizione indica poi un oggetto di una sottoclasse concreta, e la JVM esegue il metodo della classe reale (polimorfismo).

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  
- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  

### Programma: `StdD_D03.java`

```java
public class StdD_D03 {
    abstract static class Documento {
        abstract String titolo();
        String stampa() { return "[" + titolo() + "]"; }
    }

    static class Libro extends Documento {
        String titolo() { return "Dune"; }
    }

    static class Rivista extends Documento {
        String titolo() { return "Focus"; }
    }

    public static void main(String[] args) {
        Documento[] v = new Documento[2];
        v[0] = new Libro();
        v[1] = new Rivista();
        System.out.println(v[0].stampa() + v[1].stampa());
    }
}
```

Output:

```text
[Dune][Focus]
```

---

## Domanda 4

### Testo

Il seguente codice compila?  

```java
class Persona {
    String descrivi() { return "persona"; }
}
class Studente extends Persona {
    @Overwrite
    String descrivi() { return "studente"; }
}
```

A) Non compila in nessun caso.  
B) Compila così com'è.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): sostituire `@Overwrite` con `@Override` (oppure eliminare l'annotazione).

### Spiegazione

L'annotazione `@Overwrite` **non esiste** in Java, quindi il compilatore segnala `cannot find symbol`. L'annotazione corretta è `@Override`: chiede al compilatore di controllare che il metodo ridefinisca davvero un metodo ereditato.

### Tutorial Oracle

- Predefined Annotation Types: <https://docs.oracle.com/javase/tutorial/java/annotations/predefined.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdD_D04.java`

```java
public class StdD_D04 {
    static class Persona {
        String descrivi() { return "persona"; }
    }

    static class Studente extends Persona {
        @Override                           // non @Overwrite
        String descrivi() { return "studente"; }
    }

    public static void main(String[] args) {
        Persona x = new Studente();
        System.out.println(x.descrivi());
    }
}
```

Output:

```text
studente
```

---

## Domanda 5

### Testo

Data la classe `Auto`, il seguente frammento compila?  

```java
class Auto {
    void avvia() { System.out.println("via"); }
}
// nel main:
Auto a = new Auto();
a.avvia();
delete a;
```

A) Non compila in nessun caso.  
B) Compila così com'è.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): eliminare l'istruzione `delete a;`.

### Spiegazione

In Java non esiste `delete`. La memoria degli oggetti non più raggiungibili è recuperata automaticamente dal **garbage collector**; il programmatore non distrugge gli oggetti. Si tratta di sintassi C++, che il compilatore Java rifiuta.

### Tutorial Oracle

- Using Objects (comprende il garbage collector): <https://docs.oracle.com/javase/tutorial/java/javaOO/usingobject.html>  

### Programma: `StdD_D05.java`

```java
public class StdD_D05 {
    static class Auto {
        void avvia() { System.out.println("via"); }
    }

    public static void main(String[] args) {
        Auto a = new Auto();
        a.avvia();
        // delete a;        // NON esiste in Java
    }
}
```

Output:

```text
via
```

---

## Domanda 6

### Testo

Cosa stampa il seguente frammento?  

```java
String p = "cielo";
String q = new String(p);
String r = new String(q);
System.out.println(p.equals(r) + " " + (p == q) + " " + (q == r));
```

### Risposta

Stampa **`true false false`**.

### Spiegazione

Ogni `new String(...)` crea un oggetto distinto: `p`, `q` e `r` sono tre oggetti con lo stesso contenuto. `==` tra oggetti controlla se sono **lo stesso oggetto**; `equals` di `String` confronta il **contenuto**. `new String(...)` crea sempre un oggetto nuovo; un'assegnazione tra variabili copia solo il riferimento (alias).

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `StdD_D06.java`

```java
public class StdD_D06 {
    public static void main(String[] args) {
        String p = "cielo";
        String q = new String(p);
        String r = new String(q);
        System.out.println(p.equals(r) + " " + (p == q) + " " + (q == r));
    }
}
```

Output:

```text
true false false
```

---

## Domanda 7

### Testo

Il seguente codice compila? In caso negativo indicare il motivo dell'errore e la correzione minima.  

```java
class Conto {
    protected double saldo;
    Conto(double saldo) { this.saldo = saldo; }
}
class ContoRisparmio {
    ContoRisparmio() { super(100); }
}
```

### Risposta

**Non compila.** `ContoRisparmio` non estende `Conto`. Correzione minima: `class ContoRisparmio extends Conto`.

### Spiegazione

I nomi delle classi non creano nessuna relazione: senza `extends`, `ContoRisparmio` estende solo `Object`. Quindi `super(100)` cerca un costruttore di `Object` con un argomento, che non esiste (`Object` ha solo il costruttore senza parametri).

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdD_D07.java`

```java
public class StdD_D07 {
    static class Conto {
        protected double saldo;

        Conto(double saldo) { this.saldo = saldo; }
    }

    static class ContoRisparmio extends Conto {       // aggiunto: extends Conto
        ContoRisparmio() { super(100); }
    }

    public static void main(String[] args) {
        System.out.println(new ContoRisparmio().saldo);
    }
}
```

Output:

```text
100.0
```

---

## Domanda 8

### Testo

Scrivere nella classe `Ricetta` il costruttore di copia, in modo che modificare le quantità di una copia non modifichi quelle dell'originale.  

```java
class Ricetta {
    private String titolo;
    private double[] quantita;
    Ricetta(String titolo, double[] quantita) { this.titolo = titolo; this.quantita = quantita; }
    // scrivere qui il costruttore di copia
}
```

### Risposta

```java
Ricetta(Ricetta altro) {
    this.titolo = altro.titolo;
    this.quantita = new double[altro.quantita.length];
    for (int i = 0; i < altro.quantita.length; i++) {
        this.quantita[i] = altro.quantita[i];
    }
}
```

In alternativa al ciclo: `this.quantita = altro.quantita.clone();`

### Spiegazione

Il nuovo oggetto deve avere un **proprio array**. Con `this.quantita = altro.quantita;` si copierebbe solo il riferimento: copia e originale condividerebbero l'array (*copia superficiale*) e modificando l'una si modificherebbe l'altro. Il costruttore ha il nome della classe, non ha tipo di ritorno (nemmeno `void`) e riceve un oggetto della stessa classe.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

Il tutorial Oracle non ha una pagina dedicata al costruttore di copia: i link riguardano i costruttori e il passaggio degli oggetti.

### Programma: `StdD_D08.java`

```java
public class StdD_D08 {
    static class Ricetta {
        private String titolo;
        private double[] quantita;

        Ricetta(String titolo, double[] quantita) {
            this.titolo = titolo;
            this.quantita = quantita;
        }

        // costruttore di copia
        Ricetta(Ricetta altro) {
            this.titolo = altro.titolo;
            this.quantita = new double[altro.quantita.length];
            for (int i = 0; i < altro.quantita.length; i++) {
                this.quantita[i] = altro.quantita[i];
            }
        }
    }

    public static void main(String[] args) {
        Ricetta originale = new Ricetta("Torta", new double[] {200.0, 3.0});
        Ricetta copia = new Ricetta(originale);
        copia.quantita[0] = 50.0;
        System.out.println("originale: " + originale.quantita[0]);
        System.out.println("copia:     " + copia.quantita[0]);
    }
}
```

Output:

```text
originale: 200.0
copia:     50.0
```

---

## Domanda 9

### Testo

Cosa accade eseguendo l'istruzione `System.out.println(contaPari(a, 4));`?  

```java
static int contaPari(int[] v, int n) {
    int c = 0;
    for (int i = 0; i < n; i++) {
        if (v[i] % 2 == 0) c++;
    }
    return c;
}
// nel main:
int[] a = {2, 4, 6};
System.out.println(contaPari(a, 4));
```

### Risposta

Si verifica un **errore durante l'esecuzione** (`ArrayIndexOutOfBoundsException`) e il risultato **non viene stampato**.

### Spiegazione

Il codice compila, ma l'array ha 3 elementi (indici da 0 a 2) mentre viene passato `n = 4`. Quando `i` vale 3, l'accesso `v[3]` è fuori dai limiti: Java controlla ogni indice e lancia l'eccezione, quindi non restituisce un valore casuale. Poiché l'eccezione nasce dentro il metodo, `println` non viene mai eseguita. Il parametro `n` è inutile: si usa `v.length`.

### Tutorial Oracle

- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdD_D09.java`

```java
public class StdD_D09 {
    static int contaPari(int[] v, int n) {
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (v[i] % 2 == 0) c++;
        }
        return c;
    }

    // versione corretta: la lunghezza si chiede all'array
    static int contaPariCorretto(int[] v) {
        int c = 0;
        for (int x : v) {
            if (x % 2 == 0) c++;
        }
        return c;
    }

    public static void main(String[] args) {
        int[] a = {2, 4, 6};
        try {
            System.out.println(contaPari(a, 4));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Errore: " + e.getMessage());   // senza try il programma terminerebbe
        }
        System.out.println("Versione corretta: " + contaPariCorretto(a));
    }
}
```

Output:

```text
Errore: Index 3 out of bounds for length 3
Versione corretta: 3
```

---

## Domanda 10

### Testo

Cosa stampa il seguente frammento?  

```java
class Cerchio {
    int r;
    Cerchio(int r) { this.r = r; }
    public boolean equals(Cerchio c) { return r == c.r; }
}
// nel main:
Cerchio c1 = new Cerchio(2);
Cerchio c2 = new Cerchio(2);
Object o1 = c1;
System.out.println(o1.equals(c2) + " " + c1.equals(c2));
```

### Risposta

Stampa **`false true`**.

### Spiegazione

`o1.equals(c2)`: il ricevente è dichiarato `Object`, quindi si cerca `equals(Object)`, non ridefinito in `Cerchio`: confronta i riferimenti, `false`. `c1.equals(c2)`: ricevente e argomento sono dichiarati `Cerchio`, si usa `equals(Cerchio)`: `true`. Il metodo `equals(Cerchio ...)` ha un parametro di tipo `Cerchio`: è un **overload**, non un override di `equals(Object)`. Il compilatore sceglie il metodo guardando i **tipi dichiarati** del ricevente e dell'argomento. Con `@Override` l'errore sarebbe stato segnalato in compilazione.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdD_D10.java`

```java
public class StdD_D10 {
    static class Cerchio {
        int r;

        Cerchio(int r) { this.r = r; }

        // come nella verifica: OVERLOAD, non override
        public boolean equals(Cerchio o) { return r == o.r; }
    }

    // versione corretta: override di equals(Object)
    static class CerchioCorretto {
        int r;

        CerchioCorretto(int r) { this.r = r; }

        @Override
        public boolean equals(Object o) {
            return o instanceof CerchioCorretto c && r == c.r;
        }

        @Override
        public int hashCode() { return r; }
    }

    public static void main(String[] args) {
        Cerchio c1 = new Cerchio(2);
        Cerchio c2 = new Cerchio(2);
        Object o1 = c1;
        System.out.println(o1.equals(c2) + " " + c1.equals(c2));

        Object copia = new CerchioCorretto(2);
        System.out.println("Corretto: " + new CerchioCorretto(2).equals(copia));
    }
}
```

Output:

```text
false true
Corretto: true
```

---

## Domanda 11

### Testo

Data la classe `Cane`, il seguente frammento compila?  

```java
class Cane {
    private String nome;
    private int eta;
    public Cane(String nome, int eta) {
        this.nome = nome;
        this.eta = eta;
    }
}
// nel main:
Cane c = Cane("Rex", 3);
```

A) Compila con la seguente modifica: ______________________________  
B) Non compila in nessun caso.  
C) Compila così com'è.

### Risposta

**A** (compila con una modifica): scrivere `new Cane("Rex", 3)`.

### Spiegazione

In Java un costruttore si invoca **solo** con `new`. Senza `new`, la scrittura `Cane(...)` è la chiamata a un metodo di nome `Cane`, che non esiste: il compilatore segnala `cannot find symbol`. In C++ la forma senza `new` è lecita, in Java no.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdD_D11.java`

```java
public class StdD_D11 {
    static class Cane {
        private String nome;
        private int eta;

        public Cane(String nome, int eta) {
            this.nome = nome;
            this.eta = eta;
        }

        @Override
        public String toString() {
            return nome + " " + eta;
        }
    }

    public static void main(String[] args) {
        // Cane x = Cane("Rex", 3);     // NON compila: cannot find symbol
        Cane x = new Cane("Rex", 3);
        System.out.println(x);
    }
}
```

Output:

```text
Rex 3
```

---

## Domanda 12

### Testo

Cosa stampa il seguente frammento? La classe `Cella` ha i costruttori `Cella(int v)` e `Cella(Cella o)` (costruttore di copia) e i metodi `getValore()` e `setValore(int v)`, che funzionano nel modo atteso.  

```java
static void raddoppia(Cella x) {
    x.setValore(x.getValore() * 2);
}
// nel main:
Cella a = new Cella(2);
Cella b = a;
Cella c = new Cella(b);
raddoppia(c);
System.out.println(a.getValore() + " " + b.getValore() + " " + c.getValore());
```

### Risposta

Stampa **`2 2 4`**.

### Spiegazione

`a` e `b` sono alias dello stesso oggetto; `c` è una copia. `raddoppia(c)` modifica solo la copia. `x = y` tra oggetti crea un **alias** (stesso oggetto); solo `new ...(...)` crea una copia. Java passa i parametri **per valore**: si copia il riferimento, e il costruttore di copia non viene mai chiamato automaticamente.

### Tutorial Oracle

- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdD_D12.java`

```java
public class StdD_D12 {
    static class Cella {
        private int valore;

        Cella(int valore) { this.valore = valore; }

        Cella(Cella altro) { this.valore = altro.valore; }   // costruttore di copia

        int getValore() { return valore; }

        void setValore(int v) { valore = v; }
    }

    static void raddoppia(Cella x) {
        x.setValore(x.getValore() * 2);
    }

    public static void main(String[] args) {
        Cella a = new Cella(2);
        Cella b = a;
        Cella c = new Cella(b);
        raddoppia(c);
        System.out.println(a.getValore() + " " + b.getValore() + " " + c.getValore());
    }
}
```

Output:

```text
2 2 4
```

---

## Domanda 13

### Testo

Il seguente frammento compila?  

```java
abstract class Forma {
    abstract double area();
}
class Quadrato extends Forma {
    double area() { return 4; }
}
// nel main:
Forma f = new Forma();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________________  
C) Non compila in nessun caso.

### Risposta

**B** (compila con una modifica): al posto di `new Forma()` scrivere `new Quadrato()`.

### Spiegazione

Una classe `abstract` **non si può istanziare**: il compilatore segnala `Forma is abstract; cannot be instantiated`. È invece lecito usare `Forma` come tipo di una variabile che indica un oggetto di una sottoclasse concreta.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `StdD_D13.java`

```java
public class StdD_D13 {
    abstract static class Forma {
        abstract double area();
    }

    static class Quadrato extends Forma {
        @Override
        double area() { return 4; }
    }

    public static void main(String[] args) {
        // Forma f = new Forma();     // NON compila
        Forma f = new Quadrato();
        System.out.println(f.area());
    }
}
```

Output:

```text
4.0
```

---

## Domanda 14

### Testo

Cosa stampa il seguente frammento?  

```java
class A {
    void f(A x) { System.out.print("A"); }
}
class B extends A {
    void f(B x) { System.out.print("B"); }
}
// nel main:
A a = new B();
B b = new B();
a.f(b);
b.f(b);
b.f(a);
```

### Risposta

Stampa **`ABA`**.

### Spiegazione

In `B`, `f(B x)` **non ridefinisce** `f(A x)`: il parametro è diverso, quindi è un **overload**. `a.f(b)`: `a` è dichiarata `A`, che conosce solo `f(A)`: `A`. `b.f(b)`: sono disponibili `f(A)` e `f(B)`, si sceglie la più specifica: `B`. `b.f(a)`: l'argomento è dichiarato `A`, è applicabile solo `f(A)`: `A`.

### Tutorial Oracle

- Defining Methods (comprende l'overloading): <https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdD_D14.java`

```java
public class StdD_D14 {
    static class A {
        void f(A x) { System.out.print("A"); }
    }

    static class B extends A {
        void f(B x) { System.out.print("B"); }      // overload
    }

    public static void main(String[] args) {
        A a = new B();
        B b = new B();
        a.f(b);
        b.f(b);
        b.f(a);
        System.out.println();
    }
}
```

Output:

```text
ABA
```

---

## Domanda 15

### Testo

Il seguente codice compila?  

```java
abstract class Persona {
    abstract void presenta();
}
class Studente implements Persona {
    void presenta() { System.out.println("studente"); }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Compila così com'è.  
C) Non compila in nessun caso.

### Risposta

**A** (compila con una modifica): scrivere `extends Persona` e dichiarare il metodo in `Studente` con `@Override`.

### Spiegazione

`Persona` è una classe, anche se `abstract`: si **estende**, non si implementa. Il compilatore segnala `interface expected`. `Studente` deve poi implementare il metodo astratto `presenta()`, cosa che già fa.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  
- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  

### Programma: `StdD_D15.java`

```java
public class StdD_D15 {
    abstract static class Persona {
        abstract void presenta();
    }

    static class Studente extends Persona {     // extends, non implements
        @Override
        void presenta() { System.out.println("studente"); }
    }

    public static void main(String[] args) {
        new Studente().presenta();
    }
}
```

Output:

```text
studente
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
    public void vola(int quota) { System.out.println("vola a " + quota); }
}
class Aquila extends Uccello implements Volante { }
// nel main:
new Aquila().vola();
```

### Risposta

**Non compila.** Per correggere, `Aquila` deve fornire `public void vola()`.

### Spiegazione

L'interfaccia richiede `vola()` **senza parametri**. Il metodo ereditato `vola(int quota)` ha una **firma diversa** (è un overload), quindi non realizza il contratto. Il compilatore segnala `Aquila is not abstract and does not override abstract method vola() in Volante`.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Defining Methods (comprende l'overloading): <https://docs.oracle.com/javase/tutorial/java/javaOO/methods.html>  

### Programma: `StdD_D16.java`

```java
public class StdD_D16 {
    interface Volante {
        void vola();
    }

    static class Uccello {
        public void vola(int quota) { System.out.println("vola a " + quota); }
    }

    static class Aquila extends Uccello implements Volante {
        @Override
        public void vola() { vola(100); }       // metodo richiesto dall'interfaccia
    }

    public static void main(String[] args) {
        new Aquila().vola();
    }
}
```

Output:

```text
vola a 100
```

---

## Domanda 17

### Testo

Cosa produce il seguente frammento?  

```java
try {
    int[] v = new int[2];
    v[2] = 1;
    System.out.print("A");
} catch (ArithmeticException e) {
    System.out.print("B");
} catch (Exception e) {
    System.out.print("C");
}
```

### Risposta

**Compila** e stampa **`C`**.

### Spiegazione

`v[2]` lancia `ArrayIndexOutOfBoundsException`, quindi `A` non è stampata. Il primo `catch` non è compatibile (non è un'eccezione aritmetica); il secondo, `Exception`, la cattura perché ne è un supertipo.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdD_D17.java`

```java
public class StdD_D17 {
    public static void main(String[] args) {
        try {
            int[] v = new int[2];
            v[2] = 1;
            System.out.print("A");              // saltata
        } catch (ArithmeticException e) {
            System.out.print("B");
        } catch (Exception e) {
            System.out.print("C");
        }
        System.out.println();
    }
}
```

Output:

```text
C
```

---

## Domanda 18

### Testo

Cosa stampa il seguente frammento?  

```java
static int dividi(int a, int b) {
    try {
        System.out.print("T");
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

Stampa **`TEF-1`**.

### Spiegazione

`T` è stampata prima della divisione; la divisione per zero fa eseguire il `catch` (`E`), poi il `finally` (`F`), infine viene stampato `-1`. Il blocco `finally` viene eseguito **prima che il metodo restituisca il controllo**, anche se nel `try` o nel `catch` c'è un `return`. Il valore restituito è stampato da `println` solo dopo.

### Tutorial Oracle

- The finally Block: <https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html>  

### Programma: `StdD_D18.java`

```java
public class StdD_D18 {
    static int dividi(int a, int b) {
        try {
            System.out.print("T");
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
TEF-1
```
