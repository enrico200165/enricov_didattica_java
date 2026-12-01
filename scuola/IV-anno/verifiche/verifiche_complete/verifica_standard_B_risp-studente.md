# Verifica standard B: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Cosa stampa il seguente frammento? La classe `Serbatoio` ha i costruttori `Serbatoio(int l)` e `Serbatoio(Serbatoio s)` (costruttore di copia) e i metodi `getLitri()` e `setLitri(int l)`, che funzionano nel modo atteso.  

```java
static void riempi(Serbatoio s) {
    s.setLitri(s.getLitri() + 10);
}
// nel main:
Serbatoio a = new Serbatoio(5);
Serbatoio b = new Serbatoio(a);
Serbatoio c = b;
riempi(c);
System.out.println(a.getLitri() + " " + b.getLitri() + " " + c.getLitri());
```

### Risposta

Stampa **`5 15 15`**.

### Spiegazione

`b` è una copia di `a`; `c` è un alias di `b`. `riempi(c)` modifica l'oggetto condiviso da `b` e `c`; `a` resta 5. `x = y` tra oggetti crea un **alias** (stesso oggetto); solo `new ...(...)` crea una copia. Java passa i parametri **per valore**: si copia il riferimento, e il costruttore di copia non viene mai chiamato automaticamente.

### Tutorial Oracle

- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdB_D01.java`

```java
public class StdB_D01 {
    static class Serbatoio {
        private int litri;

        Serbatoio(int litri) { this.litri = litri; }

        Serbatoio(Serbatoio altro) { this.litri = altro.litri; }   // costruttore di copia

        int getLitri() { return litri; }

        void setLitri(int v) { litri = v; }
    }

    static void riempi(Serbatoio x) {
        x.setLitri(x.getLitri() + 10);
    }

    public static void main(String[] args) {
        Serbatoio a = new Serbatoio(5);
        Serbatoio b = new Serbatoio(a);
        Serbatoio c = b;
        riempi(c);
        System.out.println(a.getLitri() + " " + b.getLitri() + " " + c.getLitri());
    }
}
```

Output:

```text
5 15 15
```

---

## Domanda 2

### Testo

Cosa accade compilando ed eseguendo il programma?  

```java
abstract class Animale {
    abstract int zampe();
}
class Cane extends Animale {
    int zampe() { return 4; }
}
class Uccello extends Animale {
    int zampe() { return 2; }
}
public class Prova {
    public static void main(String[] args) {
        Animale[] v = new Animale[3];
        v[0] = new Cane();
        v[1] = new Uccello();
        v[2] = new Cane();
        int tot = 0;
        for (int i = 0; i < v.length; i++) tot += v[i].zampe();
        System.out.println(tot);
    }
}
```

### Risposta

Compila e stampa **`10`**.

### Spiegazione

Le zampe sono 4 + 2 + 4 = 10. Creare un array di tipo astratto è lecito: `new ...[n]` crea **n riferimenti** (inizialmente `null`), non oggetti della classe astratta. Ogni posizione indica poi un oggetto di una sottoclasse concreta, e la JVM esegue il metodo della classe reale (polimorfismo).

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  
- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  

### Programma: `StdB_D02.java`

```java
public class StdB_D02 {
    abstract static class Animale {
        abstract int zampe();
    }

    static class Cane extends Animale {
        int zampe() { return 4; }
    }

    static class Uccello extends Animale {
        int zampe() { return 2; }
    }

    public static void main(String[] args) {
        Animale[] v = new Animale[3];
        v[0] = new Cane();
        v[1] = new Uccello();
        v[2] = new Cane();
        int tot = 0;
        for (int i = 0; i < v.length; i++) tot += v[i].zampe();
        System.out.println(tot);
    }
}
```

Output:

```text
10
```

---

## Domanda 3

### Testo

Cosa accade eseguendo l'istruzione `System.out.println(massimo(a, 5));`?  

```java
static int massimo(int[] v, int n) {
    int m = v[0];
    for (int i = 1; i < n; i++) {
        if (v[i] > m) m = v[i];
    }
    return m;
}
// nel main:
int[] a = {4, 9, 2};
System.out.println(massimo(a, 5));
```

### Risposta

Si verifica un **errore durante l'esecuzione** (`ArrayIndexOutOfBoundsException`) e il risultato **non viene stampato**.

### Spiegazione

Il codice compila, ma l'array ha 3 elementi (indici da 0 a 2) mentre viene passato `n = 5`. Quando `i` vale 3, l'accesso `v[3]` è fuori dai limiti: Java controlla ogni indice e lancia l'eccezione, quindi non restituisce un valore casuale. Poiché l'eccezione nasce dentro il metodo, `println` non viene mai eseguita. Il parametro `n` è inutile: si usa `v.length`.

### Tutorial Oracle

- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdB_D03.java`

