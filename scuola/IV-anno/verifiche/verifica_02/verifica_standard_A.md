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

Il seguente frammento compila?  

```java
interface Suonabile { void suona(); }
class Chitarra implements Suonabile {
    public void suona() { System.out.println("dlin"); }
}
// nel main:
Suonabile s = new Suonabile();
s.suona();  delete s;
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
class Conto {
    private int saldo;
    Conto(int n) { saldo = n; }  Conto(Conto o) { saldo = o.saldo; }
    void preleva(int n) {
        if (n > saldo) throw new IllegalArgumentException();
        saldo -= n;  }
    int get() { return saldo; }
}
// nel main:
Conto a = new Conto(50);  Conto b = a;  Conto c = new Conto(a);
try { b.preleva(20);  c.preleva(80); }
catch (IllegalArgumentException e) { System.out.print("no "); }
finally { System.out.print("fine "); }
System.out.println(a.get() + " " + c.get() + " " + a.equals(c));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Pagabile { double costo(); }
class Biglietto implements Pagabile {
    public double costo() { return 8; }
    public double costo(int n) { return n * 5; }
}
class Abbonamento implements Pagabile { public double costo() { return 30; } }
// nel main:
Pagabile[] v = { new Biglietto(), new Abbonamento(), new Biglietto() };
double tot = 0;  for (int i = 0; i < v.length; i++) tot += v[i].costo();
System.out.println(tot + " " + new Biglietto().costo(3));
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente frammento?  

```java
interface Descrivibile { String descrivi(); }
abstract class Veicolo implements Descrivibile {
    String tipo = "V";  abstract int ruote();
    public String descrivi() { return "ruote " + ruote(); }
}
class Moto extends Veicolo { int ruote() { return 2; } }
class Sidecar extends Moto {
    String tipo = "S";  int ruote() { return 3; }
    public String descrivi() { return "sidecar, " + super.descrivi(); }
}
// nel main:
Veicolo d = new Sidecar();  System.out.println(d.tipo + " " + d.descrivi());
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Cosa stampa il seguente programma?  

```java
public class Prova {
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

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Data l'interfaccia, scrivere la classe `Cerchio` che la implementa: `raggio` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Cerchio di raggio 2.0`.  

```java
interface Misurabile { double area(); }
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
int[] v = new int[3];
try {
    System.out.print("1 ");  v[3] = 7;  System.out.print("2 ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("3 "); }
System.out.print("4");
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente codice compila?  

```java
interface Salvabile { void salva(); }
class Documento implements Salvabile {
    public void salva() throws Exception {
        throw new Exception("disco pieno");
    }
}
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
interface Volante { void decolla(); }
class Aereo implements Volante {
    public void decolla() { System.out.println("decolla"); }
    public void atterra() { System.out.println("atterra"); }
}
// nel main:
Volante v = new Aereo();
v.decolla();  v.atterra();
```

A) Compila così com'è.  
B) Non compila in nessun caso.  
C) Compila con la seguente modifica: ______________________  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Il seguente frammento compila?  

```java
class Conto {
    private int saldo;
    void preleva(int x) throws RuntimeException {
        if (x > saldo) throw new RuntimeException("fondi insufficienti");
        saldo -= x;  }
}
// nel main (che non ha clausola throws):
Conto c = new Conto();
c.preleva(10);
```

A) Compila con la seguente modifica: ______________________  
B) Compila così com'è.  
C) Non compila in nessun caso.  

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione della scelta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Definire l'eccezione controllata `PostiEsauritiException` e scrivere nella classe `Corso` il metodo `iscrivi()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Corso {
    private int postiLiberi = 20;
    // scrivere qui il metodo iscrivi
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
class Studente {
    private int voto;
    Studente(int voto) {
        if (voto > 10) throw new IllegalArgumentException("voto errato");
        this.voto = voto;  }
}
// nel main:
try {
    Studente x = new Studente(12);  System.out.println("creato");
} catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
```

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Risposta:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span>Spiegazione:&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.1em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
