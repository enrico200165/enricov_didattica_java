# Verifica standard C: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Eccezioni: propagazione fra metodi

### Domanda

Cosa stampa il seguente programma?  

```java
// ...
        catch (RuntimeException e) { System.out.print("X "); }
        System.out.print("V");  }
}
```

### Risposta

`P U R S T V`

### Spiegazione

In `g` nasce `ArithmeticException`, che risale a `f`: si salta `Q`; `f` la cattura (`U`), poi esegue il `finally` (`R`) e prosegue (`S`). `f` termina normalmente, quindi il `main` stampa `T`, non entra nel suo `catch` e stampa `V`.

### Tutorial Oracle

[What Is an Exception?](https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html)

### Programma: `StdC_Propaga.java`

```java
public class StdC_Propaga {
    static void g() {  int d = 0;
        System.out.print("P ");  System.out.print(10 / d);  }
    static void f() {
        try { g();  System.out.print("Q "); }
        catch (RuntimeException e) { System.out.print("U "); }
        finally { System.out.print("R "); }  System.out.print("S ");
    }
    public static void main(String[] args) {
        try { f();  System.out.print("T "); }
        catch (RuntimeException e) { System.out.print("X "); }
        System.out.print("V");  }
}
```

Output:

```text
P U R S T V
```

---

## Interfacce: creare oggetti

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Apribile p = new Porta();
p.apri();  p = null;
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

### Risposta

**C**: compila così com'è.

### Spiegazione

Un riferimento di tipo `Apribile` può indicare un oggetto `Porta`; assegnare `null` è lecito. Non serve nessun `delete`.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdC_Istanza.java`

```java
public class StdC_Istanza {
    static interface Apribile { void apri(); }
    static class Porta implements Apribile {
        public void apri() { System.out.println("cric"); }
    }

    public static void main(String[] args) {
        Apribile p = new Porta();
        p.apri();  p = null;
    }
}
```

Output:

```text
cric
```

---

## Eccezioni: finally, alias e copie

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
catch (IllegalArgumentException e) { System.out.print("no "); }
finally { System.out.print("fine "); }
System.out.println(a.get() + " " + c.get() + " " + a.equals(c));
```

### Risposta

`no fine 50 80 false`

### Spiegazione

`b` è un alias di `a`, `c` è una copia con valore 80. Una delle chiamate chiede più del disponibile: lancia l'eccezione senza modificare l'oggetto e si stampa `no`. `finally` si esegue in ogni caso. `a` vale 50, la copia 80; `equals` ereditato da `Object` confronta i riferimenti: `false`.

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `StdC_Finally.java`

```java
public class StdC_Finally {
    static class Pila {
        private int carica;
        Pila(int n) { carica = n; }  Pila(Pila o) { carica = o.carica; }
        void usa(int n) {
            if (n > carica) throw new IllegalArgumentException();
            carica -= n;  }
        int get() { return carica; }
    }

    public static void main(String[] args) {
        Pila a = new Pila(80);  Pila b = a;  Pila c = new Pila(a);
        try { b.usa(30);  c.usa(90); }
        catch (IllegalArgumentException e) { System.out.print("no "); }
        finally { System.out.print("fine "); }
        System.out.println(a.get() + " " + c.get() + " " + a.equals(c));
    }
}
```

Output:

```text
no fine 50 80 false
```

---

## Eccezioni: controllate e non controllate

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main (che non ha clausola throws):
Batteria b = new Batteria();
b.usa(10);
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

### Risposta

**B**: compila con la modifica: gestire la chiamata con `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

### Spiegazione

`Exception` è controllata: chi chiama il metodo deve gestirla o dichiararla. Non basta che il metodo la dichiari con `throws`.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `StdC_Checked.java`

```java
public class StdC_Checked {
    static class Batteria {
        private int carica;
        void usa(int x) throws Exception {
            if (x > carica) throw new Exception("batteria scarica");
            carica -= x;  }
    }

