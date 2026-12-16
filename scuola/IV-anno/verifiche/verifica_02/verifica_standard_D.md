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
interface Visibile { String mostra(); }
abstract class Stanza implements Visibile {
    String tipo = "S";  abstract int letti();
    public String mostra() { return "letti " + letti(); }
}
class Camera extends Stanza { int letti() { return 1; } }
class Suite extends Camera {
    String tipo = "K";  int letti() { return 2; }
    public String mostra() { return "suite, " + super.mostra(); }
}
// nel main:
Stanza d = new Suite();  System.out.println(d.tipo + " " + d.mostra());
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Guidabile { void parti(); }
class Auto implements Guidabile {
    public void parti() { System.out.println("parti"); }
    public void parcheggia() { System.out.println("parcheggia"); }
}
// nel main:
Guidabile g = new Auto();
g.parti();  ((Auto) g).parcheggia();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Definire l'eccezione controllata `ParcheggioPienoException` e scrivere nella classe `Parcheggio` il metodo `entra()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Parcheggio {
    private int postiLiberi = 25;
    // scrivere qui il metodo entra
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

Data l'interfaccia, scrivere la classe `Abbonamento` che la implementa (10 euro al mese): `mesi` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Abbonamento di mesi 6.0`.  

```java
interface Tariffabile { double costo(); }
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
class Credito {
    private int punti;
    Credito(int n) { punti = n; }  Credito(Credito o) { punti = o.punti; }
    void spendi(int n) {
        if (n > punti) throw new IllegalArgumentException();
        punti -= n;  }
    int get() { return punti; }
}
// nel main:
Credito a = new Credito(40);  Credito b = new Credito(a);  Credito c = a;
try { b.spendi(15);  c.spendi(60); }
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
class Serbatoio {
    private int litri;
    Serbatoio(int litri) {
        if (litri > 50) throw new IllegalArgumentException("troppi litri");
        this.litri = litri;  }
}
// nel main:
try {
    Serbatoio x = new Serbatoio(60);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente programma?  

```java
public class Prova {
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

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
class Tessera {
    private int credito;
    void paga(int x) throws Exception {
        if (x > credito) throw new Exception("credito esaurito");
        credito -= x;  }
}
// nel main (che non ha clausola throws):
Tessera t = new Tessera();
t.paga(10);
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Contabile { double punti(); }
class Quiz implements Contabile {
    public double punti() { return 4; }
    public double punti(int n) { return n * 2; }
}
class Progetto implements Contabile { public double punti() { return 9; } }
// nel main:
Contabile[] v = { new Quiz(), new Quiz(), new Progetto() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].punti();
System.out.println(tot + " " + new Quiz().punti(6));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
int[] v = new int[5];
try {
    System.out.print("X ");  v[-1] = 7;  System.out.print("Y ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("Z "); }
System.out.print("W");
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente codice compila?  

```java
interface Caricabile { void carica(); }
class Video implements Caricabile {
    public void carica() throws Exception {
        throw new Exception("memoria piena");
    }
}
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Ricaricabile { void ricarica(); }
class Telefono implements Ricaricabile {
    public void ricarica() { System.out.println("bip"); }
}
// nel main:
Ricaricabile t = new Ricaricabile();
t.ricarica();
```

A) Compila così com'è.  
B) Compila con la seguente modifica: ______________________  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