```java
public class StdB_D03 {
    static int massimo(int[] v, int n) {
        int m = v[0];
        for (int i = 1; i < n; i++) {
            if (v[i] > m) m = v[i];
        }
        return m;
    }

    // versione corretta: la lunghezza si chiede all'array
    static int massimoCorretto(int[] v) {
        int m = v[0];
        for (int i = 1; i < v.length; i++) {
            if (v[i] > m) m = v[i];
        }
        return m;
    }

    public static void main(String[] args) {
        int[] a = {4, 9, 2};
        try {
            System.out.println(massimo(a, 5));
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Errore: " + e.getMessage());   // senza try il programma terminerebbe
        }
        System.out.println("Versione corretta: " + massimoCorretto(a));
    }
}
```

Output:

```text
Errore: Index 3 out of bounds for length 3
Versione corretta: 9
```

---

## Domanda 4

### Testo

Il seguente codice compila?  

```java
abstract class Conto {
    abstract double interesse() { return 0; }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Non compila in nessun caso.  
C) Compila così com'è.

### Risposta

**A** (compila con una modifica): togliere il corpo e terminare con `;`, cioè `abstract double interesse();` (in alternativa si toglie `abstract` e si lascia il corpo).

### Spiegazione

Un metodo `abstract` dichiara **che cosa** fare senza dire **come**: non può avere un corpo tra graffe, e il compilatore segnala `abstract methods cannot have a body`. La scrittura `= 0;` è sintassi C++ e in Java non è valida. L'implementazione va scritta nelle sottoclassi concrete.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `StdB_D04.java`

```java
public class StdB_D04 {
    abstract static class Conto {
        abstract double interesse();            // senza corpo
    }

    static class ContoConcreto extends Conto {
        @Override
        double interesse() { return 0.01; }
    }

    public static void main(String[] args) {
        Conto x = new ContoConcreto();
        System.out.println(x.interesse());
    }
}
```

Output:

```text
0.01
```

---

## Domanda 5

### Testo

Il seguente codice compila?  

```java
class Conto {
    double interesse() { return 0.01; }
}
class ContoRisparmio extends Conto {
    @override
    double interesse() { return 0.02; }
}
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________________  
C) Compila così com'è.

### Risposta

