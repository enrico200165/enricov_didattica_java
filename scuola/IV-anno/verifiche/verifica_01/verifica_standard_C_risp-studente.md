# Verifica standard C: risposte spiegate

Per ogni domanda: testo, risposta, spiegazione, collegamento al tutorial Oracle e un programma completo.

**Come usare i programmi:** ogni programma sta in un solo file. Nella IDE creare un file con **lo stesso nome della classe** indicata (nel package predefinito), incollare il codice ed eseguire. Le classi di supporto sono annidate e dichiarate `static`, così si possono tenere più programmi nello stesso progetto. Il codice è per Java 21.

I tutorial Oracle sono in inglese e sono scritti per JDK 8; i concetti usati qui valgono anche per Java 21.

---

## Domanda 1

### Testo

Scrivere nella classe `Squadra` il costruttore di copia, in modo che modificare i punti di una copia non modifichi quelli dell'originale.  

```java
class Squadra {
    private String nome;
    private int[] punti;
    Squadra(String nome, int[] punti) { this.nome = nome; this.punti = punti; }
    // scrivere qui il costruttore di copia
}
```

### Risposta

```java
Squadra(Squadra altro) {
    this.nome = altro.nome;
    this.punti = new int[altro.punti.length];
    for (int i = 0; i < altro.punti.length; i++) {
        this.punti[i] = altro.punti[i];
    }
}
```

In alternativa al ciclo: `this.punti = altro.punti.clone();`

### Spiegazione

Il nuovo oggetto deve avere un **proprio array**. Con `this.punti = altro.punti;` si copierebbe solo il riferimento: copia e originale condividerebbero l'array (*copia superficiale*) e modificando l'una si modificherebbe l'altro. Il costruttore ha il nome della classe, non ha tipo di ritorno (nemmeno `void`) e riceve un oggetto della stessa classe.

### Tutorial Oracle

- Providing Constructors for Your Classes: <https://docs.oracle.com/javase/tutorial/java/javaOO/constructors.html>  
- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  

Il tutorial Oracle non ha una pagina dedicata al costruttore di copia: i link riguardano i costruttori e il passaggio degli oggetti.

### Programma: `StdC_D01.java`

```java
public class StdC_D01 {
    static class Squadra {
        private String nome;
        private int[] punti;

        Squadra(String nome, int[] punti) {
            this.nome = nome;
            this.punti = punti;
        }

        // costruttore di copia
        Squadra(Squadra altro) {
            this.nome = altro.nome;
            this.punti = new int[altro.punti.length];
            for (int i = 0; i < altro.punti.length; i++) {
                this.punti[i] = altro.punti[i];
            }
        }
    }

    public static void main(String[] args) {
        Squadra originale = new Squadra("Rossi", new int[] {3, 1});
        Squadra copia = new Squadra(originale);
        copia.punti[0] = 9;
        System.out.println("originale: " + originale.punti[0]);
        System.out.println("copia:     " + copia.punti[0]);
    }
}
```

Output:

```text
originale: 3
copia:     9
```

---

## Domanda 2

### Testo

Il seguente codice compila?  

```java
class Figura {
    abstract double area();
}
```

A) Non compila in nessun caso.  
B) Compila così com'è.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): dichiarare la classe `abstract class Figura` (in alternativa si toglie `abstract` dal metodo e gli si dà un corpo).

### Spiegazione

Una classe che contiene un metodo `abstract` deve essere dichiarata `abstract`: altrimenti si potrebbero creare oggetti con un metodo privo di codice. Il compilatore segnala `Figura is not abstract and does not override abstract method area()`.

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

### Programma: `StdC_D02.java`

```java
public class StdC_D02 {
    abstract static class Figura {             // la classe deve essere abstract
        abstract double area();
    }

    static class Quadrato extends Figura {
        @Override
        double area() { return 4; }
    }

    public static void main(String[] args) {
        Figura f = new Quadrato();
        System.out.println(f.area());
    }
}
```

Output:

```text
4.0
```

---

## Domanda 3

### Testo

Il seguente codice compila?  

