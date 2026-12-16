<div style="font-family:Arial; font-size:11.5pt">

**Verifica di Informatica nr. ______   Classe ______   Data ____________   Aula ______**

**Cognome e nome dello studente:** ______________________________________

<div style="font-size:1.5em; font-weight:bold">

- Non è necessario rispondere a tutte le domande.
- Su ogni foglio, in fondo a destra, vanno apposte le iniziali Cognome Nome.
- Normalmente non è consentito lasciare l'aula durante la verifica.
- A meno che lo studente non disponga di autorizzazione scritta accettata dalla scuola, la semplice presenza di cellulari o tablet, anche spenti, comporta nota disciplinare.

</div>

Domande a scelta e domande che chiedono un output: la risposta va spiegata nelle due righe previste. Lo scopo delle spiegazioni è dimostrare che la risposta non è stata scelta a caso: senza spiegazione ci saranno zero punti.

Domande di scrittura del codice: rispondere nello spazio indicato. Il codice è Java; le importazioni necessarie si considerano presenti.

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Pesabile { double peso(); }
class Mela implements Pesabile {
    public double peso() { return 2; }
    public double peso(int n) { return n * 3; }
}
class Zaino implements Pesabile { public double peso() { return 7; } }
// nel main:
Pesabile[] v = { new Zaino(), new Mela(), new Zaino() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].peso();
System.out.println(tot + " " + new Mela().peso(4));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Presentabile { String presenta(); }
abstract class Animale implements Presentabile {
    String tipo = "A";  abstract int zampe();
    public String presenta() { return "zampe " + zampe(); }
}
class Cane extends Animale { int zampe() { return 4; } }
class Cucciolo extends Cane {
    String tipo = "C";  int zampe() { return 3; }
    public String presenta() { return "cucciolo, " + super.presenta(); }
}
// nel main:
Animale d = new Cucciolo();  System.out.println(d.tipo + " " + d.presenta());
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Stampabile { void stampa(); }
class Scontrino implements Stampabile {
    public void stampa() { System.out.println("ok"); }
}
// nel main:
Stampabile d = new Scontrino();
d.stampa();  delete d;
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente codice compila?  

```java
interface Inviabile { void invia(); }
class Messaggio implements Inviabile {
    public void invia() throws IllegalStateException {
        throw new IllegalStateException("rete assente");
    }
}
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
int[] v = new int[4];
try {
    System.out.print("A ");  v[3] = 7;  System.out.print("B ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("C "); }
System.out.print("D");
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Navigante { void salpa(); }
class Barca implements Navigante {
    public void salpa() { System.out.println("salpa"); }
    public void ancora() { System.out.println("ancora"); }
}
// nel main:
Navigante n = new Barca();
n.salpa();  n.ancora();
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
class Magazzino {
    private int scorta;
    void ritira(int x) throws Exception {
        if (x > scorta) throw new Exception("scorta insufficiente");
        scorta -= x;  }
}
// nel main (che non ha clausola throws):
Magazzino m = new Magazzino();
try { m.ritira(10); }
catch (ArithmeticException e) { System.out.println("errore"); }
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente programma?  

```java
public class Prova {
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

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Definire l'eccezione controllata `ScortaEsauritaException` e scrivere nella classe `Magazzino` il metodo `preleva()`, che diminuisce di uno la scorta; se è zero, lancia l'eccezione.  

```java
class Magazzino {
    private int scorta = 15;
    // scrivere qui il metodo preleva
}  // e qui sotto la classe dell'eccezione
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
class Scorta {
    private int pezzi;
    Scorta(int n) { pezzi = n; }  Scorta(Scorta o) { pezzi = o.pezzi; }
    void togli(int n) {
        if (n > pezzi) throw new IllegalArgumentException();
        pezzi -= n;  }
    int get() { return pezzi; }
}
// nel main:
Scorta a = new Scorta(9);  Scorta b = new Scorta(a);  Scorta c = a;
try { b.togli(4);  c.togli(3); }
catch (IllegalArgumentException e) { System.out.print("no "); }
finally { System.out.print("fine "); }
System.out.println(a.get() + " " + b.get() + " " + a.equals(b));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
class Prodotto {
    private int prezzo;
    Prodotto(int prezzo) {
        if (prezzo < 0) throw new IllegalArgumentException("prezzo errato");
        this.prezzo = prezzo;  }
}
// nel main:
try {
    Prodotto x = new Prodotto(-3);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Data l'interfaccia, scrivere la classe `Quadrato` che la implementa: `lato` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Quadrato di lato 3.0`.  

```java
interface Perimetrabile { double perimetro(); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
