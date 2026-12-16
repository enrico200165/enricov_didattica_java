# Verifica PDP 2 (etichetta sul foglio: Var. F): soluzioni per il docente

Domande nell'ordine del fascicolo. La spiegazione è richiesta solo a chi NON ha disgrafia: per loro, risposta senza spiegazione = zero punti. Chi ha disgrafia è valutato sulla sola scelta.

---

## Eccezioni: nel costruttore (media)

Cosa stampa questo codice?  

```java
class Libro {
    Libro(int n) {
        if (n < 0)
            throw new IllegalArgumentException("pagine negative");
    }
}
// nel main:
try {
    Libro x = new Libro(-1);
    System.out.println("creato");
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

A) `creato`  
B) `creato` e poi `pagine negative`  
C) `pagine negative`  

**Risposta.** **C**: `pagine negative`

**Spiegazione.** Il costruttore lancia l'eccezione: `creato` è saltato e nel `catch` si stampa il messaggio.

---

## Interfacce: scrivere la classe (media)

Quale classe è scritta correttamente?  

```java
interface Chiudibile { void chiudi(); }
```

A) `class Borsa implements Chiudibile {  }`  
B) `class Borsa implements Chiudibile { void chiudi() { } }`  
C) `class Borsa implements Chiudibile { public void chiudi() { } }`  

**Risposta.** **C**: `class Borsa implements Chiudibile { public void chiudi() { } }`

**Spiegazione.** La classe deve scrivere il metodo `chiudi()` e dichiararlo `public`.

---

## Eccezioni: finally (media)

Cosa stampa questo codice?  

```java
try {
    System.out.print("apro ");
    int[] v = new int[1];
    v[4] = 2;
} catch (Exception e) {
    System.out.print("guasto ");
} finally {
    System.out.print("chiudo");
}
```

A) `apro guasto chiudo`  
B) `apro guasto`  
C) `apro chiudo`  

**Risposta.** **A**: `apro guasto chiudo`

**Spiegazione.** Si stampa `apro`, l'errore porta al `catch` (`guasto`) e il `finally` si esegue sempre (`chiudo`).

---

## Interfacce: tipo del riferimento (medio alta)

Quale riga NON compila?  

```java
interface Navigante { void salpa(); }
class Barca implements Navigante {
    public void salpa() { }
    public void ancora() { }
}
// nel main:
Navigante x = new Barca();
Navigante y = x;
```

A) `x.salpa();`  
B) `y.ancora();`  
C) `y.salpa();`  

**Risposta.** **B**: `y.ancora();`

**Spiegazione.** `y` è un alias di `x`, di tipo `Navigante`: tramite quel tipo si vedono solo i metodi dell'interfaccia.

---

## Eccezioni: try e catch (semplice)

Cosa stampa questo codice?  

```java
int[] v = new int[3];
try {
    v[8] = 1;
    System.out.println("fatto");
} catch (Exception e) {
    System.out.println("sbagliato");
}
```

A) `sbagliato`  
B) `fatto`  
C) Non stampa nulla.  

**Risposta.** **A**: `sbagliato`

**Spiegazione.** La posizione 8 non esiste: nasce un'eccezione, la stampa di `fatto` è saltata e si esegue il `catch`.

---

## Interfacce: la parola giusta (semplice)

`Nuotante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Pesce ______ Nuotante { }
```

A) `implements`  
B) `new`  
C) `extends`  

**Risposta.** **A**: `implements`

**Spiegazione.** Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

---

## Eccezioni: lanciare (semplice)

Quale parola lancia l'eccezione?  

```java
if (eta < 0) ______ new IllegalArgumentException("eta errata");
```

A) `catch`  
B) `throw`  
C) `throws`  

**Risposta.** **B**: `throw`

**Spiegazione.** `throw` lancia un'eccezione; `throws` la dichiara nell'intestazione del metodo; `catch` la cattura.

---

## Interfacce: vettore (medio alta)

Cosa stampa questo codice?  

```java
interface Sonoro { void suono(); }
class Campana implements Sonoro {
    public void suono() { System.out.print("Din "); }
}
class Tamburo implements Sonoro {
    public void suono() { System.out.print("Bum "); }
}
// nel main:
Sonoro[] v = { new Campana(), new Tamburo() };
v[0].suono();
v[1].suono();
```

A) `Din Bum`  
B) `Din Din`  
C) `Bum Din`  

**Risposta.** **A**: `Din Bum`

**Spiegazione.** `v[0]` indica un `Campana` e `v[1]` un `Tamburo`: ognuno esegue il proprio metodo.

---

## Eccezioni: righe saltate (medio alta)

Cosa stampa questo codice?  

```java
try {
    System.out.print("K ");
    String s = null;
    s.length();
    System.out.print("L ");
} catch (NullPointerException ex) {
    System.out.print("M ");
}
System.out.print("N");
```

A) `K M N`  
B) `K M`  
C) `K L M N`  

**Risposta.** **A**: `K M N`

**Spiegazione.** `s` vale `null`: `s.length()` lancia un'eccezione, `L` è saltata, si esegue il `catch` e poi si continua con `N`.

---

## Eccezioni: chiamare un metodo con throws (medio alta)

Quale riga compila?  

```java
class Cassa {
    void paga() throws Exception { }
}
// nel main (senza throws):
Cassa x = new Cassa();
```

A) `try { x.paga(); }`  
B) `x.paga();`  
C) `try { x.paga(); } catch (Exception e) { }`  

**Risposta.** **C**: `try { x.paga(); } catch (Exception e) { }`

**Spiegazione.** `Exception` è controllata: la chiamata va messa in un `try` con il suo `catch`.

---

## Interfacce: quale metodo (media)

Cosa stampa questo codice?  

```java
interface Sonoro { void suono(); }
class Campana implements Sonoro {
    public void suono() { System.out.println("Din"); }
}
class Tamburo implements Sonoro {
    public void suono() { System.out.println("Bum"); }
}
// nel main:
Sonoro x = new Tamburo();
x.suono();
```

A) Un errore.  
B) `Din`  
C) `Bum`  

**Risposta.** **C**: `Bum`

**Spiegazione.** L'oggetto creato con `new` è un `Tamburo`: si esegue il suo metodo.

---

## Interfacce: creare oggetti (semplice)

Quale riga è corretta?  

```java
interface Apribile { }
class Porta implements Apribile { }
```

A) `Apribile x = new Apribile();`  
B) `Porta x = new Apribile();`  
C) `Apribile x = new Porta();`  

**Risposta.** **C**: `Apribile x = new Porta();`

**Spiegazione.** Con `new` si crea un oggetto di una classe (`Porta`), non di un'interfaccia.

