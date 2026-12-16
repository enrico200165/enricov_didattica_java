# Verifica PDP 2: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Eccezioni: nel costruttore

### Domanda

Cosa stampa questo codice?  

```java
// ...
} catch (IllegalArgumentException e) {
    System.out.println(e.getMessage());
}
```

A) `creato`  
B) `creato` e poi `pagine negative`  
C) `pagine negative`  

### Risposta

**C**: `pagine negative`

### Spiegazione

Il costruttore lancia l'eccezione: `creato` è saltato e nel `catch` si stampa il messaggio.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `Pdp2_Messaggio.java`

```java
public class Pdp2_Messaggio {
    static class Libro {
        Libro(int n) {
            if (n < 0)
                throw new IllegalArgumentException("pagine negative");
        }
    }

    public static void main(String[] args) {
        try {
            Libro x = new Libro(-1);
            System.out.println("creato");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Output:

```text
pagine negative
```

---

## Interfacce: scrivere la classe

### Domanda

Quale classe è scritta correttamente?  

```java
interface Chiudibile { void chiudi(); }
```

A) `class Borsa implements Chiudibile {  }`  
B) `class Borsa implements Chiudibile { void chiudi() { } }`  
C) `class Borsa implements Chiudibile { public void chiudi() { } }`  

### Risposta

**C**: `class Borsa implements Chiudibile { public void chiudi() { } }`

### Spiegazione

La classe deve scrivere il metodo `chiudi()` e dichiararlo `public`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pdp2_Public.java`

```java
public class Pdp2_Public {
    static interface Chiudibile { void chiudi(); }
    static class Borsa implements Chiudibile { public void chiudi() { } }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni: finally

### Domanda

Cosa stampa questo codice?  

```java
// ...
} finally {
    System.out.print("chiudo");
}
```

A) `apro guasto chiudo`  
B) `apro guasto`  
C) `apro chiudo`  

### Risposta

**A**: `apro guasto chiudo`

### Spiegazione

Si stampa `apro`, l'errore porta al `catch` (`guasto`) e il `finally` si esegue sempre (`chiudo`).

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `Pdp2_Finally.java`

```java
public class Pdp2_Finally {
    public static void main(String[] args) {
        try {
            System.out.print("apro ");
            int[] v = new int[1];
            v[4] = 2;
        } catch (Exception e) {
            System.out.print("guasto ");
        } finally {
            System.out.print("chiudo");
        }
    }
}
```

Output:

```text
apro guasto chiudo
```

---

## Interfacce: tipo del riferimento

### Domanda

Quale riga NON compila?  

```java
// ...
// nel main:
Navigante x = new Barca();
Navigante y = x;
```

A) `x.salpa();`  
B) `y.ancora();`  
C) `y.salpa();`  

### Risposta

**B**: `y.ancora();`

### Spiegazione

`y` è un alias di `x`, di tipo `Navigante`: tramite quel tipo si vedono solo i metodi dell'interfaccia.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pdp2_Riferimento.java`

```java
public class Pdp2_Riferimento {
    static interface Navigante { void salpa(); }
    static class Barca implements Navigante {
        public void salpa() { }
        public void ancora() { }
    }

    public static void main(String[] args) {
        Navigante x = new Barca();
        Navigante y = x;
        y.salpa();
        x.salpa();
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni: try e catch

### Domanda

Cosa stampa questo codice?  

```java
// ...
} catch (Exception e) {
    System.out.println("sbagliato");
}
```

A) `sbagliato`  
B) `fatto`  
C) Non stampa nulla.  

### Risposta

**A**: `sbagliato`

### Spiegazione

La posizione 8 non esiste: nasce un'eccezione, la stampa di `fatto` è saltata e si esegue il `catch`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pdp2_Catch.java`

```java
public class Pdp2_Catch {
    public static void main(String[] args) {
        int[] v = new int[3];
        try {
            v[8] = 1;
            System.out.println("fatto");
        } catch (Exception e) {
            System.out.println("sbagliato");
        }
    }
}
```

Output:

```text
sbagliato
```

---

## Interfacce: la parola giusta

### Domanda

`Nuotante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Pesce ______ Nuotante { }
```

A) `implements`  
B) `new`  
C) `extends`  

### Risposta

**A**: `implements`

### Spiegazione

Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pdp2_Parola.java`

```java
public class Pdp2_Parola {
    static interface Nuotante { }
    static class Pesce implements Nuotante { }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni: lanciare

### Domanda

Quale parola lancia l'eccezione?  

```java
if (eta < 0) ______ new IllegalArgumentException("eta errata");
```

A) `catch`  
B) `throw`  
C) `throws`  

