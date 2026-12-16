# Verifica PEI: risposte spiegate

Domanda (abbreviata se lunga: il codice completo è nel programma), risposta, spiegazione, tutorial Oracle (in inglese, JDK 8) e programma completo in un solo file (Java 21).

---

## Interfacce: metodo obbligatorio

### Domanda

Quale classe è corretta?  

```java
interface Saluto { void ciao(); }
```

A) `class A implements Saluto { }`  
B) `class A implements Saluto { public void addio() { } }`  
C) `class A implements Saluto { public void ciao() { } }`  

### Risposta

**C**: `class A implements Saluto { public void ciao() { } }`

### Spiegazione

La classe deve scrivere il metodo `ciao()` dell'interfaccia.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pei_Obbligo.java`

```java
public class Pei_Obbligo {
    static interface Saluto { void ciao(); }
    static class A implements Saluto { public void ciao() { } }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni: lanciare

### Domanda

Quale parola "lancia" un errore?  

```java
if (voto > 10) ______ new IllegalArgumentException("voto errato");
```

A) `new`  
B) `class`  
C) `throw`  

### Risposta

**C**: `throw`

### Spiegazione

`throw` lancia un'eccezione.

### Tutorial Oracle

[How to Throw Exceptions](https://docs.oracle.com/javase/tutorial/essential/exceptions/throwing.html)

### Programma: `Pei_Throw.java`

```java
public class Pei_Throw {
    public static void main(String[] args) {
        int voto = 5;
        if (voto > 10) throw new IllegalArgumentException("voto errato");
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Interfacce: oggetti

### Domanda

Quale riga è corretta?  

```java
interface Volante { }
class Aereo implements Volante { }
```

A) `Aereo v = new Volante();`  
B) `Volante v = new Volante();`  
C) `Volante v = new Aereo();`  

### Risposta

**C**: `Volante v = new Aereo();`

### Spiegazione

`new` si usa con la classe `Aereo`, non con l'interfaccia.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pei_Istanza.java`

```java
public class Pei_Istanza {
    static interface Volante { }
    static class Aereo implements Volante { }

    public static void main(String[] args) {
        Volante v = new Aereo();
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
    System.out.print("due");
}
```

A) `due`  
B) `uno due`  
C) `uno`  

### Risposta

**B**: `uno due`

### Spiegazione

Il `finally` si esegue sempre, dopo il `try`.

### Tutorial Oracle

[The finally Block](https://docs.oracle.com/javase/tutorial/essential/exceptions/finally.html)

### Programma: `Pei_Finally.java`

```java
public class Pei_Finally {
    public static void main(String[] args) {
        try {
            System.out.print("uno ");
        } finally {
            System.out.print("due");
        }
    }
}
```

Output:

```text
uno due
```

---

## Eccezioni: con errore

### Domanda

Cosa stampa il codice?  

```java
// ...
} catch (Exception e) {
    System.out.println("male");
}
```

A) `male`  
B) `bene`  
C) Niente.  

### Risposta

**A**: `male`

### Spiegazione

L'errore salta la stampa di `bene` e fa eseguire il `catch`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pei_Errore.java`

```java
public class Pei_Errore {
    public static void main(String[] args) {
        try {
            int x = 5 / 0;
            System.out.println("bene");
        } catch (Exception e) {
            System.out.println("male");
        }
    }
}
```

Output:

```text
male
```

---

## Creare un oggetto

### Domanda

Cosa fa la parola `new`?  

```java
Cane c = new Cane();
```

A) Crea un oggetto.  
B) Stampa una parola.  
C) Cancella un oggetto.  

### Risposta

**A**: Crea un oggetto.

### Spiegazione

`new` crea un nuovo oggetto.

### Tutorial Oracle

