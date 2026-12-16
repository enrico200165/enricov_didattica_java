# Verifica standard A: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Interfacce: creare oggetti

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Suonabile s = new Suonabile();
s.suona();  delete s;
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

### Risposta

**C**: compila con la modifica: `new Chitarra()` al posto di `new Suonabile()` ed eliminare `delete s;` (servono entrambe).

### Spiegazione

Un'interfaccia non si può istanziare con `new`: serve una classe che la implementa. Inoltre in Java `delete` non esiste, la memoria è liberata dal garbage collector.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdA_Istanza.java`

```java
public class StdA_Istanza {
    static interface Suonabile { void suona(); }
    static class Chitarra implements Suonabile {
        public void suona() { System.out.println("dlin"); }
    }

    public static void main(String[] args) {
        Suonabile s = new Chitarra();
        s.suona();
    }
}
```

Output:

```text
dlin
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

`no fine 30 50 false`

### Spiegazione

`b` è un alias di `a`, `c` è una copia con valore 50. Una delle chiamate chiede più del disponibile: lancia l'eccezione senza modificare l'oggetto e si stampa `no`. `finally` si esegue in ogni caso. `a` vale 30, la copia 50; `equals` ereditato da `Object` confronta i riferimenti: `false`.

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `StdA_Finally.java`

```java
public class StdA_Finally {
    static class Conto {
        private int saldo;
        Conto(int n) { saldo = n; }  Conto(Conto o) { saldo = o.saldo; }
        void preleva(int n) {
            if (n > saldo) throw new IllegalArgumentException();
            saldo -= n;  }
        int get() { return saldo; }
    }

    public static void main(String[] args) {
        Conto a = new Conto(50);  Conto b = a;  Conto c = new Conto(a);
        try { b.preleva(20);  c.preleva(80); }
        catch (IllegalArgumentException e) { System.out.print("no "); }
        finally { System.out.print("fine "); }
        System.out.println(a.get() + " " + c.get() + " " + a.equals(c));
    }
}
```

Output:

```text
no fine 30 50 false
```

---

## Interfacce: vettore e polimorfismo

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
Pagabile[] v = { new Biglietto(), new Abbonamento(), new Biglietto() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].costo();
System.out.println(tot + " " + new Biglietto().costo(3));
```

### Risposta

`46.0 15.0`

### Spiegazione

Il vettore di tipo `Pagabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `costo()` e la somma è `46.0`. `costo(int)` è un overload, scelto perché la chiamata ha un argomento: 3 · 5 = `15.0`.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `StdA_Vettore.java`

```java
public class StdA_Vettore {
    static interface Pagabile { double costo(); }
    static class Biglietto implements Pagabile {
        public double costo() { return 8; }
        public double costo(int n) { return n * 5; }
    }
    static class Abbonamento implements Pagabile { public double costo() { return 30; } }

    public static void main(String[] args) {
        Pagabile[] v = { new Biglietto(), new Abbonamento(), new Biglietto() };
        double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].costo();
        System.out.println(tot + " " + new Biglietto().costo(3));
    }
}
```

Output:

```text
46.0 15.0
```

---

## Interfacce: classi astratte e super

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
}
// nel main:
Veicolo d = new Sidecar();  System.out.println(d.tipo + " " + d.descrivi());
```

### Risposta

`V sidecar, ruote 3`

### Spiegazione

`Sidecar.descrivi()` richiama con `super` la versione ereditata; lì `ruote()` resta polimorfo e restituisce 3. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Veicolo`) e vale `V`.

### Tutorial Oracle

[Abstract Methods and Classes](https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html)

### Programma: `StdA_Astratta.java`

```java
public class StdA_Astratta {
    static interface Descrivibile { String descrivi(); }
    static abstract class Veicolo implements Descrivibile {
        String tipo = "V";  abstract int ruote();
        public String descrivi() { return "ruote " + ruote(); }
    }
    static class Moto extends Veicolo { int ruote() { return 2; } }
    static class Sidecar extends Moto {
        String tipo = "S";  int ruote() { return 3; }
        public String descrivi() { return "sidecar, " + super.descrivi(); }
    }