### Risposta

**B**: `throw`

### Spiegazione

`throw` lancia un'eccezione; `throws` la dichiara nell'intestazione del metodo; `catch` la cattura.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `Pdp2_Throw.java`

```java
public class Pdp2_Throw {
    public static void main(String[] args) {
        int eta = 5;
        if (eta < 0) throw new IllegalArgumentException("eta errata");
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Interfacce: vettore

### Domanda

Cosa stampa questo codice?  

```java
// ...
Sonoro[] v = { new Campana(), new Tamburo() };
v[0].suono();
v[1].suono();
```

A) `Din Bum`  
B) `Din Din`  
C) `Bum Din`  

### Risposta

**A**: `Din Bum`

### Spiegazione

`v[0]` indica un `Campana` e `v[1]` un `Tamburo`: ognuno esegue il proprio metodo.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `Pdp2_Vettore.java`

```java
public class Pdp2_Vettore {
    static interface Sonoro { void suono(); }
    static class Campana implements Sonoro {
        public void suono() { System.out.print("Din "); }
    }
    static class Tamburo implements Sonoro {
        public void suono() { System.out.print("Bum "); }
    }

    public static void main(String[] args) {
        Sonoro[] v = { new Campana(), new Tamburo() };
        v[0].suono();
        v[1].suono();
    }
}
```

Output:

```text
Din Bum
```

---

## Eccezioni: righe saltate

### Domanda

Cosa stampa questo codice?  

```java
// ...
    System.out.print("M ");
}
System.out.print("N");
```

A) `K M N`  
B) `K M`  
C) `K L M N`  

### Risposta

**A**: `K M N`

### Spiegazione

`s` vale `null`: `s.length()` lancia un'eccezione, `L` è saltata, si esegue il `catch` e poi si continua con `N`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pdp2_Salta.java`

```java
public class Pdp2_Salta {
    public static void main(String[] args) {
        try {
            System.out.print("K ");
            String s = null;
            s.length();
            System.out.print("L ");
        } catch (NullPointerException ex) {
            System.out.print("M ");
        }
        System.out.print("N");
    }
}
```

Output:

```text
K M N
```

---

## Eccezioni: chiamare un metodo con throws

### Domanda

Quale riga compila?  

```java
// ...
}
// nel main (senza throws):
Cassa x = new Cassa();
```

A) `try { x.paga(); }`  
B) `x.paga();`  
C) `try { x.paga(); } catch (Exception e) { }`  

### Risposta

**C**: `try { x.paga(); } catch (Exception e) { }`

### Spiegazione

`Exception` è controllata: la chiamata va messa in un `try` con il suo `catch`.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `Pdp2_Controllata.java`

```java
public class Pdp2_Controllata {
    static class Cassa {
        void paga() throws Exception { }
    }

    public static void main(String[] args) {
        Cassa x = new Cassa();
        try { x.paga(); } catch (Exception e) { }
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Interfacce: quale metodo

### Domanda

Cosa stampa questo codice?  

```java
// ...
// nel main:
Sonoro x = new Tamburo();
x.suono();
```

A) Un errore.  
B) `Din`  
C) `Bum`  

### Risposta

**C**: `Bum`

### Spiegazione

L'oggetto creato con `new` è un `Tamburo`: si esegue il suo metodo.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `Pdp2_Polimorfo.java`

```java
public class Pdp2_Polimorfo {
    static interface Sonoro { void suono(); }
    static class Campana implements Sonoro {
        public void suono() { System.out.println("Din"); }
    }
    static class Tamburo implements Sonoro {
        public void suono() { System.out.println("Bum"); }
    }

    public static void main(String[] args) {
        Sonoro x = new Tamburo();
        x.suono();
    }
}
```

Output:

```text
Bum
```

---

## Interfacce: creare oggetti

### Domanda

Quale riga è corretta?  

```java
interface Apribile { }
class Porta implements Apribile { }
```

A) `Apribile x = new Apribile();`  
B) `Porta x = new Apribile();`  
C) `Apribile x = new Porta();`  

### Risposta

**C**: `Apribile x = new Porta();`

### Spiegazione

Con `new` si crea un oggetto di una classe (`Porta`), non di un'interfaccia.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pdp2_Oggetto.java`

```java
public class Pdp2_Oggetto {
    static interface Apribile { }
    static class Porta implements Apribile { }

    public static void main(String[] args) {
        Apribile x = new Porta();
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