```java
class Persona {
    private String nome;
    public Persona(String nome) { this.nome = nome; }
    ~Persona() { System.out.println("addio"); }
}
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): eliminare il metodo `~Persona()`.

### Spiegazione

In Java non esistono distruttori come `~Persona()`. La memoria degli oggetti non più raggiungibili è recuperata automaticamente dal **garbage collector**; il programmatore non distrugge gli oggetti. Si tratta di sintassi C++, che il compilatore Java rifiuta.

### Tutorial Oracle

- Using Objects (comprende il garbage collector): <https://docs.oracle.com/javase/tutorial/java/javaOO/usingobject.html>  

### Programma: `StdC_D03.java`

```java
public class StdC_D03 {
    static class Persona {
        private String nome;
        public Persona(String nome) { this.nome = nome; }
        // ~Persona() { ... }      // NON esistono distruttori in Java
        @Override public String toString() { return nome; }
    }

    public static void main(String[] args) {
        System.out.println(new Persona("Anna"));
    }
}
```

Output:

```text
Anna
```

---

## Domanda 4

### Testo

Il seguente codice compila? In caso negativo indicare il motivo dell'errore e la correzione minima.  

```java
class Animale {
    protected String nome;
    Animale(String nome) { this.nome = nome; }
}
class Gatto {
    Gatto() { super("Tom"); }
}
```

### Risposta

**Non compila.** `Gatto` non estende `Animale`. Correzione minima: `class Gatto extends Animale`.

### Spiegazione

I nomi delle classi non creano nessuna relazione: senza `extends`, `Gatto` estende solo `Object`. Quindi `super("Tom")` cerca un costruttore di `Object` con un argomento, che non esiste (`Object` ha solo il costruttore senza parametri).

### Tutorial Oracle

- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdC_D04.java`

```java
public class StdC_D04 {
    static class Animale {
        protected String nome;

        Animale(String nome) { this.nome = nome; }
    }

    static class Gatto extends Animale {       // aggiunto: extends Animale
        Gatto() { super("Tom"); }
    }

    public static void main(String[] args) {
        System.out.println(new Gatto().nome);
    }
}
```

Output:

```text
Tom
```

---

## Domanda 5

### Testo

Cosa stampa il seguente frammento?  

```java
class Animale {
    protected String nome;
    public Animale(String nome) { this.nome = nome; }
    public String toString() { return "Animale " + nome; }
}
class Cane extends Animale {
    public Cane(String nome) { super(nome); }
    public String verso() { return "Bau"; }
}
// nel main:
Animale a = new Cane("Rex");
System.out.println(a + "!");
```

### Risposta

Stampa **`Animale Rex!`**.

### Spiegazione

La concatenazione chiama automaticamente `toString()`. `Cane` **non** lo ridefinisce, quindi usa quello ereditato da `Animale`; `verso()` non viene chiamato.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  
- Using the Keyword super: <https://docs.oracle.com/javase/tutorial/java/IandI/super.html>  

### Programma: `StdC_D05.java`

```java
public class StdC_D05 {
    static class Animale {
        protected String nome;
        public Animale(String nome) { this.nome = nome; }
        @Override public String toString() { return "Animale " + nome; }
    }

    static class Cane extends Animale {
        public Cane(String nome) { super(nome); }
        public String verso() { return "Bau"; }
    }

    public static void main(String[] args) {
        Animale a = new Cane("Rex");
        System.out.println(a + "!");
    }
}
```

Output:

```text
Animale Rex!
```

---

## Domanda 6

### Testo

Cosa stampa il seguente frammento? La classe `Cella` ha i costruttori `Cella(int v)` e `Cella(Cella o)` (costruttore di copia) e i metodi `getValore()` e `setValore(int v)`, che funzionano nel modo atteso.  

```java
static void azzera(Cella x) {
    x = new Cella(0);
}
// nel main:
Cella a = new Cella(3);
Cella b = new Cella(a);
azzera(a);
b.setValore(8);
System.out.println(a.getValore() + " " + b.getValore());
```