**B** (compila con una modifica): sostituire `@override` con `@Override` (oppure eliminare l'annotazione).

### Spiegazione

L'annotazione `@override` **non esiste** in Java, quindi il compilatore segnala `cannot find symbol`. Java distingue maiuscole e minuscole: `@override` è diverso da `@Override`. L'annotazione corretta è `@Override`: chiede al compilatore di controllare che il metodo ridefinisca davvero un metodo ereditato.

### Tutorial Oracle

- Predefined Annotation Types: <https://docs.oracle.com/javase/tutorial/java/annotations/predefined.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdB_D05.java`

```java
public class StdB_D05 {
    static class Conto {
        double interesse() { return 0.01; }
    }

    static class ContoRisparmio extends Conto {
        @Override                           // non @override
        double interesse() { return 0.02; }
    }

    public static void main(String[] args) {
        Conto x = new ContoRisparmio();
        System.out.println(x.interesse());
    }
}
```

Output:

```text
0.02
```

---

## Domanda 6

### Testo

Data la classe `Libro`, il seguente frammento compila?  

```java
class Libro {
    private String titolo, autore;
    public Libro(String titolo, String autore) {
        this.titolo = titolo;
        this.autore = autore;
    }
}
// nel main:
Libro l = Libro("Dune", "Herbert");
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________________  
C) Compila così com'è.

### Risposta

**B** (compila con una modifica): scrivere `new Libro("Dune", "Herbert")`.

### Spiegazione

In Java un costruttore si invoca **solo** con `new`. Senza `new`, la scrittura `Libro(...)` è la chiamata a un metodo di nome `Libro`, che non esiste: il compilatore segnala `cannot find symbol`. In C++ la forma senza `new` è lecita, in Java no.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdB_D06.java`

```java
public class StdB_D06 {
    static class Libro {
        private String titolo;
        private String autore;

        public Libro(String titolo, String autore) {
            this.titolo = titolo;
            this.autore = autore;
        }

        @Override
        public String toString() {
            return titolo + " " + autore;
        }
    }

    public static void main(String[] args) {
        // Libro x = Libro("Dune", "Herbert");     // NON compila: cannot find symbol
        Libro x = new Libro("Dune", "Herbert");
        System.out.println(x);
    }
}
```

Output:

```text
Dune Herbert
```

---

## Domanda 7

### Testo

Scrivere nella classe `Playlist` il costruttore di copia, in modo che aggiungere o cambiare un brano nella copia non modifichi la playlist originale.  

```java
class Playlist {
    private String nome;
    private String[] brani;
    Playlist(String nome, String[] brani) { this.nome = nome; this.brani = brani; }
    // scrivere qui il costruttore di copia
}
```

### Risposta

```java
Playlist(Playlist altro) {
    this.nome = altro.nome;
    this.brani = new String[altro.brani.length];
    for (int i = 0; i < altro.brani.length; i++) {
        this.brani[i] = altro.brani[i];
    }
}
```

In alternativa al ciclo: `this.brani = altro.brani.clone();`

### Spiegazione

Il nuovo oggetto deve avere un **proprio array**. Con `this.brani = altro.brani;` si copierebbe solo il riferimento: copia e originale condividerebbero l'array (*copia superficiale*) e modificando l'una si modificherebbe l'altro. Il costruttore ha il nome della classe, non ha tipo di ritorno (nemmeno `void`) e riceve un oggetto della stessa classe. Le stringhe contenute si possono condividere perché sono immutabili.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

Il tutorial Oracle non ha una pagina dedicata al costruttore di copia: i link riguardano i costruttori e il passaggio degli oggetti.

### Programma: `StdB_D07.java`

```java
public class StdB_D07 {
    static class Playlist {
        private String nome;
        private String[] brani;

        Playlist(String nome, String[] brani) {
            this.nome = nome;
            this.brani = brani;
        }

        // costruttore di copia
        Playlist(Playlist altro) {
            this.nome = altro.nome;
            this.brani = new String[altro.brani.length];
            for (int i = 0; i < altro.brani.length; i++) {
                this.brani[i] = altro.brani[i];
            }
        }
    }

    public static void main(String[] args) {
        Playlist originale = new Playlist("Estate", new String[] {"uno", "due"});
        Playlist copia = new Playlist(originale);
        copia.brani[0] = "nuovo";
        System.out.println("originale: " + originale.brani[0]);
        System.out.println("copia:     " + copia.brani[0]);
    }
}
```

Output:

```text
originale: uno
copia:     nuovo
```

---

## Domanda 8

### Testo

Cosa stampa il seguente frammento?  

```java
class Data {
    int g, m;
    Data(int g, int m) { this.g = g; this.m = m; }
    public boolean equals(Data d) { return g == d.g && m == d.m; }
}
// nel main:
Data d1 = new Data(1, 5);
Data d2 = new Data(1, 5);
Object o = d1;
System.out.println(d2.equals(o) + " " + d2.equals(d1));
```

### Risposta

Stampa **`false true`**.

### Spiegazione

`d2.equals(o)`: l'argomento è dichiarato `Object`, si usa `Object.equals`, e `d1` e `d2` sono oggetti diversi: `false`. `d2.equals(d1)`: argomento dichiarato `Data`, si usa `equals(Data)`: `true`. Il metodo `equals(Data ...)` ha un parametro di tipo `Data`: è un **overload**, non un override di `equals(Object)`. Il compilatore sceglie il metodo guardando i **tipi dichiarati** del ricevente e dell'argomento. Con `@Override` l'errore sarebbe stato segnalato in compilazione.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdB_D08.java`

```java
public class StdB_D08 {
    static class Data {
        int g, m;

        Data(int g, int m) { this.g = g; this.m = m; }

        // come nella verifica: OVERLOAD, non override
        public boolean equals(Data o) { return g == o.g && m == o.m; }
    }

    // versione corretta: override di equals(Object)
    static class DataCorretto {
        int g, m;

        DataCorretto(int g, int m) { this.g = g; this.m = m; }

        @Override
        public boolean equals(Object o) {
            return o instanceof DataCorretto c && g == c.g && m == c.m;
        }

        @Override
        public int hashCode() { return 31 * g + m; }
    }

    public static void main(String[] args) {
        Data d1 = new Data(1, 5);
        Data d2 = new Data(1, 5);
        Object o = d1;
        System.out.println(d2.equals(o) + " " + d2.equals(d1));

        Object copia = new DataCorretto(1, 5);
        System.out.println("Corretto: " + new DataCorretto(1, 5).equals(copia));
    }
}
```

Output:

```text
false true
Corretto: true
```

---

## Domanda 9

### Testo

Cosa stampa il seguente frammento?  

```java
class Base {
    int v = 1;
    int f() { return 1; }
    static int g() { return 1; }
}
class Der extends Base {
    int v = 2;
    int f() { return 2; }
    static int g() { return 2; }
}
// nel main:
Base x = new Der();
System.out.println(x.v + " " + x.f() + " " + x.g());
```

### Risposta

Stampa **`1 2 1`**.

### Spiegazione

`x` è dichiarata `Base` ma indica un oggetto `Der`. L'attributo `x.v` e il metodo `static` `x.g()` dipendono dal **tipo dichiarato** (`Base`): valgono 1. Il metodo di istanza `x.f()` dipende dall'**oggetto** (`Der`): vale 2.

### Tutorial Oracle

- Hiding Fields: <https://docs.oracle.com/javase/tutorial/java/IandI/hidevariables.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdB_D09.java`

```java
public class StdB_D09 {
    static class Base {
        int v = 1;
        int f() { return 1; }
        static int g() { return 1; }
    }

    static class Der extends Base {
        int v = 2;
        @Override int f() { return 2; }
        static int g() { return 2; }
    }

    public static void main(String[] args) {
        Base x = new Der();
        System.out.println(x.v + " " + x.f() + " " + x.g());
    }
}
```

Output:

```text
1 2 1
```

---

## Domanda 10

### Testo

Cosa stampa il seguente frammento?  

```java
String a = "sole";
String b = new String(a);
String c = b;
System.out.println(a.equals(c) + " " + (a == c) + " " + (b == c));
```

### Risposta

Stampa **`true false true`**.

### Spiegazione

`b` è un oggetto nuovo con il contenuto di `a`; `c` è un alias di `b`. Quindi `a.equals(c)` è `true`, `a == c` è `false`, `b == c` è `true`. `==` tra oggetti controlla se sono **lo stesso oggetto**; `equals` di `String` confronta il **contenuto**. `new String(...)` crea sempre un oggetto nuovo; un'assegnazione tra variabili copia solo il riferimento (alias).

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `StdB_D10.java`

```java
public class StdB_D10 {
    public static void main(String[] args) {
        String a = "sole";
        String b = new String(a);
        String c = b;
        System.out.println(a.equals(c) + " " + (a == c) + " " + (b == c));
    }
}
```

Output:

```text
true false true
```

---

## Domanda 11

### Testo

Cosa stampa il seguente frammento?  

```java
class Conto {
    protected double saldo;
    public Conto(double saldo) { this.saldo = saldo; }
    public String toString() { return "Conto " + saldo; }
}
class ContoRisparmio extends Conto {
    public ContoRisparmio(double saldo) { super(saldo); }
    public String toString() { return super.toString() + " risparmio"; }
}
// nel main:
Conto c = new ContoRisparmio(50);
System.out.println("Saldo: " + c);
```

### Risposta

Stampa **`Saldo: Conto 50.0 risparmio`**.

### Spiegazione

La concatenazione chiama automaticamente `toString()`, nella versione di `ContoRisparmio` (polimorfismo), che richiama quella di `Conto` con `super`. L'intero 50 viene convertito in `double`, che si stampa `50.0`.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdB_D11.java`

```java
public class StdB_D11 {
    static class Conto {
        protected double saldo;
        public Conto(double saldo) { this.saldo = saldo; }
        @Override public String toString() { return "Conto " + saldo; }
    }

    static class ContoRisparmio extends Conto {
        public ContoRisparmio(double saldo) { super(saldo); }
        @Override public String toString() { return super.toString() + " risparmio"; }
    }

    public static void main(String[] args) {
        Conto c = new ContoRisparmio(50);
        System.out.println("Saldo: " + c);
    }
}
```

Output:

```text
Saldo: Conto 50.0 risparmio
```

---

## Domanda 12

### Testo

Il seguente codice compila? In caso negativo indicare il motivo dell'errore e la correzione minima.  

```java
class Figura {
    protected double lato;
    Figura(double lato) { this.lato = lato; }
}
class Quadrato {
    Quadrato() { super(2.0); }
}
```

### Risposta

**Non compila.** `Quadrato` non estende `Figura`. Correzione minima: `class Quadrato extends Figura`.

### Spiegazione

I nomi delle classi non creano nessuna relazione: senza `extends`, `Quadrato` estende solo `Object`. Quindi `super(2.0)` cerca un costruttore di `Object` con un argomento, che non esiste (`Object` ha solo il costruttore senza parametri).

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdB_D12.java`

```java
public class StdB_D12 {
    static class Figura {
        protected double lato;

        Figura(double lato) { this.lato = lato; }
    }

    static class Quadrato extends Figura {       // aggiunto: extends Figura
        Quadrato() { super(2.0); }
    }

    public static void main(String[] args) {
        System.out.println(new Quadrato().lato);
    }
}
```

Output:

```text
2.0
```

---

## Domanda 13

### Testo

Il seguente codice compila?  

```java
int[] v = new int[5];
v[0] = 3;
delete[] v;
```

A) Compila con la seguente modifica: ______________________________  
B) Compila così com'è.  
C) Non compila in nessun caso.

### Risposta

**A** (compila con una modifica): eliminare l'istruzione `delete[] v;`.

### Spiegazione

In Java non esiste `delete[]`: anche gli array sono oggetti gestiti dalla JVM. La memoria degli oggetti non più raggiungibili è recuperata automaticamente dal **garbage collector**; il programmatore non distrugge gli oggetti. Si tratta di sintassi C++, che il compilatore Java rifiuta.

### Tutorial Oracle

- Using Objects (comprende il garbage collector): <https://docs.oracle.com/javase/tutorial/java/javaOO/usingobject.html>  

### Programma: `StdB_D13.java`

```java
public class StdB_D13 {
    public static void main(String[] args) {
        int[] v = new int[5];
        v[0] = 3;
        // delete[] v;      // NON esiste in Java
        System.out.println(v[0]);
    }
}
```

Output:

```text
3
```

---

## Domanda 14

### Testo

Il seguente codice compila?  

```java
class Conto {
    private double saldo;
    Conto() { }
    double getSaldo() { return saldo; }
}
class ContoCorrente extends Conto {
    ContoCorrente() { saldo = 100; }
}
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________________  
C) Compila così com'è.

