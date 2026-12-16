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

Cosa stampa il seguente programma?  

```java
public class Prova {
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

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Apribile { void apri(); }
class Porta implements Apribile {
    public void apri() { System.out.println("cric"); }
}
// nel main:
Apribile p = new Porta();
p.apri();  p = null;
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
class Pila {
    private int carica;
    Pila(int n) { carica = n; }  Pila(Pila o) { carica = o.carica; }
    void usa(int n) {
        if (n > carica) throw new IllegalArgumentException();
        carica -= n;  }
    int get() { return carica; }
}
// nel main:
Pila a = new Pila(80);  Pila b = a;  Pila c = new Pila(a);
try { b.usa(30);  c.usa(90); }
catch (IllegalArgumentException e) { System.out.print("no "); }
finally { System.out.print("fine "); }
System.out.println(a.get() + " " + c.get() + " " + a.equals(c));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
class Batteria {
    private int carica;
    void usa(int x) throws Exception {
        if (x > carica) throw new Exception("batteria scarica");
        carica -= x;  }
}
// nel main (che non ha clausola throws):
Batteria b = new Batteria();
b.usa(10);
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Definire l'eccezione controllata `DistributoreVuotoException` e scrivere nella classe `Distributore` il metodo `eroga()`, che diminuisce di uno le lattine; se è zero, lancia l'eccezione.  

```java
class Distributore {
    private int lattine = 30;
    // scrivere qui il metodo eroga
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
interface Durata { double minuti(); }
class Film implements Durata {
    public double minuti() { return 90; }
    public double minuti(int n) { return n * 60; }
}
class Spot implements Durata { public double minuti() { return 1; } }
// nel main:
Durata[] v = { new Spot(), new Spot(), new Film() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].minuti();
System.out.println(tot + " " + new Film().minuti(2));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Stampabile { String testo(); }
abstract class Strumento implements Stampabile {
    String tipo = "ST";  abstract int corde();
    public String testo() { return "corde " + corde(); }
}
class Chitarra extends Strumento { int corde() { return 6; } }
class Basso extends Chitarra {
    String tipo = "BA";  int corde() { return 4; }
    public String testo() { return "basso, " + super.testo(); }
}
// nel main:
Strumento d = new Basso();  System.out.println(d.tipo + " " + d.testo());
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
class Persona {
    private int eta;
    Persona(int eta) {
        if (eta < 0) throw new IllegalArgumentException("eta errata");
        this.eta = eta;  }
}
// nel main:
try {
    Persona x = new Persona(5);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
int[] v = new int[2];
try {
    System.out.print("P ");  v[2] = 7;  System.out.print("Q ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("R "); }
System.out.print("S");
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente codice compila?  

```java
interface Leggibile { void leggi() throws Exception; }
class Archivio implements Leggibile {
    public void leggi() { System.out.println("file rotto"); }
}
// nel main (senza throws):
Leggibile r = new Archivio();  r.leggi();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Data l'interfaccia, scrivere la classe `Cubo` che la implementa: `spigolo` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Cubo di spigolo 2.0`.  

```java
interface Solido { double volume(); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Ascoltabile { void play(); }
class Radio implements Ascoltabile {
    public void play() { System.out.println("play"); }
    public void sintonizza() { System.out.println("sintonizza"); }
}
// nel main:
Ascoltabile r = new Radio();
r.play();  r.sintonizza();
```

A) Non compila in nessun caso.  
B) Compila con la seguente modifica: ______________________  
C) Compila così com'è.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