### Risposta

Stampa **`3 8`**.

### Spiegazione

In `azzera` si **riassegna il parametro**: `x` indica un nuovo oggetto, ma la variabile `a` del chiamante continua a indicare quello di prima (3). `b` è una copia indipendente, portata a 8. `x = y` tra oggetti crea un **alias** (stesso oggetto); solo `new ...(...)` crea una copia. Java passa i parametri **per valore**: si copia il riferimento, e il costruttore di copia non viene mai chiamato automaticamente.

### Tutorial Oracle

- Passing Information to a Method or a Constructor: <https://docs.oracle.com/javase/tutorial/java/javaOO/arguments.html>  
- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdC_D06.java`

```java
public class StdC_D06 {
    static class Cella {
        private int valore;

        Cella(int valore) { this.valore = valore; }

        Cella(Cella altro) { this.valore = altro.valore; }   // costruttore di copia

        int getValore() { return valore; }

        void setValore(int v) { valore = v; }
    }

    static void azzera(Cella x) {
        x = new Cella(0);        // cambia solo la variabile locale
    }

    public static void main(String[] args) {
        Cella a = new Cella(3);
        Cella b = new Cella(a);
        azzera(a);
        b.setValore(8);
        System.out.println(a.getValore() + " " + b.getValore());
    }
}
```

Output:

```text
3 8
```

---

## Domanda 7

### Testo

Cosa stampa il seguente frammento?  

```java
String x = "luna";
String y = new String("luna");
String z = x;
System.out.println((x == y) + " " + (x == z) + " " + (y == z));
```

### Risposta

Stampa **`false true false`**.

### Spiegazione

`y` è un oggetto nuovo; `z` è un alias di `x`. `==` tra oggetti controlla se sono **lo stesso oggetto**; `equals` di `String` confronta il **contenuto**. `new String(...)` crea sempre un oggetto nuovo; un'assegnazione tra variabili copia solo il riferimento (alias).

### Tutorial Oracle

- Comparing Strings and Portions of Strings: <https://docs.oracle.com/javase/tutorial/java/data/comparestrings.html>  

### Programma: `StdC_D07.java`

```java
public class StdC_D07 {
    public static void main(String[] args) {
        String x = "luna";
        String y = new String("luna");
        String z = x;
        System.out.println((x == y) + " " + (x == z) + " " + (y == z));
    }
}
```

Output:

```text
false true false
```

---

## Domanda 8

### Testo

Cosa stampa il seguente frammento?  

```java
class Animale {
    String tipo = "generico";
    String verso() { return "..."; }
}
class Cane extends Animale {
    String tipo = "cane";
    String verso() { return "Bau"; }
}
// nel main:
Animale a = new Cane();
System.out.println(a.tipo + " " + a.verso() + " " + ((Cane) a).tipo);
```

### Risposta

Stampa **`generico Bau cane`**.

### Spiegazione

`a` è dichiarata `Animale` e indica un `Cane`. `a.tipo` è un **attributo**: dipende dal tipo dichiarato (`generico`). `a.verso()` è un metodo di istanza: dipende dall'oggetto (`Bau`). Con il cast `((Cane) a)` il tipo dell'espressione diventa `Cane`, quindi si legge l'attributo di `Cane` (`cane`).

### Tutorial Oracle

- Hiding Fields: <https://docs.oracle.com/javase/tutorial/java/IandI/hidevariables.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdC_D08.java`

```java
public class StdC_D08 {
    static class Animale {
        String tipo = "generico";
        String verso() { return "..."; }
    }

    static class Cane extends Animale {
        String tipo = "cane";
        @Override String verso() { return "Bau"; }
    }

    public static void main(String[] args) {
        Animale a = new Cane();
        System.out.println(a.tipo + " " + a.verso() + " " + ((Cane) a).tipo);
    }
}
```

Output:

```text
generico Bau cane
```

---

## Domanda 9

### Testo

Cosa accade compilando ed eseguendo il programma?  