    public static void main(String[] args) {
        Veicolo d = new Sidecar();  System.out.println(d.tipo + " " + d.descrivi());
    }
}
```

Output:

```text
V sidecar, ruote 3
```

---

## Eccezioni: propagazione fra metodi

### Domanda

Cosa stampa il seguente programma?  

```java
// ...
        catch (RuntimeException e) { System.out.print("F "); }
        System.out.print("G");  }
}
```

### Risposta

`A C F G`

### Spiegazione

In `g` nasce `NullPointerException`, che risale a `f`: si salta `B`, si esegue il `finally` (`C`) e, senza `catch`, si salta anche `D`. La cattura il `main` (è una `RuntimeException`): `E` è saltata, si stampano `F` e `G`.

### Tutorial Oracle

[What Is an Exception?](https://docs.oracle.com/javase/tutorial/essential/exceptions/definition.html)

### Programma: `StdA_Propaga.java`

```java
public class StdA_Propaga {
    static void g() {  String s = null;
        System.out.print("A ");  System.out.print(s.length());  }
    static void f() {
        try { g();  System.out.print("B "); }
        finally { System.out.print("C "); }  System.out.print("D ");
    }
    public static void main(String[] args) {
        try { f();  System.out.print("E "); }
        catch (RuntimeException e) { System.out.print("F "); }
        System.out.print("G");  }
}
```

Output:

```text
A C F G
```

---

## Interfacce: scrivere una classe

### Domanda

Data l'interfaccia, scrivere la classe `Cerchio` che la implementa: `raggio` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Cerchio di raggio 2.0`.  

```java
interface Misurabile { double area(); }
```

### Risposta

Vedi il programma. Criteri: `implements Misurabile`; `private double raggio`; costruttore senza tipo di ritorno, con `this`; `area()` e `toString()` entrambi `public`.

### Spiegazione

Con `implements Misurabile` la classe deve definire `area()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `StdA_Scrivi.java`

```java
public class StdA_Scrivi {
    static interface Misurabile { double area(); }
    static class Cerchio implements Misurabile {
        private double raggio;
        Cerchio(double raggio) { this.raggio = raggio; }
        public double area() { return Math.PI * raggio * raggio; }
        public String toString() { return "Cerchio di raggio " + raggio; }
    }

    public static void main(String[] args) {
        Cerchio x = new Cerchio(2);
        System.out.println(x + " -> " + x.area());
    }
}
```

Output:

```text
Cerchio di raggio 2.0 -> 12.566370614359172
```

---

## Eccezioni: try e catch

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
    System.out.print("1 ");  v[3] = 7;  System.out.print("2 ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("3 "); }
System.out.print("4");
```

### Risposta

`1 3 4`

### Spiegazione

Gli indici validi vanno da 0 a 2: `v[3]` lancia `ArrayIndexOutOfBoundsException`. La stampa di `2` è saltata, si esegue il `catch` e il programma prosegue.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `StdA_Indice.java`

```java
public class StdA_Indice {
    public static void main(String[] args) {
        int[] v = new int[3];
        try {
            System.out.print("1 ");  v[3] = 7;  System.out.print("2 ");
        } catch (ArrayIndexOutOfBoundsException e) { System.out.print("3 "); }
        System.out.print("4");
    }
}
```

Output:

```text
1 3 4
```

---

## Interfacce ed eccezioni: clausola throws

### Domanda

Il seguente codice compila?  

```java
// ...
        throw new Exception("disco pieno");
    }
}
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

### Risposta

**A**: compila con la modifica: aggiungere `throws Exception` a `salva()` nell'interfaccia; oppure togliere il `throws` e lanciare una `RuntimeException` (o gestire l'eccezione nel metodo).

### Spiegazione

Un metodo che implementa non può dichiarare eccezioni controllate in più rispetto a quello dell'interfaccia: chi usa un riferimento `Salvabile` non saprebbe di doverle gestire.

### Tutorial Oracle

[Overriding and Hiding Methods](https://docs.oracle.com/javase/tutorial/java/IandI/override.html)

### Programma: `StdA_Throws.java`

```java
public class StdA_Throws {
    static interface Salvabile { void salva() throws Exception; }
    static class Documento implements Salvabile {
        public void salva() throws Exception {
            throw new Exception("disco pieno");
        }
    }

