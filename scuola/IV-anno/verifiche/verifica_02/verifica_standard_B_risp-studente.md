# Verifica standard B: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Interfacce: vettore e polimorfismo

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
Pesabile[] v = { new Zaino(), new Mela(), new Zaino() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].peso();
System.out.println(tot + " " + new Mela().peso(4));
```

### Risposta

`16.0 12.0`

### Spiegazione

Il vettore di tipo `Pesabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `peso()` e la somma è `16.0`. `peso(int)` è un overload, scelto perché la chiamata ha un argomento: 4 · 3 = `12.0`.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `StdB_Vettore.java`

```java
public class StdB_Vettore {
    static interface Pesabile { double peso(); }
    static class Mela implements Pesabile {
        public double peso() { return 2; }
        public double peso(int n) { return n * 3; }
    }
    static class Zaino implements Pesabile { public double peso() { return 7; } }

    public static void main(String[] args) {
        Pesabile[] v = { new Zaino(), new Mela(), new Zaino() };
        double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].peso();
        System.out.println(tot + " " + new Mela().peso(4));
    }
}
```

Output:

```text
16.0 12.0
```

---

## Interfacce: classi astratte e super

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
}
// nel main:
Animale d = new Cucciolo();  System.out.println(d.tipo + " " + d.presenta());
```

### Risposta

`A cucciolo, zampe 3`

### Spiegazione

`Cucciolo.presenta()` richiama con `super` la versione ereditata; lì `zampe()` resta polimorfo e restituisce 3. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Animale`) e vale `A`.

### Tutorial Oracle

[Abstract Methods and Classes](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html)

### Programma: `StdB_Astratta.java`

```java
public class StdB_Astratta {
    static interface Presentabile { String presenta(); }
    static abstract class Animale implements Presentabile {
        String tipo = "A";  abstract int zampe();
        public String presenta() { return "zampe " + zampe(); }
    }
    static class Cane extends Animale { int zampe() { return 4; } }
    static class Cucciolo extends Cane {
        String tipo = "C";  int zampe() { return 3; }
        public String presenta() { return "cucciolo, " + super.presenta(); }
    }

    public static void main(String[] args) {
        Animale d = new Cucciolo();  System.out.println(d.tipo + " " + d.presenta());
    }
}
```

Output:

```text
A cucciolo, zampe 3
```

---

## Interfacce: creare oggetti

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Stampabile d = new Scontrino();
d.stampa();  delete d;
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

### Risposta

**A**: compila con la modifica: eliminare `delete d;`.

### Spiegazione

L'oggetto è di una classe concreta e il riferimento è di tipo `Stampabile`: corretto. L'errore è `delete`, che in Java non esiste.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdB_Istanza.java`

```java
public class StdB_Istanza {
    static interface Stampabile { void stampa(); }
    static class Scontrino implements Stampabile {
        public void stampa() { System.out.println("ok"); }
    }

    public static void main(String[] args) {
        Stampabile d = new Scontrino();
        d.stampa();
    }
}
```

Output:

```text
ok
```

---

## Interfacce ed eccezioni: clausola throws

### Domanda

Il seguente codice compila?  

```java
// ...
        throw new IllegalStateException("rete assente");
    }
}
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

### Risposta

**C**: compila così com'è.

### Spiegazione

`IllegalStateException` è una `RuntimeException`, quindi non controllata: un metodo che implementa può dichiararla anche se l'interfaccia non ha `throws`.

### Tutorial Oracle

