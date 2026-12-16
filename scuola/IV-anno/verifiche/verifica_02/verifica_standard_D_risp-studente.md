# Verifica standard D: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Interfacce: classi astratte e super

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
}
// nel main:
Stanza d = new Suite();  System.out.println(d.tipo + " " + d.mostra());
```

### Risposta

`S suite, letti 2`

### Spiegazione

`Suite.mostra()` richiama con `super` la versione ereditata; lì `letti()` resta polimorfo e restituisce 2. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Stanza`) e vale `S`.

### Tutorial Oracle

[Abstract Methods and Classes](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html)

### Programma: `StdD_Astratta.java`

```java
public class StdD_Astratta {
    static interface Visibile { String mostra(); }
    static abstract class Stanza implements Visibile {
        String tipo = "S";  abstract int letti();
        public String mostra() { return "letti " + letti(); }
    }
    static class Camera extends Stanza { int letti() { return 1; } }
    static class Suite extends Camera {
        String tipo = "K";  int letti() { return 2; }
        public String mostra() { return "suite, " + super.mostra(); }
    }

    public static void main(String[] args) {
        Stanza d = new Suite();  System.out.println(d.tipo + " " + d.mostra());
    }
}
```

Output:

```text
S suite, letti 2
```

---

## Interfacce: tipo del riferimento

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Guidabile g = new Auto();
g.parti();  ((Auto) g).parcheggia();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

### Risposta

**A**: compila così com'è.

### Spiegazione

Il cast a `Auto` permette di chiamare `parcheggia()`; l'oggetto è davvero un `Auto`, quindi anche l'esecuzione va a buon fine.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdD_Riferimento.java`

```java
public class StdD_Riferimento {
    static interface Guidabile { void parti(); }
    static class Auto implements Guidabile {
        public void parti() { System.out.println("parti"); }
        public void parcheggia() { System.out.println("parcheggia"); }
    }

    public static void main(String[] args) {
        Guidabile g = new Auto();
        g.parti();  ((Auto) g).parcheggia();
    }
}
```

Output:

```text
parti
parcheggia
```

---

## Eccezioni: definirne una nuova

### Domanda

Definire l'eccezione controllata `ParcheggioPienoException` e scrivere nella classe `Parcheggio` il metodo `entra()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Parcheggio {
    private int postiLiberi = 25;
    // scrivere qui il metodo entra
}  // e qui sotto la classe dell'eccezione
```

### Risposta

Vedi il programma. Criteri: `extends Exception`; `throws ParcheggioPienoException` nel metodo; `throw new ...`; controllo `postiLiberi == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

### Spiegazione

Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

### Tutorial Oracle