### Risposta

**B** (compila con una modifica). Soluzione consigliata: aggiungere in `Conto` un costruttore `Conto(double saldo)` e chiamare `super(100);` in `ContoCorrente`. Altre correzioni valide: dichiarare l'attributo `protected`, oppure usare un setter non `private`.

### Spiegazione

`saldo` è `private`: è accessibile **solo dal codice della classe `Conto`**. La sottoclasse `ContoCorrente` non può usarlo per nome, anche se i suoi oggetti lo contengono. Il compilatore segnala `saldo has private access in Conto`.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdB_D14.java`

```java
public class StdB_D14 {
    static class Conto {
        private double saldo;

        Conto(double saldo) { this.saldo = saldo; }

        double getSaldo() { return saldo; }
    }

    static class ContoCorrente extends Conto {
        ContoCorrente() { super(100); }        // inizializza tramite la superclasse
    }

    public static void main(String[] args) {
        System.out.println(new ContoCorrente().getSaldo());
    }
}
```

Output:

```text
100.0
```

---

## Domanda 15

### Testo

Cosa produce il seguente codice?  

```java
interface Nuotatore {
    void nuota();
}
class Pesce {
    void nuota() { System.out.println("nuota"); }
}
class Salmone extends Pesce implements Nuotatore { }
// nel main:
new Salmone().nuota();
```

### Risposta

**Non compila.** Correzione: dichiarare `public void nuota()` in `Pesce`.

### Spiegazione

`Salmone` eredita `nuota()` da `Pesce`, ma quel metodo **non è `public`**. I metodi di un'interfaccia sono `public` e la loro implementazione non può avere un accesso più ristretto. Il compilatore segnala `attempting to assign weaker access privileges; was public`.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  
- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  

### Programma: `StdB_D15.java`

```java
public class StdB_D15 {
    interface Nuotatore {
        void nuota();
    }

