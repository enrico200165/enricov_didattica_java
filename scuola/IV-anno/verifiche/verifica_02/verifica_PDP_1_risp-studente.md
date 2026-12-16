# Verifica PDP 1: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Eccezioni: righe saltate

### Domanda

Cosa stampa questo codice?  

```java
// ...
    System.out.print("C ");
}
System.out.print("D");
```

A) `A B C D`  
B) `A C D`  
C) `A C`  

### Risposta

**B**: `A C D`

### Spiegazione

`s` vale `null`: `s.length()` lancia un'eccezione, `B` è saltata, si esegue il `catch` e poi si continua con `D`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pdp1_Salta.java`

```java
public class Pdp1_Salta {
    public static void main(String[] args) {
        try {
            System.out.print("A ");
            String s = null;
            s.length();
            System.out.print("B ");
        } catch (NullPointerException ex) {
            System.out.print("C ");
        }
        System.out.print("D");
    }
}
```

Output:

```text
A C D
```

---

## Eccezioni: finally

### Domanda

Cosa stampa questo codice?  

```java
// ...
} finally {
    System.out.print("fine");
}
```

A) `inizio fine`  
B) `inizio errore fine`  
C) `inizio errore`  

### Risposta

**B**: `inizio errore fine`

### Spiegazione

Si stampa `inizio`, l'errore porta al `catch` (`errore`) e il `finally` si esegue sempre (`fine`).

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `Pdp1_Finally.java`

```java
public class Pdp1_Finally {
    public static void main(String[] args) {
        try {
            System.out.print("inizio ");
            int[] v = new int[1];
            v[4] = 2;
        } catch (Exception e) {
            System.out.print("errore ");
        } finally {
            System.out.print("fine");
        }
    }
}
```

Output:

```text
inizio errore fine
```

---

## Interfacce: tipo del riferimento

### Domanda

Quale riga NON compila?  

```java
// ...
// nel main:
Volante x = new Aereo();
Volante y = x;
```

A) `y.decolla();`  
B) `x.decolla();`  
C) `y.atterra();`  

### Risposta

**C**: `y.atterra();`

### Spiegazione

`y` è un alias di `x`, di tipo `Volante`: tramite quel tipo si vedono solo i metodi dell'interfaccia.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pdp1_Riferimento.java`

```java
public class Pdp1_Riferimento {
    static interface Volante { void decolla(); }
    static class Aereo implements Volante {
        public void decolla() { }
        public void atterra() { }
    }

    public static void main(String[] args) {
        Volante x = new Aereo();
        Volante y = x;
        y.decolla();
        x.decolla();
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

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

A) `saldo negativo`  
B) `creato`  
C) `creato` e poi `saldo negativo`  

### Risposta

**A**: `saldo negativo`

### Spiegazione

Il costruttore lancia l'eccezione: `creato` è saltato e nel `catch` si stampa il messaggio.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `Pdp1_Messaggio.java`

```java
public class Pdp1_Messaggio {
    static class Conto {
        Conto(int n) {
            if (n < 0)
                throw new IllegalArgumentException("saldo negativo");
        }
    }

    public static void main(String[] args) {
        try {
            Conto x = new Conto(-1);
            System.out.println("creato");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
```

Output:

```text
saldo negativo
```

---

## Eccezioni: lanciare

### Domanda

Quale parola lancia l'eccezione?  

```java
if (voto > 10) ______ new IllegalArgumentException("voto errato");
```

A) `throws`  
B) `catch`  
C) `throw`  

### Risposta

**C**: `throw`

### Spiegazione

`throw` lancia un'eccezione; `throws` la dichiara nell'intestazione del metodo; `catch` la cattura.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `Pdp1_Throw.java`

```java
public class Pdp1_Throw {
    public static void main(String[] args) {
        int voto = 5;
        if (voto > 10) throw new IllegalArgumentException("voto errato");
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Interfacce: creare oggetti

### Domanda

Quale riga è corretta?  

```java
interface Suonabile { }
class Chitarra implements Suonabile { }
```

A) `Suonabile x = new Chitarra();`  
B) `Suonabile x = new Suonabile();`  
C) `Chitarra x = new Suonabile();`  

### Risposta

**A**: `Suonabile x = new Chitarra();`

### Spiegazione

Con `new` si crea un oggetto di una classe (`Chitarra`), non di un'interfaccia.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pdp1_Oggetto.java`

```java
public class Pdp1_Oggetto {
    static interface Suonabile { }
    static class Chitarra implements Suonabile { }

    public static void main(String[] args) {
        Suonabile x = new Chitarra();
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
Parlante x = new Gatto();
x.verso();
```

A) `Miao`  
B) Un errore.  
C) `Bau`  