```java
abstract class Forma {
    abstract double area();
}
class Cerchio extends Forma {
    int r = 2;
    double area() { return 3 * r * r; }
}
class Quadrato extends Forma {
    int l = 3;
    double area() { return l * l; }
}
public class Prova {
    public static void main(String[] args) {
        Forma[] v = { new Cerchio(), new Quadrato() };
        double tot = 0;
        for (int i = 0; i < v.length; i++) tot += v[i].area();
        System.out.println(tot);
    }
}
```

### Risposta

Compila e stampa **`21.0`**.

### Spiegazione

`Cerchio` vale 3×2×2 = 12 e `Quadrato` 3×3 = 9 (nell'esercizio 3 approssima π). I risultati `int` sono convertiti in `double`: 21.0. Creare un array di tipo astratto è lecito: `new ...[n]` crea **n riferimenti** (inizialmente `null`), non oggetti della classe astratta. Ogni posizione indica poi un oggetto di una sottoclasse concreta, e la JVM esegue il metodo della classe reale (polimorfismo).

### Tutorial Oracle

- Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  
- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  

### Programma: `StdC_D09.java`

```java
public class StdC_D09 {
    abstract static class Forma {
        abstract double area();
    }

    static class Cerchio extends Forma {
        int r = 2;
        double area() { return 3 * r * r; }
    }

    static class Quadrato extends Forma {
        int l = 3;
        double area() { return l * l; }
    }

    public static void main(String[] args) {
        Forma[] v = { new Cerchio(), new Quadrato() };
        double tot = 0;
        for (int i = 0; i < v.length; i++) tot += v[i].area();
        System.out.println(tot);
    }
}
```

Output:

```text
21.0
```

---

## Domanda 10

### Testo

Il seguente codice compila?  

```java
class Animale {
    private String nome;
    Animale() { }
    public void setNome(String nome) { this.nome = nome; }
}
class Cane extends Animale {
    Cane(String nome) { setNome(nome); }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Compila così com'è.  
C) Non compila in nessun caso.

### Risposta

**B**: il codice **compila così com'è**.

### Spiegazione

`Cane` non accede direttamente all'attributo `private` `nome`: chiama il metodo `public` `setNome`, ereditato da `Animale`. Quel metodo appartiene ad `Animale` e quindi può modificare l'attributo privato.

### Tutorial Oracle

- Controlling Access to Members of a Class: <https://docs.oracle.com/javase/tutorial/java/javaOO/accesscontrol.html>  
- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `StdC_D10.java`

```java
public class StdC_D10 {
    static class Animale {
        private String nome;

        Animale() { }

        public void setNome(String nome) { this.nome = nome; }

        public String getNome() { return nome; }
    }

    static class Cane extends Animale {
        Cane(String nome) { setNome(nome); }
    }

    public static void main(String[] args) {
        System.out.println(new Cane("Rex").getNome());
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

Cosa stampa il seguente frammento?  

```java
class Punto {
    int x, y;
    Punto(int x, int y) { this.x = x; this.y = y; }
    public boolean equals(Punto p) { return x == p.x && y == p.y; }
}
// nel main:
Punto p1 = new Punto(3, 4);
Object o = new Punto(3, 4);
System.out.println(p1.equals(o) + " " + o.equals(p1));
```

### Risposta

Stampa **`false false`**.

### Spiegazione

`p1.equals(o)`: l'argomento è dichiarato `Object`, quindi si sceglie `equals(Object)`. `o.equals(p1)`: il **ricevente** è dichiarato `Object`, e in `Object` esiste solo `equals(Object)`. In entrambi i casi `Punto` non ha ridefinito quel metodo, che confronta i riferimenti: `false`. Il metodo `equals(Punto ...)` ha un parametro di tipo `Punto`: è un **overload**, non un override di `equals(Object)`. Il compilatore sceglie il metodo guardando i **tipi dichiarati** del ricevente e dell'argomento. Con `@Override` l'errore sarebbe stato segnalato in compilazione.

### Tutorial Oracle

- Object as a Superclass (equals, toString): <https://docs.oracle.com/javase/tutorial/java/IandI/objectclass.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdC_D11.java`

```java
public class StdC_D11 {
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
        Punto p1 = new Punto(3, 4);
        Object o = new Punto(3, 4);
        System.out.println(p1.equals(o) + " " + o.equals(p1));

        Object copia = new PuntoCorretto(3, 4);
        System.out.println("Corretto: " + new PuntoCorretto(3, 4).equals(copia));
    }
}
```

Output:

```text
false false
Corretto: true
```

---

## Domanda 12

### Testo

Cosa accade eseguendo l'istruzione `System.out.println(somma(a, 3));`?  

```java
static int somma(int[] v, int n) {
    int s = 0;
    for (int i = 0; i < n; i++) s += v[i];
    return s;
}
// nel main:
int[] a = {1, 2, 3, 4};
System.out.println(somma(a, 3));
```

### Risposta

Stampa **`6`**.

### Spiegazione

`n` vale 3, minore della lunghezza dell'array (4): il ciclo usa solo gli indici da 0 a 2 e l'ultimo elemento non viene sommato. Nessun indice esce dai limiti. Passare `n` a parte è pericoloso: per elaborare tutto l'array si usa `v.length`.

### Tutorial Oracle

- Arrays: <https://docs.oracle.com/javase/tutorial/java/nutsandbolts/arrays.html>  

### Programma: `StdC_D12.java`

```java
public class StdC_D12 {
    static int somma(int[] v, int n) {
        int s = 0;
        for (int i = 0; i < n; i++) s += v[i];
        return s;
    }

    static int sommaCorretto(int[] v) {
        int s = 0;
        for (int i = 0; i < v.length; i++) s += v[i];
        return s;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4};
        System.out.println(somma(a, 3));          // solo i primi 3 elementi
        System.out.println(sommaCorretto(a));      // tutto l'array
    }
}
```

Output:

```text
6
10
```

---

## Domanda 13

### Testo

Il seguente codice compila?  

```java
class Forma {
    double area() { return 0; }
}
class Quadrato extends Forma {
    @Overrides
    double area() { return 4; }
}
```

A) Compila con la seguente modifica: ______________________________  
B) Non compila in nessun caso.  
C) Compila così com'è.