    static class Pesce {
        public void nuota() { System.out.println("nuota"); }   // aggiunto public
    }

    static class Salmone extends Pesce implements Nuotatore { }

    public static void main(String[] args) {
        new Salmone().nuota();
    }
}
```

Output:

```text
nuota
```

---

## Domanda 16

### Testo

Il seguente codice compila?  

```java
interface Stampabile {
    void stampa();
}
class Documento extends Stampabile {
    public void stampa() { System.out.println("documento"); }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Non compila in nessun caso.  
C) Compila così com'è.

### Risposta

**A** (compila con una modifica): scrivere `class Documento implements Stampabile`.

### Spiegazione

Una classe **non estende** un'interfaccia: la **implementa**. Con `extends` il compilatore si aspetta una classe e segnala `no interface expected here`.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Interfaces (defining an interface): <https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html>  

### Programma: `StdB_D16.java`

```java
public class StdB_D16 {
    interface Stampabile {
        void stampa();
    }

    static class Documento implements Stampabile {     // implements
        @Override
        public void stampa() { System.out.println("documento"); }
    }

    public static void main(String[] args) {
        new Documento().stampa();
    }
}
```

Output:

```text
documento
```

---

## Domanda 17

### Testo

Cosa produce il seguente frammento?  

```java
try {
    int x = 5 / 0;
    System.out.print("A");
} catch (ArithmeticException e) {
    System.out.print("B");
} catch (RuntimeException e) {
    System.out.print("C");
}
```