[Overriding and Hiding Methods](https://docs.oracle.com/javase/tutorial/java/IandI/override.html)

### Programma: `StdB_Throws.java`

```java
public class StdB_Throws {
    static interface Inviabile { void invia(); }
    static class Messaggio implements Inviabile {
        public void invia() throws IllegalStateException {
            throw new IllegalStateException("rete assente");
        }
    }

    public static void main(String[] args) {
        Inviabile m = new Messaggio();
        try { m.invia(); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
rete assente
```

---

## Eccezioni: try e catch

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
    System.out.print("A ");  v[3] = 7;  System.out.print("B ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("C "); }
System.out.print("D");
```

### Risposta

`A B D`

### Spiegazione

Gli indici validi vanno da 0 a 3: `v[3]` è valido, non nasce nessuna eccezione e il `catch` non viene eseguito.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `StdB_Indice.java`

```java
public class StdB_Indice {
    public static void main(String[] args) {
        int[] v = new int[4];
        try {
            System.out.print("A ");  v[3] = 7;  System.out.print("B ");
        } catch (ArrayIndexOutOfBoundsException e) { System.out.print("C "); }
        System.out.print("D");
    }
}
```

Output:

```text
A B D
```

---

## Interfacce: tipo del riferimento

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Navigante n = new Barca();
n.salpa();  n.ancora();
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

### Risposta

**A**: compila con la modifica: `((Barca) n).ancora();` oppure dichiarare `Barca n` (accettabile anche aggiungere `ancora()` all'interfaccia).

### Spiegazione

Il compilatore guarda il tipo del riferimento: `Navigante` dichiara solo `salpa()`. Per chiamare `ancora()` serve un riferimento di tipo `Barca` o un cast.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdB_Riferimento.java`

```java
public class StdB_Riferimento {
    static interface Navigante { void salpa(); }
    static class Barca implements Navigante {
        public void salpa() { System.out.println("salpa"); }
        public void ancora() { System.out.println("ancora"); }
    }

    public static void main(String[] args) {
        Navigante n = new Barca();
        n.salpa();  ((Barca) n).ancora();
    }
}
```

Output:

```text
salpa
ancora
```

---

## Eccezioni: controllate e non controllate

### Domanda

Il seguente frammento compila?  

```java
// ...
Magazzino m = new Magazzino();
try { m.ritira(10); }
catch (ArithmeticException e) { System.out.println("errore"); }
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

### Risposta

**B**: compila con la modifica: gestire la chiamata con `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

### Spiegazione

`Exception` è controllata: chi chiama il metodo deve gestirla o dichiararla. Il `catch (ArithmeticException e)` non basta, perché copre solo una sottoclasse.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `StdB_Checked.java`

```java
public class StdB_Checked {
    static class Magazzino {
        private int scorta;
        void ritira(int x) throws Exception {
            if (x > scorta) throw new Exception("scorta insufficiente");
            scorta -= x;  }
    }

    public static void main(String[] args) {
        Magazzino m = new Magazzino();
        try { m.ritira(10); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
scorta insufficiente
```

---

## Eccezioni: propagazione fra metodi

### Domanda

Cosa stampa il seguente programma?  

```java
// ...
        catch (RuntimeException e) { System.out.print("M "); }
        System.out.print("N");  }
}
```

### Risposta

`H J M N`

### Spiegazione

In `g` nasce `ArrayIndexOutOfBoundsException`, che risale a `f`: si salta `I`, si esegue il `finally` (`J`) e, senza `catch`, si salta anche `K`. La cattura il `main` (è una `RuntimeException`): `L` è saltata, si stampano `M` e `N`.

### Tutorial Oracle

[What Is an Exception?](https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html)

### Programma: `StdB_Propaga.java`

```java
public class StdB_Propaga {
    static void g() {  int[] w = new int[2];
        System.out.print("H ");  System.out.print(w[2]);  }
    static void f() {
        try { g();  System.out.print("I "); }
        finally { System.out.print("J "); }  System.out.print("K ");
    }
    public static void main(String[] args) {
        try { f();  System.out.print("L "); }
        catch (RuntimeException e) { System.out.print("M "); }
        System.out.print("N");  }
}
```

Output:

```text
H J M N
```

---

## Eccezioni: definirne una nuova

### Domanda

Definire l'eccezione controllata `ScortaEsauritaException` e scrivere nella classe `Magazzino` il metodo `preleva()`, che diminuisce di uno la scorta; se è zero, lancia l'eccezione.  

```java
class Magazzino {
    private int scorta = 15;
    // scrivere qui il metodo preleva
}  // e qui sotto la classe dell'eccezione
```

### Risposta

Vedi il programma. Criteri: `extends Exception`; `throws ScortaEsauritaException` nel metodo; `throw new ...`; controllo `scorta == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

### Spiegazione

Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

### Tutorial Oracle

[Creating Exception Classes](https://docs.oracle.com/javase/tutorial/essential/exceptions/creating.html)

### Programma: `StdB_Propria.java`

```java
public class StdB_Propria {
    static class ScortaEsauritaException extends Exception {
        ScortaEsauritaException() { super("scorta esaurita"); }
    }
    static class Magazzino {
        private int scorta = 15;
        void preleva() throws ScortaEsauritaException {
            if (scorta == 0) throw new ScortaEsauritaException();
            scorta--;
        }
    }

    public static void main(String[] args) {
        Magazzino x = new Magazzino();
        int n = 0;
        try { while (true) { x.preleva(); n++; } }
        catch (ScortaEsauritaException e) { System.out.println(n + " volte, poi " + e.getMessage()); }
    }
}
```

Output:

```text
15 volte, poi scorta esaurita
```

---

## Eccezioni: finally, alias e copie

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
catch (IllegalArgumentException e) { System.out.print("no "); }
finally { System.out.print("fine "); }
System.out.println(a.get() + " " + b.get() + " " + a.equals(b));
```

### Risposta

`fine 6 5 false`

### Spiegazione

`c` è un alias di `a`, `b` è una copia con valore 9. Entrambe le chiamate hanno valori sufficienti: nessuna eccezione. `finally` si esegue in ogni caso. `a` vale 6, la copia 5; `equals` ereditato da `Object` confronta i riferimenti: `false`.

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `StdB_Finally.java`

```java
public class StdB_Finally {
    static class Scorta {
        private int pezzi;
        Scorta(int n) { pezzi = n; }  Scorta(Scorta o) { pezzi = o.pezzi; }
        void togli(int n) {
            if (n > pezzi) throw new IllegalArgumentException();
            pezzi -= n;  }
        int get() { return pezzi; }
    }

    public static void main(String[] args) {
        Scorta a = new Scorta(9);  Scorta b = new Scorta(a);  Scorta c = a;
        try { b.togli(4);  c.togli(3); }
        catch (IllegalArgumentException e) { System.out.print("no "); }
        finally { System.out.print("fine "); }
        System.out.println(a.get() + " " + b.get() + " " + a.equals(b));
    }
}
```

Output:

```text
fine 6 5 false
```

---

## Eccezioni: throw nel costruttore

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
try {
    Prodotto x = new Prodotto(-3);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

### Risposta

`prezzo errato`

### Spiegazione

La condizione `prezzo < 0` è vera per -3: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `StdB_Costruttore.java`

```java
public class StdB_Costruttore {
    static class Prodotto {
        private int prezzo;
        Prodotto(int prezzo) {
            if (prezzo < 0) throw new IllegalArgumentException("prezzo errato");
            this.prezzo = prezzo;  }
    }

    public static void main(String[] args) {
        try {
            Prodotto x = new Prodotto(-3);  System.out.println("creato");
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
prezzo errato
```

---

## Interfacce: scrivere una classe

### Domanda

Data l'interfaccia, scrivere la classe `Quadrato` che la implementa: `lato` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Quadrato di lato 3.0`.  

```java
interface Perimetrabile { double perimetro(); }
```

### Risposta

Vedi il programma. Criteri: `implements Perimetrabile`; `private double lato`; costruttore senza tipo di ritorno, con `this`; `perimetro()` e `toString()` entrambi `public`.

### Spiegazione

Con `implements Perimetrabile` la classe deve definire `perimetro()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `StdB_Scrivi.java`

```java
public class StdB_Scrivi {
    static interface Perimetrabile { double perimetro(); }
    static class Quadrato implements Perimetrabile {
        private double lato;
        Quadrato(double lato) { this.lato = lato; }
        public double perimetro() { return 4 * lato; }
        public String toString() { return "Quadrato di lato " + lato; }
    }

    public static void main(String[] args) {
        Quadrato x = new Quadrato(3);
        System.out.println(x + " -> " + x.perimetro());
    }
}
```

Output:

```text
Quadrato di lato 3.0 -> 12.0
```