[Creating Exception Classes](https://docs.oracle.com/javase/tutorial/essential/exceptions/creating.html)

### Programma: `StdD_Propria.java`

```java
public class StdD_Propria {
    static class ParcheggioPienoException extends Exception {
        ParcheggioPienoException() { super("parcheggio pieno"); }
    }
    static class Parcheggio {
        private int postiLiberi = 25;
        void entra() throws ParcheggioPienoException {
            if (postiLiberi == 0) throw new ParcheggioPienoException();
            postiLiberi--;
        }
    }

    public static void main(String[] args) {
        Parcheggio x = new Parcheggio();
        int n = 0;
        try { while (true) { x.entra(); n++; } }
        catch (ParcheggioPienoException e) { System.out.println(n + " volte, poi " + e.getMessage()); }
    }
}
```

Output:

```text
25 volte, poi parcheggio pieno
```

---

## Interfacce: scrivere una classe

### Domanda

Data l'interfaccia, scrivere la classe `Abbonamento` che la implementa (10 euro al mese): `mesi` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Abbonamento di mesi 6.0`.  

```java
interface Tariffabile { double costo(); }
```

### Risposta

Vedi il programma. Criteri: `implements Tariffabile`; `private double mesi`; costruttore senza tipo di ritorno, con `this`; `costo()` e `toString()` entrambi `public`.

### Spiegazione

Con `implements Tariffabile` la classe deve definire `costo()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `StdD_Scrivi.java`

```java
public class StdD_Scrivi {
    static interface Tariffabile { double costo(); }
    static class Abbonamento implements Tariffabile {
        private double mesi;
        Abbonamento(double mesi) { this.mesi = mesi; }
        public double costo() { return mesi * 10; }
        public String toString() { return "Abbonamento di mesi " + mesi; }
    }

    public static void main(String[] args) {
        Abbonamento x = new Abbonamento(6);
        System.out.println(x + " -> " + x.costo());
    }
}
```

Output:

```text
Abbonamento di mesi 6.0 -> 60.0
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

`no fine 40 25 false`

### Spiegazione

`c` è un alias di `a`, `b` è una copia con valore 40. Una delle chiamate chiede più del disponibile: lancia l'eccezione senza modificare l'oggetto e si stampa `no`. `finally` si esegue in ogni caso. `a` vale 40, la copia 25; `equals` ereditato da `Object` confronta i riferimenti: `false`.

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `StdD_Finally.java`

```java
public class StdD_Finally {
    static class Credito {
        private int punti;
        Credito(int n) { punti = n; }  Credito(Credito o) { punti = o.punti; }
        void spendi(int n) {
            if (n > punti) throw new IllegalArgumentException();
            punti -= n;  }
        int get() { return punti; }
    }

    public static void main(String[] args) {
        Credito a = new Credito(40);  Credito b = new Credito(a);  Credito c = a;
        try { b.spendi(15);  c.spendi(60); }
        catch (IllegalArgumentException e) { System.out.print("no "); }
        finally { System.out.print("fine "); }
        System.out.println(a.get() + " " + b.get() + " " + a.equals(b));
    }
}
```

Output:

```text
no fine 40 25 false
```

---

## Eccezioni: throw nel costruttore

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
try {
    Serbatoio x = new Serbatoio(60);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

### Risposta

`troppi litri`

### Spiegazione

La condizione `litri > 50` è vera per 60: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `StdD_Costruttore.java`

```java
public class StdD_Costruttore {
    static class Serbatoio {
        private int litri;
        Serbatoio(int litri) {
            if (litri > 50) throw new IllegalArgumentException("troppi litri");
            this.litri = litri;  }
    }

    public static void main(String[] args) {
        try {
            Serbatoio x = new Serbatoio(60);  System.out.println("creato");
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
troppi litri
```

---

## Eccezioni: propagazione fra metodi

### Domanda

Cosa stampa il seguente programma?  

```java
// ...
        catch (RuntimeException e) { System.out.print("6 "); }
        System.out.print("7");  }
}
```

### Risposta

`1 3 6 7`

### Spiegazione

In `g` nasce `NumberFormatException`, che risale a `f`: si salta `2`, si esegue il `finally` (`3`) e, senza `catch`, si salta anche `4`. La cattura il `main` (è una `RuntimeException`): `5` è saltata, si stampano `6` e `7`.

### Tutorial Oracle

[What Is an Exception?](https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html)

### Programma: `StdD_Propaga.java`

```java
public class StdD_Propaga {
    static void g() {  String s = "dieci";
        System.out.print("1 ");  System.out.print(Integer.parseInt(s));  }
    static void f() {
        try { g();  System.out.print("2 "); }
        finally { System.out.print("3 "); }  System.out.print("4 ");
    }
    public static void main(String[] args) {
        try { f();  System.out.print("5 "); }
        catch (RuntimeException e) { System.out.print("6 "); }
        System.out.print("7");  }
}
```

Output:

```text
1 3 6 7
```

---

## Eccezioni: controllate e non controllate

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main (che non ha clausola throws):
Tessera t = new Tessera();
t.paga(10);
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

### Risposta

**C**: compila con la modifica: gestire la chiamata con `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

### Spiegazione

`Exception` è controllata: chi chiama il metodo deve gestirla o dichiararla. Non basta che il metodo la dichiari con `throws`.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `StdD_Checked.java`

```java
public class StdD_Checked {
    static class Tessera {
        private int credito;
        void paga(int x) throws Exception {
            if (x > credito) throw new Exception("credito esaurito");
            credito -= x;  }
    }

    public static void main(String[] args) {
        Tessera t = new Tessera();
        try { t.paga(10); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
credito esaurito
```

---

## Interfacce: vettore e polimorfismo

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
Contabile[] v = { new Quiz(), new Quiz(), new Progetto() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].punti();
System.out.println(tot + " " + new Quiz().punti(6));
```

### Risposta

`17.0 12.0`

### Spiegazione

Il vettore di tipo `Contabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `punti()` e la somma è `17.0`. `punti(int)` è un overload, scelto perché la chiamata ha un argomento: 6 · 2 = `12.0`.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `StdD_Vettore.java`

```java
public class StdD_Vettore {
    static interface Contabile { double punti(); }
    static class Quiz implements Contabile {
        public double punti() { return 4; }
        public double punti(int n) { return n * 2; }
    }
    static class Progetto implements Contabile { public double punti() { return 9; } }

    public static void main(String[] args) {
        Contabile[] v = { new Quiz(), new Quiz(), new Progetto() };
        double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].punti();
        System.out.println(tot + " " + new Quiz().punti(6));
    }
}
```

Output:

```text
17.0 12.0
```

---

## Eccezioni: try e catch

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
    System.out.print("X ");  v[-1] = 7;  System.out.print("Y ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("Z "); }
System.out.print("W");
```

### Risposta

`X Z W`

### Spiegazione

Gli indici validi vanno da 0 a 4: `v[-1]` lancia `ArrayIndexOutOfBoundsException`. La stampa di `Y` è saltata, si esegue il `catch` e il programma prosegue.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `StdD_Indice.java`

```java
public class StdD_Indice {
    public static void main(String[] args) {
        int[] v = new int[5];
        try {
            System.out.print("X ");  v[-1] = 7;  System.out.print("Y ");
        } catch (ArrayIndexOutOfBoundsException e) { System.out.print("Z "); }
        System.out.print("W");
    }
}
```

Output:

```text
X Z W
```

---

## Interfacce ed eccezioni: clausola throws

### Domanda

Il seguente codice compila?  

```java
// ...
        throw new Exception("memoria piena");
    }
}
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

### Risposta

**C**: compila con la modifica: aggiungere `throws Exception` a `carica()` nell'interfaccia; oppure togliere il `throws` e lanciare una `RuntimeException` (o gestire l'eccezione nel metodo).

### Spiegazione

Un metodo che implementa non può dichiarare eccezioni controllate in più rispetto a quello dell'interfaccia: chi usa un riferimento `Caricabile` non saprebbe di doverle gestire.

### Tutorial Oracle

[Overriding and Hiding Methods](https://docs.oracle.com/javase/tutorial/java/IandI/override.html)

### Programma: `StdD_Throws.java`

```java
public class StdD_Throws {
    static interface Caricabile { void carica() throws Exception; }
    static class Video implements Caricabile {
        public void carica() throws Exception {
            throw new Exception("memoria piena");
        }
    }

    public static void main(String[] args) {
        Caricabile c = new Video();
        try { c.carica(); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
memoria piena
```

---

## Interfacce: creare oggetti

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Ricaricabile t = new Ricaricabile();
t.ricarica();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

### Risposta

**B**: compila con la modifica: `new Telefono()` al posto di `new Ricaricabile()`.

### Spiegazione

Un'interfaccia non si può istanziare con `new`: serve un oggetto di una classe che la implementa.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdD_Istanza.java`

```java
public class StdD_Istanza {
    static interface Ricaricabile { void ricarica(); }
    static class Telefono implements Ricaricabile {
        public void ricarica() { System.out.println("bip"); }
    }

    public static void main(String[] args) {
        Ricaricabile t = new Telefono();
        t.ricarica();
    }
}
```

Output:

```text
bip
```