### Risposta

**Compila** e stampa **`B`**.

### Spiegazione

`5 / 0` lancia `ArithmeticException`, quindi `A` non è stampata. Si esegue **solo il primo** `catch` compatibile. L'ordine è corretto, perché il tipo più specifico precede `RuntimeException`.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdB_D17.java`

```java
public class StdB_D17 {
    public static void main(String[] args) {
        try {
            int x = 5 / 0;
            System.out.print("A");              // saltata
        } catch (ArithmeticException e) {
            System.out.print("B");
        } catch (RuntimeException e) {
            System.out.print("C");
        }
        System.out.println();
    }
}
```

Output:

```text
B
```

---

## Domanda 18

### Testo

Cosa stampa il seguente frammento?  

```java
static int leggi(int[] v, int i) {
    try {
        return v[i];
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.print("E");
        return 0;
    } finally {
        System.out.print("F");
    }
}
// nel main:
System.out.println(leggi(new int[]{7, 8}, 5));
```

### Risposta

Stampa **`EF0`**.

### Spiegazione

L'indice 5 non esiste in un array di 2 elementi: il `catch` stampa `E` e prepara il valore 0; il `finally` stampa `F`; infine viene stampato `0`. Il blocco `finally` viene eseguito **prima che il metodo restituisca il controllo**, anche se nel `try` o nel `catch` c'è un `return`. Il valore restituito è stampato da `println` solo dopo.

### Tutorial Oracle

- The finally Block: <https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html>  

### Programma: `StdB_D18.java`

```java
public class StdB_D18 {
    static int leggi(int[] v, int i) {
        try {
            return v[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.print("E");
            return 0;
        } finally {
            System.out.print("F");
        }
    }

    public static void main(String[] args) {
        System.out.println(leggi(new int[] {7, 8}, 5));
    }
}
```

Output:

```text
EF0
```
