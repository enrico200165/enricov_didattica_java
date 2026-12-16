# Verifica standard D (etichetta sul foglio: Var. D): soluzioni per il docente

Domande nell'ordine del fascicolo. Risposta senza spiegazione = zero punti (domande a scelta e di output).

---

## Interfacce: classi astratte e super (medio alta)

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

**Risposta.** `S suite, letti 2`

**Spiegazione.** `Suite.mostra()` richiama con `super` la versione ereditata; lì `letti()` resta polimorfo e restituisce 2. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Stanza`) e vale `S`.

---

## Interfacce: tipo del riferimento (media)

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

**Risposta.** **A**: compila così com'è.

**Spiegazione.** Il cast a `Auto` permette di chiamare `parcheggia()`; l'oggetto è davvero un `Auto`, quindi anche l'esecuzione va a buon fine.

---

## Eccezioni: definirne una nuova (medio alta)

Definire l'eccezione controllata `ParcheggioPienoException` e scrivere nella classe `Parcheggio` il metodo `entra()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Parcheggio {
    private int postiLiberi = 25;
    // scrivere qui il metodo entra
}  // e qui sotto la classe dell'eccezione
```

**Risposta.** Vedi il codice.

```java
class ParcheggioPienoException extends Exception {
    ParcheggioPienoException() { super("parcheggio pieno"); }
}
class Parcheggio {
    private int postiLiberi = 25;
    void entra() throws ParcheggioPienoException {
        if (postiLiberi == 0) throw new ParcheggioPienoException();
        postiLiberi--;
    }
}
```

Criteri: `extends Exception`; `throws ParcheggioPienoException` nel metodo; `throw new ...`; controllo `postiLiberi == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

**Spiegazione.** Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

---

## Interfacce: scrivere una classe (media)

Data l'interfaccia, scrivere la classe `Abbonamento` che la implementa (10 euro al mese): `mesi` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Abbonamento di mesi 6.0`.  

```java
interface Tariffabile { double costo(); }
```

**Risposta.** Vedi il codice.

```java
interface Tariffabile { double costo(); }
class Abbonamento implements Tariffabile {
    private double mesi;
    Abbonamento(double mesi) { this.mesi = mesi; }
    public double costo() { return mesi * 10; }
    public String toString() { return "Abbonamento di mesi " + mesi; }
}
```

Criteri: `implements Tariffabile`; `private double mesi`; costruttore senza tipo di ritorno, con `this`; `costo()` e `toString()` entrambi `public`.

**Spiegazione.** Con `implements Tariffabile` la classe deve definire `costo()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

---

## Eccezioni: finally, alias e copie (media)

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

**Risposta.** `no fine 40 25 false`

**Spiegazione.** `c` è un alias di `a`, `b` è una copia con valore 40. Una delle chiamate chiede più del disponibile: lancia l'eccezione senza modificare l'oggetto e si stampa `no`. `finally` si esegue in ogni caso. `a` vale 40, la copia 25; `equals` ereditato da `Object` confronta i riferimenti: `false`.

---

## Eccezioni: throw nel costruttore (semplice)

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

**Risposta.** `troppi litri`

**Spiegazione.** La condizione `litri > 50` è vera per 60: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

---

## Eccezioni: propagazione fra metodi (medio alta)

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

**Risposta.** `1 3 6 7`

**Spiegazione.** In `g` nasce `NumberFormatException`, che risale a `f`: si salta `2`, si esegue il `finally` (`3`) e, senza `catch`, si salta anche `4`. La cattura il `main` (è una `RuntimeException`): `5` è saltata, si stampano `6` e `7`.

---

## Eccezioni: controllate e non controllate (media)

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

**Risposta.** **C**: compila con la modifica: gestire la chiamata con `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

**Spiegazione.** `Exception` è controllata: chi chiama il metodo deve gestirla o dichiararla. Non basta che il metodo la dichiari con `throws`.

---

## Interfacce: vettore e polimorfismo (semplice)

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

**Risposta.** `17.0 12.0`

**Spiegazione.** Il vettore di tipo `Contabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `punti()` e la somma è `17.0`. `punti(int)` è un overload, scelto perché la chiamata ha un argomento: 6 · 2 = `12.0`.

---

## Eccezioni: try e catch (semplice)

Cosa stampa il seguente frammento?  

```java
int[] v = new int[5];
try {
    System.out.print("X ");  v[-1] = 7;  System.out.print("Y ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("Z "); }
System.out.print("W");
```

**Risposta.** `X Z W`

**Spiegazione.** Gli indici validi vanno da 0 a 4: `v[-1]` lancia `ArrayIndexOutOfBoundsException`. La stampa di `Y` è saltata, si esegue il `catch` e il programma prosegue.

---

## Interfacce ed eccezioni: clausola throws (medio alta)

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

**Risposta.** **C**: compila con la modifica: aggiungere `throws Exception` a `carica()` nell'interfaccia; oppure togliere il `throws` e lanciare una `RuntimeException` (o gestire l'eccezione nel metodo).

**Spiegazione.** Un metodo che implementa non può dichiarare eccezioni controllate in più rispetto a quello dell'interfaccia: chi usa un riferimento `Caricabile` non saprebbe di doverle gestire.

---

## Interfacce: creare oggetti (semplice)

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

**Risposta.** **B**: compila con la modifica: `new Telefono()` al posto di `new Ricaricabile()`.

**Spiegazione.** Un'interfaccia non si può istanziare con `new`: serve un oggetto di una classe che la implementa.

