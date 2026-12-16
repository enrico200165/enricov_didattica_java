# Verifica PEI (etichetta sul foglio: Var. G): soluzioni per il docente

Domande nell'ordine del fascicolo. La spiegazione è richiesta solo a chi NON ha disgrafia: per loro, risposta senza spiegazione = zero punti. Chi ha disgrafia è valutato sulla sola scelta.

---

## Interfacce: metodo obbligatorio (medio alta)

Quale classe è corretta?  

```java
interface Saluto { void ciao(); }
```

A) `class A implements Saluto { }`  
B) `class A implements Saluto { public void addio() { } }`  
C) `class A implements Saluto { public void ciao() { } }`  

**Risposta.** **C**: `class A implements Saluto { public void ciao() { } }`

**Spiegazione.** La classe deve scrivere il metodo `ciao()` dell'interfaccia.

---

## Eccezioni: lanciare (media)

Quale parola "lancia" un errore?  

```java
if (voto > 10) ______ new IllegalArgumentException("voto errato");
```

A) `new`  
B) `class`  
C) `throw`  

**Risposta.** **C**: `throw`

**Spiegazione.** `throw` lancia un'eccezione.

---

## Interfacce: oggetti (medio alta)

Quale riga è corretta?  

```java
interface Volante { }
class Aereo implements Volante { }
```

A) `Aereo v = new Volante();`  
B) `Volante v = new Volante();`  
C) `Volante v = new Aereo();`  

**Risposta.** **C**: `Volante v = new Aereo();`

**Spiegazione.** `new` si usa con la classe `Aereo`, non con l'interfaccia.

---

## Eccezioni: finally (medio alta)

Cosa stampa questo codice?  

```java
try {
    System.out.print("uno ");
} finally {
    System.out.print("due");
}
```

A) `due`  
B) `uno due`  
C) `uno`  

**Risposta.** **B**: `uno due`

**Spiegazione.** Il `finally` si esegue sempre, dopo il `try`.

---

## Eccezioni: con errore (media)

Cosa stampa il codice?  

```java
try {
    int x = 5 / 0;
    System.out.println("bene");
} catch (Exception e) {
    System.out.println("male");
}
```

A) `male`  
B) `bene`  
C) Niente.  

**Risposta.** **A**: `male`

**Spiegazione.** L'errore salta la stampa di `bene` e fa eseguire il `catch`.

---

## Creare un oggetto (semplice)

Cosa fa la parola `new`?  

```java
Cane c = new Cane();
```

A) Crea un oggetto.  
B) Stampa una parola.  
C) Cancella un oggetto.  

**Risposta.** **A**: Crea un oggetto.

**Spiegazione.** `new` crea un nuovo oggetto.

---

## Eccezioni: nessun errore (media)

Cosa stampa il codice?  

```java
try {
    System.out.println("ciao");
} catch (Exception e) {
    System.out.println("errore");
}
```

A) `errore`  
B) `ciao` e `errore`  
C) `ciao`  

**Risposta.** **C**: `ciao`

**Spiegazione.** Senza errori il `catch` non viene eseguito.

---

## Realizzare un'interfaccia (semplice)

`Volante` è un'interfaccia. Quale parola va al posto della riga vuota?  

```java
class Aquila ______ Volante { }
```

A) `implements`  
B) `catch`  
C) `new`  

**Risposta.** **A**: `implements`

**Spiegazione.** Fra una classe e un'interfaccia si usa `implements`; `extends` si usa fra due classi.

---

## A cosa serve catch (semplice)

A cosa serve il blocco `catch`?  

```java
try {
    // istruzioni
} catch (Exception e) {
    // qui si va se c'è un errore
}
```

A) A cancellare il programma.  
B) A gestire un errore.  
C) A creare un oggetto.  

**Risposta.** **B**: A gestire un errore.

**Spiegazione.** Il `catch` viene eseguito quando nel `try` nasce un'eccezione.

---

## Interfacce: quale metodo (media)

Cosa stampa questo codice?  

```java
interface Parlante { void verso(); }
class Cane implements Parlante {
    public void verso() { System.out.println("Bau"); }
}
// nel main:
Parlante x = new Cane();
x.verso();
```

A) `Cane`  
B) `verso`  
C) `Bau`  

**Risposta.** **C**: `Bau`

**Spiegazione.** L'oggetto è un `Cane`: il metodo `verso()` stampa `Bau`.

---

## Dichiarare un'interfaccia (semplice)

Quale parola crea un'interfaccia?  

```java
______ Volante {
    void vola();
}
```

A) `new`  
B) `class`  
C) `interface`  

**Risposta.** **C**: `interface`

**Spiegazione.** Un'interfaccia si dichiara con la parola `interface`.

---

## Eccezioni e vettori (medio alta)

Cosa stampa il codice?  

```java
int[] v = new int[2];
try {
    v[5] = 1;
    System.out.println("salvato");
} catch (Exception e) {
    System.out.println("posto inesistente");
}
```

A) `salvato`  
B) `posto inesistente`  
C) Niente.  

**Risposta.** **B**: `posto inesistente`

**Spiegazione.** La posizione 5 non esiste: si esegue il `catch`.

