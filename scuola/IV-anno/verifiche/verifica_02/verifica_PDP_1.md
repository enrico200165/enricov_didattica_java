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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale parola lancia l'eccezione?  

```java
if (voto > 10) ______ new IllegalArgumentException("voto errato");
```

A) `throws`  
B) `catch`  
C) `throw`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale riga è corretta?  

```java
interface Suonabile { }
class Chitarra implements Suonabile { }
```

A) `Suonabile x = new Chitarra();`  
B) `Suonabile x = new Suonabile();`  
C) `Chitarra x = new Suonabile();`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

Quale classe è scritta correttamente?  

```java
interface Accendibile { void accendi(); }
```

A) `class Lampada implements Accendibile { public void accendi() { } }`  
B) `class Lampada implements Accendibile {  }`  
C) `class Lampada implements Accendibile { void accendi() { } }`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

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

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="background:#eee; height:0.5em; margin-top:1.5em"></div>

`Volante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Aquila ______ Volante { }
```

A) `extends`  
B) `implements`  
C) `new`  

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span>Spiegazione (solo se NON hai disgrafia):&nbsp;</span><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

<div style="display:flex; align-items:flex-end; margin:1.5em 0 0 0"><span style="flex:1; border-bottom:2px dotted #000; height:1.3em"></span></div>

</div>
