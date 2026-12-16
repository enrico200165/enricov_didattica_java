# Verifica standard A (etichetta sul foglio: Var. A): soluzioni per il docente

Domande nell'ordine del fascicolo. Risposta senza spiegazione = zero punti (domande a scelta e di output).

---

## Interfacce: creare oggetti (semplice)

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

**Risposta.** **C**: compila con la modifica: `new Chitarra()` al posto di `new Suonabile()` ed eliminare `delete s;` (servono entrambe).

**Spiegazione.** Un'interfaccia non si può istanziare con `new`: serve una classe che la implementa. Inoltre in Java `delete` non esiste, la memoria è liberata dal garbage collector.

---

## Eccezioni: finally, alias e copie (media)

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

**Risposta.** `no fine 30 50 false`

**Spiegazione.** `b` è un alias di `a`, `c` è una copia con valore 50. Una delle chiamate chiede più del disponibile: lancia l'eccezione senza modificare l'oggetto e si stampa `no`. `finally` si esegue in ogni caso. `a` vale 30, la copia 50; `equals` ereditato da `Object` confronta i riferimenti: `false`.

---

## Interfacce: vettore e polimorfismo (semplice)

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

**Risposta.** `46.0 15.0`

**Spiegazione.** Il vettore di tipo `Pagabile` contiene oggetti di classi diverse: per ciascuno si esegue il suo `costo()` e la somma è `46.0`. `costo(int)` è un overload, scelto perché la chiamata ha un argomento: 3 · 5 = `15.0`.

---

## Interfacce: classi astratte e super (medio alta)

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

**Risposta.** `V sidecar, ruote 3`

**Spiegazione.** `Sidecar.descrivi()` richiama con `super` la versione ereditata; lì `ruote()` resta polimorfo e restituisce 3. Gli attributi non sono polimorfi: `d.tipo` dipende dal tipo del riferimento (`Veicolo`) e vale `V`.

---

## Eccezioni: propagazione fra metodi (medio alta)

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

**Risposta.** `A C F G`

**Spiegazione.** In `g` nasce `NullPointerException`, che risale a `f`: si salta `B`, si esegue il `finally` (`C`) e, senza `catch`, si salta anche `D`. La cattura il `main` (è una `RuntimeException`): `E` è saltata, si stampano `F` e `G`.

---

## Interfacce: scrivere una classe (media)

Data l'interfaccia, scrivere la classe `Cerchio` che la implementa: `raggio` è un attributo privato di tipo `double`, il costruttore lo riceve e `toString()` restituisce ad esempio `Cerchio di raggio 2.0`.  

```java
interface Misurabile { double area(); }
```

**Risposta.** Vedi il codice.

```java
interface Misurabile { double area(); }
class Cerchio implements Misurabile {
    private double raggio;
    Cerchio(double raggio) { this.raggio = raggio; }
    public double area() { return Math.PI * raggio * raggio; }
    public String toString() { return "Cerchio di raggio " + raggio; }
}
```

Criteri: `implements Misurabile`; `private double raggio`; costruttore senza tipo di ritorno, con `this`; `area()` e `toString()` entrambi `public`.

**Spiegazione.** Con `implements Misurabile` la classe deve definire `area()` come `public`. Anche `toString()` deve essere `public` perché ridefinisce un metodo di `Object`.

---

## Eccezioni: try e catch (semplice)

Cosa stampa il seguente frammento?  

```java
int[] v = new int[3];
try {
    System.out.print("1 ");  v[3] = 7;  System.out.print("2 ");
} catch (ArrayIndexOutOfBoundsException e) { System.out.print("3 "); }
System.out.print("4");
```

**Risposta.** `1 3 4`

**Spiegazione.** Gli indici validi vanno da 0 a 2: `v[3]` lancia `ArrayIndexOutOfBoundsException`. La stampa di `2` è saltata, si esegue il `catch` e il programma prosegue.

---

## Interfacce ed eccezioni: clausola throws (medio alta)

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

**Risposta.** **A**: compila con la modifica: aggiungere `throws Exception` a `salva()` nell'interfaccia; oppure togliere il `throws` e lanciare una `RuntimeException` (o gestire l'eccezione nel metodo).

**Spiegazione.** Un metodo che implementa non può dichiarare eccezioni controllate in più rispetto a quello dell'interfaccia: chi usa un riferimento `Salvabile` non saprebbe di doverle gestire.

---

## Interfacce: tipo del riferimento (media)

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

**Risposta.** **C**: compila con la modifica: `((Aereo) v).atterra();` oppure dichiarare `Aereo v` (accettabile anche aggiungere `atterra()` all'interfaccia).

**Spiegazione.** Il compilatore guarda il tipo del riferimento: `Volante` dichiara solo `decolla()`. Per chiamare `atterra()` serve un riferimento di tipo `Aereo` o un cast.

---

## Eccezioni: controllate e non controllate (media)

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

**Risposta.** **B**: compila così com'è.

**Spiegazione.** `RuntimeException` non è controllata: il chiamante non è obbligato a gestirla. Compila; in esecuzione l'eccezione viene lanciata (il valore iniziale è 0) e il programma termina.

---

## Eccezioni: definirne una nuova (medio alta)

Definire l'eccezione controllata `PostiEsauritiException` e scrivere nella classe `Corso` il metodo `iscrivi()`, che diminuisce di uno i posti liberi; se è zero, lancia l'eccezione.  

```java
class Corso {
    private int postiLiberi = 20;
    // scrivere qui il metodo iscrivi
}  // e qui sotto la classe dell'eccezione
```

**Risposta.** Vedi il codice.

```java
class PostiEsauritiException extends Exception {
    PostiEsauritiException() { super("posti esauriti"); }
}
class Corso {
    private int postiLiberi = 20;
    void iscrivi() throws PostiEsauritiException {
        if (postiLiberi == 0) throw new PostiEsauritiException();
        postiLiberi--;
    }
}
```

Criteri: `extends Exception`; `throws PostiEsauritiException` nel metodo; `throw new ...`; controllo `postiLiberi == 0` (o `<= 0`) prima del decremento. Costruttore con messaggio e `main` non richiesti.

**Spiegazione.** Estendendo `Exception` si ottiene un'eccezione controllata. Il metodo la dichiara con `throws` e la lancia con `throw`, prima di modificare lo stato dell'oggetto.

---

## Eccezioni: throw nel costruttore (semplice)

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

**Risposta.** `voto errato`

**Spiegazione.** La condizione `voto > 10` è vera per 12: il costruttore lancia l'eccezione, la stampa di `creato` è saltata e `getMessage()` restituisce il testo dell'eccezione.