    public static void main(String[] args) {
        Salvabile s = new Documento();
        try { s.salva(); }
        catch (Exception e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
disco pieno
```

---

## Interfacce: tipo del riferimento

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main:
Volante v = new Aereo();
v.decolla();  v.atterra();
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

### Risposta

**C**: compila con la modifica: `((Aereo) v).atterra();` oppure dichiarare `Aereo v` (accettabile anche aggiungere `atterra()` all'interfaccia).

### Spiegazione

Il compilatore guarda il tipo del riferimento: `Volante` dichiara solo `decolla()`. Per chiamare `atterra()` serve un riferimento di tipo `Aereo` o un cast.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `StdA_Riferimento.java`

```java
public class StdA_Riferimento {
    static interface Volante { void decolla(); }
    static class Aereo implements Volante {
        public void decolla() { System.out.println("decolla"); }
        public void atterra() { System.out.println("atterra"); }
    }

    public static void main(String[] args) {
        Volante v = new Aereo();
        v.decolla();  ((Aereo) v).atterra();
    }
}
```

Output:

```text
decolla
atterra
```

---

## Eccezioni: controllate e non controllate

### Domanda

Il seguente frammento compila?  

```java
// ...
// nel main (che non ha clausola throws):
Conto c = new Conto();
c.preleva(10);
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

### Risposta

**B**: compila così com'è.

### Spiegazione

`RuntimeException` non è controllata: il chiamante non è obbligato a gestirla. Compila; in esecuzione l'eccezione viene lanciata (il valore iniziale è 0) e il programma termina.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `StdA_Checked.java`

```java
public class StdA_Checked {
    static class Conto {
        private int saldo;
        void preleva(int x) throws RuntimeException {
            if (x > saldo) throw new RuntimeException("fondi insufficienti");
            saldo -= x;  }
    }

    public static void main(String[] args) {
        Conto c = new Conto();
        try { c.preleva(10); }
        catch (RuntimeException e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
fondi insufficienti
```

---

## Eccezioni: definirne una nuova

### Domanda

Definire l'eccezione controllata `PostiEsauritiException` e scrivere nella classe `Corso` il metodo `iscrivi()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Corso {
    private int postiLiberi = 20;
    // scrivere qui il metodo iscrivi
}  // e qui sotto la classe dell'eccezione
```

### Risposta

Vedi il programma. Criteri: `extends Exception`; `throws PostiEsauritiException` nel metodo; `throw new ...`; controllo `postiLiberi == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

### Spiegazione

Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

### Tutorial Oracle

[Creating Exception Classes](https://docs.oracle.com/javase/tutorial/essential/exceptions/creating.html)

### Programma: `StdA_Propria.java`

```java
public class StdA_Propria {
    static class PostiEsauritiException extends Exception {
        PostiEsauritiException() { super("posti esauriti"); }
    }
    static class Corso {
        private int postiLiberi = 20;
        void iscrivi() throws PostiEsauritiException {
            if (postiLiberi == 0) throw new PostiEsauritiException();
            postiLiberi--;
        }
    }

    public static void main(String[] args) {
        Corso x = new Corso();
        int n = 0;
        try { while (true) { x.iscrivi(); n++; } }
        catch (PostiEsauritiException e) { System.out.println(n + " volte, poi " + e.getMessage()); }
    }
}
```

Output:

```text
20 volte, poi posti esauriti
```

---

## Eccezioni: throw nel costruttore

### Domanda

Cosa stampa il seguente frammento?  

```java
// ...
try {
    Studente x = new Studente(12);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

### Risposta

`voto errato`

### Spiegazione

La condizione `voto > 10` è vera per 12: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `StdA_Costruttore.java`

```java
public class StdA_Costruttore {
    static class Studente {
        private int voto;
        Studente(int voto) {
            if (voto > 10) throw new IllegalArgumentException("voto errato");
            this.voto = voto;  }
    }

    public static void main(String[] args) {
        try {
            Studente x = new Studente(12);  System.out.println("creato");
        } catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
    }
}
```

Output:

```text
voto errato
```