### Risposta

**A**: `Miao`

### Spiegazione

L'oggetto creato con `new` è un `Gatto`: si esegue il suo metodo.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `Pdp1_Polimorfo.java`

```java
public class Pdp1_Polimorfo {
    static interface Parlante { void verso(); }
    static class Cane implements Parlante {
        public void verso() { System.out.println("Bau"); }
    }
    static class Gatto implements Parlante {
        public void verso() { System.out.println("Miao"); }
    }

    public static void main(String[] args) {
        Parlante x = new Gatto();
        x.verso();
    }
}
```

Output:

```text
Miao
```

---

## Eccezioni: try e catch

### Domanda

Cosa stampa questo codice?  

```java
// ...
} catch (Exception e) {
    System.out.println("errore");
}
```

A) Non stampa nulla.  
B) `errore`  
C) `ok`  

### Risposta

**B**: `errore`

### Spiegazione

La posizione 8 non esiste: nasce un'eccezione, la stampa di `ok` è saltata e si esegue il `catch`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pdp1_Catch.java`

```java
public class Pdp1_Catch {
    public static void main(String[] args) {
        int[] v = new int[2];
        try {
            v[8] = 1;
            System.out.println("ok");
        } catch (Exception e) {
            System.out.println("errore");
        }
    }
}
```

Output:

```text
errore
```

---

## Interfacce: scrivere la classe

### Domanda

Quale classe è scritta correttamente?  

```java
interface Accendibile { void accendi(); }
```

A) `class Lampada implements Accendibile { public void accendi() { } }`  
B) `class Lampada implements Accendibile {  }`  
C) `class Lampada implements Accendibile { void accendi() { } }`  

### Risposta

**A**: `class Lampada implements Accendibile { public void accendi() { } }`

### Spiegazione

La classe deve scrivere il metodo `accendi()` e dichiararlo `public`.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pdp1_Public.java`

```java
public class Pdp1_Public {
    static interface Accendibile { void accendi(); }
    static class Lampada implements Accendibile { public void accendi() { } }

    public static void main(String[] args) {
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
Parlante[] v = { new Gatto(), new Cane() };
v[0].verso();
v[1].verso();
```

A) `Bau Miao`  
B) `Miao Bau`  
C) `Miao Miao`  

### Risposta

**B**: `Miao Bau`

### Spiegazione

`v[0]` indica un `Gatto` e `v[1]` un `Cane`: ognuno esegue il proprio metodo.

### Tutorial Oracle

[Polymorphism](https://docs.oracle.com/javase/tutorial/java/IandI/polymorphism.html)

### Programma: `Pdp1_Vettore.java`

```java
public class Pdp1_Vettore {
    static interface Parlante { void verso(); }
    static class Cane implements Parlante {
        public void verso() { System.out.print("Bau "); }
    }
    static class Gatto implements Parlante {
        public void verso() { System.out.print("Miao "); }
    }

    public static void main(String[] args) {
        Parlante[] v = { new Gatto(), new Cane() };
        v[0].verso();
        v[1].verso();
    }
}
```

Output:

```text
Miao Bau
```

---

## Eccezioni: chiamare un metodo con throws

### Domanda

Quale riga compila?  

```java
// ...
}
// nel main (senza throws):
Porta x = new Porta();
```

A) `try { x.apri(); } catch (Exception e) { }`  
B) `try { x.apri(); }`  
C) `x.apri();`  

### Risposta

**A**: `try { x.apri(); } catch (Exception e) { }`

### Spiegazione

`Exception` è controllata: la chiamata va messa in un `try` con il suo `catch`.

### Tutorial Oracle

[The Catch or Specify Requirement](https://docs.oracle.com/javase/tutorial/essential/exceptions/catchOrDeclare.html)

### Programma: `Pdp1_Controllata.java`

```java
public class Pdp1_Controllata {
    static class Porta {
        void apri() throws Exception { }
    }

    public static void main(String[] args) {
        Porta x = new Porta();
        try { x.apri(); } catch (Exception e) { }
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Interfacce: la parola giusta

### Domanda

`Volante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Aquila ______ Volante { }
```

A) `extends`  
B) `implements`  
C) `new`  

### Risposta

**B**: `implements`

### Spiegazione

Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pdp1_Parola.java`

```java
public class Pdp1_Parola {
    static interface Volante { }
    static class Aquila implements Volante { }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

