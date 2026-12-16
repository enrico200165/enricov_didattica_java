<div style="font-family:Verdana; font-size:13pt">

**Verifica di Informatica nr. ______   Classe ______   Data ____________   Aula ______**

**Cognome e nome dello studente:** ______________________________________

<div style="font-size:1.5em; font-weight:bold">

- Non è necessario rispondere a tutte le domande.
- Su ogni foglio, in fondo a destra, vanno apposte le iniziali Cognome Nome.
- Normalmente non è consentito lasciare l'aula durante la verifica.
- A meno che lo studente non disponga di autorizzazione scritta accettata dalla scuola, la semplice presenza di cellulari o tablet, anche spenti, comporta nota disciplinare.

</div>

In ogni domanda segnare con una crocetta una sola risposta.

Solo chi NON ha disgrafia spiega poi la scelta nelle due righe. Bastano poche parole.

La spiegazione serve a dimostrare che la risposta non è stata scelta a caso: per chi NON ha disgrafia, senza spiegazione ci saranno zero punti.

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale classe è scritta correttamente?  

```java
interface Chiudibile { void chiudi(); }
```

A) `class Borsa implements Chiudibile {  }`  
B) `class Borsa implements Chiudibile { void chiudi() { } }`  
C) `class Borsa implements Chiudibile { public void chiudi() { } }`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

`Nuotante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Pesce ______ Nuotante { }
```

A) `implements`  
B) `new`  
C) `extends`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale parola lancia l'eccezione?  

```java
if (eta < 0) ______ new IllegalArgumentException("eta errata");
```

A) `catch`  
B) `throw`  
C) `throws`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale riga è corretta?  

```java
interface Apribile { }
class Porta implements Apribile { }
```

A) `Apribile x = new Apribile();`  
B) `Porta x = new Apribile();`  
C) `Apribile x = new Porta();`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