    public static void main(String[] args) {
        Batteria b = new Batteria();
        try { b.usa(10); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
batteria scarica
```

---

## Eccezioni: definirne una nuova

### Domanda

Definire l'eccezione controllata `DistributoreVuotoException` e scrivere nella classe `Distributore` il metodo `eroga()`, che diminuisce di uno le lattine; se è zero, lancia l'eccezione.  

```java
class Distributore {
    private int lattine = 30;
    // scrivere qui il metodo eroga
}  // e qui sotto la classe dell'eccezione
```

### Risposta

Vedi il programma. Criteri: `extends Exception`; `throws DistributoreVuotoException` nel metodo; `throw new ...`; controllo `lattine == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

### Spiegazione

Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

### Tutorial Oracle

[Creating Exception Classes](https://docs.oracle.com/javase/tutorial/essential/exceptions/creating.html)

### Programma: `StdC_Propria.java`

```java
public class StdC_Propria {
    static class DistributoreVuotoException extends Exception {
        DistributoreVuotoException() { super("distributore vuoto"); }
    }
    static class Distributore {
        private int lattine = 30;
        void eroga() throws DistributoreVuotoException {
            if (lattine == 0) throw new DistributoreVuotoException();
            lattine--;
        }
    }

    public static void main(String[] args) {
        Distributore x = new Distributore();
        int n = 0;
        try { while (true) { x.eroga(); n++; } }
        catch (DistributoreVuotoException e) { System.out.println(n + " volte, poi " + e.getMessage()); }
    }
}
```

Output:

```text
30 volte, poi distributore vuoto
```

---

## Interfacce: vettore e polimorfismo

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
Durata[] v = { new Spot(), new Spot(), new Film() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].minuti();
System.out.println(tot + " " + new Film().minuti(2));
```

### Risposta

`92.0 120.0`

### Spiegazione

Il vettore di tipo `Durata` contiene oggetti di classi diverse: per ciascuno si esegue il suo `minuti()` e la somma è `92.0`. `minuti(int)` è un overload, scelto perché la chiamata ha un argomento: 2 · 60 = `120.0`.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `StdC_Vettore.java`

```java
public class StdC_Vettore {
    static interface Durata { double minuti(); }
    static class Film implements Durata {
        public double minuti() { return 90; }
        public double minuti(int n) { return n * 60; }
    }
    static class Spot implements Durata { public double minuti() { return 1; } }

    public static void main(String[] args) {
        Durata[] v = { new Spot(), new Spot(), new Film() };
        double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].minuti();
        System.out.println(tot + " " + new Film().minuti(2));
    }
}
```

Output:

```text
92.0 120.0
```

---

## Interfacce: classi astratte e super

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
}
// nel main:
Strumento d = new Basso();  System.out.println(d.tipo + " " + d.testo());
```

### Risposta

`ST basso, corde 4`

### Spiegazione

`Basso.testo()` richiama con `super` la versione ereditata; lì `corde()` resta polimorfo e restituisce 4. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Strumento`) e vale `ST`.

### Tutorial Oracle

[Abstract Methods and Classes](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html)

### Programma: `StdC_Astratta.java`

```java
public class StdC_Astratta {
    static interface Stampabile { String testo(); }
    static abstract class Strumento implements Stampabile {
        String tipo = "ST";  abstract int corde();
        public String testo() { return "corde " + corde(); }
    }
    static class Chitarra extends Strumento { int corde() { return 6; } }
    static class Basso extends Chitarra {
        String tipo = "BA";  int corde() { return 4; }
        public String testo() { return "basso, " + super.testo(); }
    }

    public static void main(String[] args) {
        Strumento d = new Basso();  System.out.println(d.tipo + " " + d.testo());
    }
}
```

Output:

```text
ST basso, corde 4
```

---

## Eccezioni: throw nel costruttore

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
try {
    Persona x = new Persona(5);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

### Risposta

`creato`

### Spiegazione

La condizione `eta < 0` è falsa per 5: il costruttore termina normalmente, si stampa `creato` e il `catch` non viene eseguito.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `StdC_Costruttore.java`

```java
public class StdC_Costruttore {
    static class Persona {
        private int eta;
        Persona(int eta) {
            if (eta < 0) throw new IllegalArgumentException("eta errata");
            this.eta = eta;  }
    }

    public static void main(String[] args) {
        try {
            Persona x = new Persona(5);  System.out.println("creato");
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
creato
```

---

## Eccezioni: try e catch

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
    System.out.print("P ");  v[2] = 7;  System.out.print("Q ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("R "); }
System.out.print("S");
```

### Risposta

`P R S`

### Spiegazione

Gli indici validi vanno da 0 a 1: `v[2]` lancia `ArrayIndexOutOfBoundsException`. La stampa di `Q` è saltata, si esegue il `catch` e il programma prosegue.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `StdC_Indice.java`

```java
public class StdC_Indice {
    public static void main(String[] args) {
        int[] v = new int[2];
        try {
            System.out.print("P ");  v[2] = 7;  System.out.print("Q ");
        } catch (ArrayIndexOutOfBoundsException e) { System.out.print("R "); }
        System.out.print("S");
    }
}
```

Output:

```text
P R S
```

---

## Interfacce ed eccezioni: clausola throws

### Domanda

Il seguente codice compila?  

```java
// ...
}
// nel main (senza throws):
Leggibile r = new Archivio();  r.leggi();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

### Risposta

**B**: compila con la modifica: racchiudere la chiamata in `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

### Spiegazione

Il riferimento è di tipo `Leggibile`, il cui metodo dichiara `throws Exception`. Il compilatore guarda il tipo del riferimento, non l'oggetto: la chiamata va gestita anche se `Archivio` non lancia nulla.

### Tutorial Oracle

[Overriding and Hiding Methods](https://docs.oracle.com/javase/tutorial/java/IandI/override.html)

### Programma: `StdC_Throws.java`

```java
public class StdC_Throws {
    static interface Leggibile { void leggi() throws Exception; }
    static class Archivio implements Leggibile {
        public void leggi() { System.out.println("file rotto"); }
    }

    public static void main(String[] args) {
        Leggibile r = new Archivio();
        try { r.leggi(); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
file rotto
```

---

## Interfacce: scrivere una classe

### Domanda

Data l'interfaccia, scrivere la classe `Cubo` che la implementa: `spigolo` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Cubo di spigolo 2.0`.  

```java
interface Solido { double volume(); }
```

### Risposta

Vedi il programma. Criteri: `implements Solido`; `private double spigolo`; costruttore senza tipo di ritorno, con `this`; `volume()` e `toString()` entrambi `public`.

### Spiegazione

Con `implements Solido` la classe deve definire `volume()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `StdC_Scrivi.java`

```java
public class StdC_Scrivi {
    static interface Solido { double volume(); }
    static class Cubo implements Solido {
        private double spigolo;
        Cubo(double spigolo) { this.spigolo = spigolo; }
        public double volume() { return spigolo * spigolo * spigolo; }
        public String toString() { return "Cubo di spigolo " + spigolo; }
    }

    public static void main(String[] args) {
        Cubo x = new Cubo(2);
        System.out.println(x + " -> " + x.volume());
    }
}
```

Output:

```text
Cubo di spigolo 2.0 -> 8.0
```

---

## Interfacce: tipo del riferimento

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Ascoltabile r = new Radio();
r.play();  r.sintonizza();
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

### Risposta

**B**: compila con la modifica: `((Radio) r).sintonizza();` oppure dichiarare `Radio r` (accettabile anche aggiungere `sintonizza()` all'interfaccia).

### Spiegazione

Il compilatore guarda il tipo del riferimento: `Ascoltabile` dichiara solo `play()`. Per chiamare `sintonizza()` serve un riferimento di tipo `Radio` o un cast.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdC_Riferimento.java`

```java
public class StdC_Riferimento {
    static interface Ascoltabile { void play(); }
    static class Radio implements Ascoltabile {
        public void play() { System.out.println("play"); }
        public void sintonizza() { System.out.println("sintonizza"); }
    }

    public static void main(String[] args) {
        Ascoltabile r = new Radio();
        r.play();  ((Radio) r).sintonizza();
    }
}
```

Output:

```text
play
sintonizza
```