### Risposta

**A** (compila con una modifica): sostituire `@Overrides` con `@Override` (oppure eliminare l'annotazione).

### Spiegazione

L'annotazione `@Overrides` **non esiste** in Java, quindi il compilatore segnala `cannot find symbol`. L'annotazione corretta è `@Override`: chiede al compilatore di controllare che il metodo ridefinisca davvero un metodo ereditato.

### Tutorial Oracle

- Predefined Annotation Types: <https://docs.oracle.com/javase/tutorial/java/annotations/predefined.html>  
- Overriding and Hiding Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/override.html>  

### Programma: `StdC_D13.java`

```java
public class StdC_D13 {
    static class Forma {
        double area() { return 0; }
    }

    static class Quadrato extends Forma {
        @Override                           // non @Overrides
        double area() { return 4; }
    }

    public static void main(String[] args) {
        Forma x = new Quadrato();
        System.out.println(x.area());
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

Data la classe `Auto`, il seguente frammento compila?  

```java
class Auto {
    private String marca;
    private int anno;
    public Auto(String marca, int anno) {
        this.marca = marca;
        this.anno = anno;
    }
}
// nel main:
Auto a = Auto("Fiat", 2020);
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________________

### Risposta

**C** (compila con una modifica): scrivere `new Auto("Fiat", 2020)`.

### Spiegazione

In Java un costruttore si invoca **solo** con `new`. Senza `new`, la scrittura `Auto(...)` è la chiamata a un metodo di nome `Auto`, che non esiste: il compilatore segnala `cannot find symbol`. In C++ la forma senza `new` è lecita, in Java no.

### Tutorial Oracle

- Creating Objects: <https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html>  

### Programma: `StdC_D14.java`

```java
public class StdC_D14 {
    static class Auto {
        private String marca;
        private int anno;

        public Auto(String marca, int anno) {
            this.marca = marca;
            this.anno = anno;
        }

        @Override
        public String toString() {
            return marca + " " + anno;
        }
    }

    public static void main(String[] args) {
        // Auto x = Auto("Fiat", 2020);     // NON compila: cannot find symbol
        Auto x = new Auto("Fiat", 2020);
        System.out.println(x);
    }
}
```

Output:

```text
Fiat 2020
```

---

## Domanda 15

### Testo

Cosa produce il seguente codice?  

```java
interface Corridore {
    void corre();
}
class Animale {
    public void corre() { System.out.println("corre veloce"); }
}
class Ghepardo extends Animale implements Corridore { }
// nel main:
new Ghepardo().corre();
```

### Risposta

**Compila** e stampa **`corre veloce`**.

### Spiegazione

`Ghepardo` non scrive `corre()`, ma lo **eredita** da `Animale`, dove è `public` e ha la stessa firma: il contratto dell'interfaccia `Corridore` è quindi rispettato.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `StdC_D15.java`

```java
public class StdC_D15 {
    interface Corridore {
        void corre();
    }

    static class Animale {
        public void corre() { System.out.println("corre veloce"); }
    }

    static class Ghepardo extends Animale implements Corridore { }

    public static void main(String[] args) {
        new Ghepardo().corre();
    }
}
```

Output:

```text
corre veloce
```

---

## Domanda 16

### Testo

Il seguente codice compila?  

```java
class Forma {
    double area() { return 0; }
}
class Cerchio implements Forma {
    double area() { return 3; }
}
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________________  
C) Non compila in nessun caso.

### Risposta

**B** (compila con una modifica): scrivere `class Cerchio extends Forma`.

### Spiegazione

`Forma` è una **classe**: non si può usare con `implements`, riservato alle interfacce. Il compilatore segnala `interface expected`.

### Tutorial Oracle

- Implementing an Interface: <https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html>  
- Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/subclasses.html>  

### Programma: `StdC_D16.java`

```java
public class StdC_D16 {
    static class Forma {
        double area() { return 0; }
    }

    static class Cerchio extends Forma {        // extends, non implements
        @Override
        double area() { return 3; }
    }

    public static void main(String[] args) {
        Forma f = new Cerchio();
        System.out.println(f.area());
    }
}
```

Output:

```text
3.0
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
System.out.println(dividi(8, 2));
```

### Risposta

Stampa **`F4`**.

### Spiegazione

`8 / 2` non genera eccezioni: il `catch` non viene eseguito; il `finally` stampa comunque `F`; poi viene stampato il valore restituito, `4`. Il blocco `finally` viene eseguito **prima che il metodo restituisca il controllo**, anche se nel `try` o nel `catch` c'è un `return`. Il valore restituito è stampato da `println` solo dopo.

### Tutorial Oracle

- The finally Block: <https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html>  

### Programma: `StdC_D17.java`

```java
public class StdC_D17 {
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
        System.out.println(dividi(8, 2));
    }
}
```

Output:

```text
F4
```

---

## Domanda 18

### Testo

Cosa produce il seguente frammento?  

```java
try {
    int x = 8 / 0;
    System.out.print("A");
} catch (Exception e) {
    System.out.print("B");
} catch (ArithmeticException e) {
    System.out.print("C");
}
```

### Risposta

**Non compila.** Il secondo `catch` è irraggiungibile.

### Spiegazione

I `catch` sono esaminati nell'ordine in cui sono scritti. `ArithmeticException` è una **sottoclasse** di `Exception`: tutte le eccezioni che potrebbe intercettare sono già catturate dal primo blocco. Il compilatore segnala `exception ArithmeticException has already been caught`. Correzione: scrivere **prima** il tipo più specifico.

### Tutorial Oracle

- The catch Blocks: <https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html>  
- What Is an Exception?: <https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html>  

### Programma: `StdC_D18.java`

```java
public class StdC_D18 {
    public static void main(String[] args) {
        try {
            int x = 8 / 0;
            System.out.print("A");
        } catch (ArithmeticException e) {        // prima il più specifico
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
