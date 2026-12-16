# Verifica standard B (etichetta sul foglio: Var. B): soluzioni per il docente

Domande nell'ordine del fascicolo. Risposta senza spiegazione = zero punti (domande a scelta e di output).

---

## Interfacce: vettore e polimorfismo (semplice)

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

**Risposta.** `16.0 12.0`

**Spiegazione.** Il vettore di tipo `Pesabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `peso()` e la somma è `16.0`. `peso(int)` è un overload, scelto perché la chiamata ha un argomento: 4 · 3 = `12.0`.

---

## Interfacce: classi astratte e super (medio alta)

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

**Risposta.** `A cucciolo, zampe 3`

**Spiegazione.** `Cucciolo.presenta()` richiama con `super` la versione ereditata; lì `zampe()` resta polimorfo e restituisce 3. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Animale`) e vale `A`.

---

## Interfacce: creare oggetti (semplice)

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

**Risposta.** **A**: compila con la modifica: eliminare `delete d;`.

**Spiegazione.** L'oggetto è di una classe concreta e il riferimento è di tipo `Stampabile`: corretto. L'errore è `delete`, che in Java non esiste.

---

## Interfacce ed eccezioni: clausola throws (medio alta)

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

**Risposta.** **C**: compila così com'è.

**Spiegazione.** `IllegalStateException` è una `RuntimeException`, quindi non controllata: un metodo che implementa può dichiararla anche se l'interfaccia non ha `throws`.

---

## Eccezioni: try e catch (semplice)

Cosa stampa il seguente frammento?  

```java
int[] v = new int[4];
try {
    System.out.print("A ");  v[3] = 7;  System.out.print("B ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("C "); }
System.out.print("D");
```

**Risposta.** `A B D`

**Spiegazione.** Gli indici validi vanno da 0 a 3: `v[3]` è valido, non nasce nessuna eccezione e il `catch` non viene eseguito.

---

## Interfacce: tipo del riferimento (media)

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

**Risposta.** **A**: compila con la modifica: `((Barca) n).ancora();` oppure dichiarare `Barca n` (accettabile anche aggiungere `ancora()` all'interfaccia).

**Spiegazione.** Il compilatore guarda il tipo del riferimento: `Navigante` dichiara solo `salpa()`. Per chiamare `ancora()` serve un riferimento di tipo `Barca` o un cast.

---

## Eccezioni: controllate e non controllate (media)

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

**Risposta.** **B**: compila con la modifica: gestire la chiamata con `try/catch (Exception e)` oppure aggiungere `throws Exception` a `main`.

**Spiegazione.** `Exception` è controllata: chi chiama il metodo deve gestirla o dichiararla. Il `catch (ArithmeticException e)` non basta, perché copre solo una sottoclasse.

---

## Eccezioni: propagazione fra metodi (medio alta)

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

**Risposta.** `H J M N`

**Spiegazione.** In `g` nasce `ArrayIndexOutOfBoundsException`, che risale a `f`: si salta `I`, si esegue il `finally` (`J`) e, senza `catch`, si salta anche `K`. La cattura il `main` (è una `RuntimeException`): `L` è saltata, si stampano `M` e `N`.

---

## Eccezioni: definirne una nuova (medio alta)

Definire l'eccezione controllata `ScortaEsauritaException` e scrivere nella classe `Magazzino` il metodo `preleva()`, che diminuisce di uno la scorta; se è zero, lancia l'eccezione.  

```java
class Magazzino {
    private int scorta = 15;
    // scrivere qui il metodo preleva
}  // e qui sotto la classe dell'eccezione
```

**Risposta.** Vedi il codice.

```java
class ScortaEsauritaException extends Exception {
    ScortaEsauritaException() { super("scorta esaurita"); }
}
class Magazzino {
    private int scorta = 15;
    void preleva() throws ScortaEsauritaException {
        if (scorta == 0) throw new ScortaEsauritaException();
        scorta--;
    }
}
```

Criteri: `extends Exception`; `throws ScortaEsauritaException` nel metodo; `throw new ...`; controllo `scorta == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

**Spiegazione.** Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

---

## Eccezioni: finally, alias e copie (media)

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

**Risposta.** `fine 6 5 false`

**Spiegazione.** `c` è un alias di `a`, `b` è una copia con valore 9. Entrambe le chiamate hanno valori sufficienti: nessuna eccezione. `finally` si esegue in ogni caso. `a` vale 6, la copia 5; `equals` ereditato da `Object` confronta i riferimenti: `false`.

---

## Eccezioni: throw nel costruttore (semplice)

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

**Risposta.** `prezzo errato`

**Spiegazione.** La condizione `prezzo < 0` è vera per -3: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

---

## Interfacce: scrivere una classe (media)

Data l'interfaccia, scrivere la classe `Quadrato` che la implementa: `lato` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Quadrato di lato 3.0`.  

```java
interface Perimetrabile { double perimetro(); }
```

**Risposta.** Vedi il codice.

```java
interface Perimetrabile { double perimetro(); }
class Quadrato implements Perimetrabile {
    private double lato;
    Quadrato(double lato) { this.lato = lato; }
    public double perimetro() { return 4 * lato; }
    public String toString() { return "Quadrato di lato " + lato; }
}
```

Criteri: `implements Perimetrabile`; `private double lato`; costruttore senza tipo di ritorno, con `this`; `perimetro()` e `toString()` entrambi `public`.

**Spiegazione.** Con `implements Perimetrabile` la classe deve definire `perimetro()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

