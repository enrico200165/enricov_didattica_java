# Verifica PDP 1 (etichetta sul foglio: Var. E): soluzioni per il docente

Domande nell'ordine del fascicolo. La spiegazione è richiesta solo a chi NON ha disgrafia: per loro, risposta senza spiegazione = zero punti. Chi ha disgrafia è valutato sulla sola scelta.

---

## Eccezioni: righe saltate (medio alta)

Cosa stampa questo codice?  

```java
try {
    System.out.print("A ");
    String s = null;
    s.length();
    System.out.print("B ");
} catch (NullPointerException ex) {
    System.out.print("C ");
}
System.out.print("D");
```

A) `A B C D`  
B) `A C D`  
C) `A C`  

**Risposta.** **B**: `A C D`

**Spiegazione.** `s` vale `null`: `s.length()` lancia un'eccezione, `B` è saltata, si esegue il `catch` e poi si continua con `D`.

---

## Eccezioni: finally (media)

Cosa stampa questo codice?  

```java
try {
    System.out.print("inizio ");
    int[] v = new int[1];
    v[4] = 2;
} catch (Exception e) {
    System.out.print("errore ");
} finally {
    System.out.print("fine");
}
```

A) `inizio fine`  
B) `inizio errore fine`  
C) `inizio errore`  

**Risposta.** **B**: `inizio errore fine`

**Spiegazione.** Si stampa `inizio`, l'errore porta al `catch` (`errore`) e il `finally` si esegue sempre (`fine`).

---

## Interfacce: tipo del riferimento (medio alta)

Quale riga NON compila?  

```java
interface Volante { void decolla(); }
class Aereo implements Volante {
    public void decolla() { }
    public void atterra() { }
}
// nel main:
Volante x = new Aereo();
Volante y = x;
```

A) `y.decolla();`  
B) `x.decolla();`  
C) `y.atterra();`  

**Risposta.** **C**: `y.atterra();`

**Spiegazione.** `y` è un alias di `x`, di tipo `Volante`: tramite quel tipo si vedono solo i metodi dell'interfaccia.

---

## Eccezioni: nel costruttore (media)

Cosa stampa questo codice?  

```java
class Conto {
    Conto(int n) {
        if (n < 0)
            throw new IllegalArgumentException("saldo negativo");
    }
}
// nel main:
try {
    Conto x = new Conto(-1);
    System.out.println("creato");
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

A) `saldo negativo`  
B) `creato`  
C) `creato` e poi `saldo negativo`  

**Risposta.** **A**: `saldo negativo`

**Spiegazione.** Il costruttore lancia l'eccezione: `creato` è saltato e nel `catch` si stampa il messaggio.

---

## Eccezioni: lanciare (semplice)

Quale parola lancia l'eccezione?  

```java
if (voto > 10) ______ new IllegalArgumentException("voto errato");
```

A) `throws`  
B) `catch`  
C) `throw`  

**Risposta.** **C**: `throw`

**Spiegazione.** `throw` lancia un'eccezione; `throws` la dichiara nell'intestazione del metodo; `catch` la cattura.

---

## Interfacce: creare oggetti (semplice)

Quale riga è corretta?  

```java
interface Suonabile { }
class Chitarra implements Suonabile { }
```

A) `Suonabile x = new Chitarra();`  
B) `Suonabile x = new Suonabile();`  
C) `Chitarra x = new Suonabile();`  

**Risposta.** **A**: `Suonabile x = new Chitarra();`

**Spiegazione.** Con `new` si crea un oggetto di una classe (`Chitarra`), non di un'interfaccia.

---

## Interfacce: quale metodo (media)

Cosa stampa questo codice?  

```java
interface Parlante { void verso(); }
class Cane implements Parlante {
    public void verso() { System.out.println("Bau"); }
}
class Gatto implements Parlante {
    public void verso() { System.out.println("Miao"); }
}
// nel main:
Parlante x = new Gatto();
x.verso();
```

A) `Miao`  
B) Un errore.  
C) `Bau`  

**Risposta.** **A**: `Miao`

**Spiegazione.** L'oggetto creato con `new` è un `Gatto`: si esegue il suo metodo.

---

## Eccezioni: try e catch (semplice)

Cosa stampa questo codice?  

```java
int[] v = new int[2];
try {
    v[8] = 1;
    System.out.println("ok");
} catch (Exception e) {
    System.out.println("errore");
}
```

A) Non stampa nulla.  
B) `errore`  
C) `ok`  

**Risposta.** **B**: `errore`

**Spiegazione.** La posizione 8 non esiste: nasce un'eccezione, la stampa di `ok` è saltata e si esegue il `catch`.

---

## Interfacce: scrivere la classe (media)

Quale classe è scritta correttamente?  

```java
interface Accendibile { void accendi(); }
```

A) `class Lampada implements Accendibile { public void accendi() { } }`  
B) `class Lampada implements Accendibile {  }`  
C) `class Lampada implements Accendibile { void accendi() { } }`  

**Risposta.** **A**: `class Lampada implements Accendibile { public void accendi() { } }`

**Spiegazione.** La classe deve scrivere il metodo `accendi()` e dichiararlo `public`.

---

## Interfacce: vettore (medio alta)

Cosa stampa questo codice?  

```java
interface Parlante { void verso(); }
class Cane implements Parlante {
    public void verso() { System.out.print("Bau "); }
}
class Gatto implements Parlante {
    public void verso() { System.out.print("Miao "); }
}
// nel main:
Parlante[] v = { new Gatto(), new Cane() };
v[0].verso();
v[1].verso();
```

A) `Bau Miao`  
B) `Miao Bau`  
C) `Miao Miao`  

**Risposta.** **B**: `Miao Bau`

**Spiegazione.** `v[0]` indica un `Gatto` e `v[1]` un `Cane`: ognuno esegue il proprio metodo.

---

## Eccezioni: chiamare un metodo con throws (medio alta)

Quale riga compila?  

```java
class Porta {
    void apri() throws Exception { }
}
// nel main (senza throws):
Porta x = new Porta();
```

A) `try { x.apri(); } catch (Exception e) { }`  
B) `try { x.apri(); }`  
C) `x.apri();`  

**Risposta.** **A**: `try { x.apri(); } catch (Exception e) { }`

**Spiegazione.** `Exception` è controllata: la chiamata va messa in un `try` con il suo `catch`.

---

## Interfacce: la parola giusta (semplice)

`Volante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Aquila ______ Volante { }
```

A) `extends`  
B) `implements`  
C) `new`  

**Risposta.** **B**: `implements`

**Spiegazione.** Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