[Creating Objects](https://docs.oracle.com/javase/tutorial/java/javaOO/objectcreation.html)

### Programma: `Pei_New.java`

```java
public class Pei_New {
    static class Cane { }

    public static void main(String[] args) {
        Cane c = new Cane();
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni: nessun errore

### Domanda

Cosa stampa il codice?  

```java
// ...
} catch (Exception e) {
    System.out.println("errore");
}
```

A) `errore`  
B) `ciao` e `errore`  
C) `ciao`  

### Risposta

**C**: `ciao`

### Spiegazione

Senza errori il `catch` non viene eseguito.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pei_Senza_errore.java`

```java
public class Pei_Senza_errore {
    public static void main(String[] args) {
        try {
            System.out.println("ciao");
        } catch (Exception e) {
            System.out.println("errore");
        }
    }
}
```

Output:

```text
ciao
```

---

## Realizzare un'interfaccia

### Domanda

`Volante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Aquila ______ Volante { }
```

A) `implements`  
B) `catch`  
C) `new`  

### Risposta

**A**: `implements`

### Spiegazione

Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

### Tutorial Oracle

[Implementing an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/usinginterface.html)

### Programma: `Pei_Implements.java`

```java
public class Pei_Implements {
    static interface Volante { }
    static class Aquila implements Volante { }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## A cosa serve catch

### Domanda

A cosa serve il blocco `catch`?  

```java
// ...
} catch (Exception e) {
    // qui si va se c'è un errore
}
```

A) A cancellare il programma.  
B) A gestire un errore.  
C) A creare un oggetto.  

### Risposta

**B**: A gestire un errore.

### Spiegazione

Il `catch` viene eseguito quando nel `try` nasce un'eccezione.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pei_Try.java`

```java
public class Pei_Try {
    public static void main(String[] args) {
        try {
            // istruzioni
        } catch (Exception e) {
            // qui si va se c'è un errore
        }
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
Parlante x = new Cane();
x.verso();
```

A) `Cane`  
B) `verso`  
C) `Bau`  

### Risposta

**C**: `Bau`

### Spiegazione

L'oggetto è un `Cane`: il metodo `verso()` stampa `Bau`.

### Tutorial Oracle

[Using an Interface as a Type](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceAsType.html)

### Programma: `Pei_Metodo.java`

```java
public class Pei_Metodo {
    static interface Parlante { void verso(); }
    static class Cane implements Parlante {
        public void verso() { System.out.println("Bau"); }
    }

    public static void main(String[] args) {
        Parlante x = new Cane();
        x.verso();
    }
}
```

Output:

```text
Bau
```

---

## Dichiarare un'interfaccia

### Domanda

Quale parola crea un'interfaccia?  

```java
______ Volante {
    void vola();
}
```

A) `new`  
B) `class`  
C) `interface`  

### Risposta

**C**: `interface`

### Spiegazione

Un'interfaccia si dichiara con la parola `interface`.

### Tutorial Oracle

[Defining an Interface](https://docs.oracle.com/javase/tutorial/java/IandI/interfaceDef.html)

### Programma: `Pei_Interface.java`

```java
public class Pei_Interface {
    static interface Volante {
        void vola();
    }

    public static void main(String[] args) {
    }
}
```

Il programma non stampa nulla: serve a mostrare che compila.

---

## Eccezioni e vettori

### Domanda

Cosa stampa il codice?  

```java
// ...
} catch (Exception e) {
    System.out.println("posto inesistente");
}
```

A) `salvato`  
B) `posto inesistente`  
C) Niente.  

### Risposta

**B**: `posto inesistente`

### Spiegazione

La posizione 5 non esiste: si esegue il `catch`.

### Tutorial Oracle

[The catch Blocks](https://docs.oracle.com/javase/tutorial/essential/exceptions/catch.html)

### Programma: `Pei_Vettore.java`

```java
public class Pei_Vettore {
    public static void main(String[] args) {
        int[] v = new int[2];
        try {
            v[5] = 1;
            System.out.println("salvato");
        } catch (Exception e) {
            System.out.println("posto inesistente");
        }
    }
}
```

Output:

```text
posto inesistente
```

