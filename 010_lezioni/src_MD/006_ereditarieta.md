# 006 - Ereditarietà

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- definire una sottoclasse con `extends`;  
- spiegare che cosa viene ereditato;  
- usare `super` per richiamare costruttori e metodi della superclasse;  
- ridefinire un metodo rispettando le regole dell'overriding;  
- decidere quando usare l'ereditarietà e quando la composizione.  

## Prerequisiti

- Lezioni 004 e 005.  

## 1. Il problema

In un registro servono le classi `Studente` e `Docente`. Entrambe hanno nome, cognome ed età, con gli stessi controlli e gli stessi getter. Copiare il codice significa doverlo correggere in più punti.

L'**ereditarietà** permette di definire una classe a partire da un'altra: la nuova classe riceve quello che c'è nella prima e aggiunge o modifica solo ciò che la distingue.

| Termine | Significato | Sinonimi |
|---|---|---|
| **superclasse** | la classe di partenza | classe base, classe padre |
| **sottoclasse** | la classe derivata | classe derivata, classe figlia |

La parola chiave è `extends`. La relazione espressa è **"è un"**: uno studente **è una** persona.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    class Persona {
        -String nome
        -int eta
        +getNome() String
        +getEta() int
        +descrivi() String
    }
    class Studente {
        -String classe
        -double media
        +isPromosso() boolean
        +descrivi() String
    }
    class Docente {
        -String materia
        +descrivi() String
    }
    Persona <|-- Studente
    Persona <|-- Docente
```

Nella notazione UML la freccia continua con il triangolo vuoto va dalla sottoclasse alla superclasse.

## 2. Il primo esempio

```java
// File: Persona.java
public class Persona {
    private final String nome;
    private final int eta;

    public Persona(String nome, int eta) {
        if (nome == null || nome.isBlank() || eta < 0) {
            throw new IllegalArgumentException("dati non validi");
        }
        this.nome = nome;
        this.eta = eta;
    }

    public String getNome() {
        return nome;
    }

    public int getEta() {
        return eta;
    }

    public String descrivi() {
        return "Nome: " + nome + ", età: " + eta;
    }
}
```

```java
// File: Studente.java
public class Studente extends Persona {
    private final String classe;
    private final double media;

    public Studente(String nome, int eta, String classe, double media) {
        super(nome, eta);                 // costruisce la parte "Persona"
        this.classe = classe;
        this.media = media;
    }

    public boolean isPromosso() {         // metodo nuovo
        return media >= 6;
    }

    @Override
    public String descrivi() {            // metodo ridefinito
        return super.descrivi() + ", classe: " + classe + ", media: " + media;
    }
}
```

```java
// File: ProvaStudente.java
public class ProvaStudente {
    public static void main(String[] args) {
        Studente s = new Studente("Anna", 16, "3B", 7.5);

        System.out.println(s.getNome());       // metodo ereditato
        System.out.println(s.isPromosso());    // metodo proprio
        System.out.println(s.descrivi());      // metodo ridefinito
    }
}
```

`Studente` non dichiara `getNome`, ma lo possiede perché lo eredita.

## 3. Che cosa si eredita

Un oggetto `Studente` contiene **tutti** gli attributi di istanza, compresi quelli dichiarati in `Persona`.

| Membro della superclasse | Nella sottoclasse |
|---|---|
| `public` e `protected` | ereditato e utilizzabile |
| senza modificatore | ereditato solo se la sottoclasse è nello stesso package |
| `private` | **non** accessibile per nome; gli attributi privati esistono comunque dentro l'oggetto e si usano tramite i metodi della superclasse |
| costruttori | **non** ereditati; si richiamano con `super(...)` |

In `Studente` l'istruzione `return nome;` non compila, perché `nome` è `private` in `Persona`. Si usa `getNome()`.

### Una sola superclasse

In Java una classe può estendere **una sola** classe. Può però avere molte sottoclassi, e le sottoclassi possono essere estese a loro volta, formando una **gerarchia**. La relazione è transitiva: se `Rappresentante extends Studente`, un rappresentante è uno studente e quindi anche una persona.

### `Object`

Una classe senza `extends` estende automaticamente `java.lang.Object`. Per questo ogni oggetto possiede metodi come `toString`, `equals`, `hashCode` e `getClass`. I primi tre sono l'argomento della lezione 009.

## 4. Costruttori e `super(...)`

Costruendo un oggetto di una sottoclasse, prima si inizializza la parte della superclasse, poi quella della sottoclasse.

Regole valide in Java 21:

- `super(...)` chiama un costruttore della superclasse e deve essere la **prima istruzione** del costruttore;  
- se non si scrive né `super(...)` né `this(...)`, il compilatore inserisce `super()`, **senza argomenti**;  
- se la superclasse non ha un costruttore senza argomenti accessibile, bisogna scrivere `super(...)` con gli argomenti, altrimenti la compilazione fallisce.  

```java
// File: Ordine.java
public class Ordine {
    static class A {
        A() {
            System.out.println("costruttore di A");
        }
    }

    static class B extends A {
        B() {                              // super() inserito dal compilatore
            System.out.println("costruttore di B");
        }
    }

    static class C extends B {
        C() {
            System.out.println("costruttore di C");
        }
    }

    public static void main(String[] args) {
        new C();
    }
}
```

Output:

```text
costruttore di A
costruttore di B
costruttore di C
```

## 5. Overriding

Una sottoclasse fa **overriding** quando ridefinisce un metodo di istanza ereditato, con lo **stesso nome** e la **stessa lista di parametri**.

Regole:

| Elemento | Regola |
|---|---|
| nome e parametri | identici (altrimenti è un overload) |
| tipo restituito | lo stesso; per i tipi riferimento può essere un sottotipo (*tipo covariante*) |
| visibilità | uguale o più ampia (da `protected` a `public` sì, il contrario no) |
| eccezioni controllate | non se ne possono aggiungere di più generali (lezione 010) |
| metodo `final` | non si può ridefinire |
| metodo `private` | non è ereditato: un metodo con lo stesso nome è indipendente |
| metodo `static` | non si ridefinisce: un metodo statico con la stessa firma **nasconde** l'altro |

### `@Override`

L'annotazione `@Override` non crea l'overriding: chiede al compilatore di **verificare** che esista un metodo da ridefinire. Va usata sempre. Senza, un errore di battitura crea in silenzio un metodo nuovo.

```text
public String Descrivi() { ... }          // maiuscola: è un altro metodo

@Override
public String Descrivi() { ... }          // il compilatore segnala l'errore
```

### Overriding e overloading

| | Overriding | Overloading |
|---|---|---|
| dove | tra superclasse e sottoclasse | stessa classe, oppure metodi ereditati |
| parametri | identici | diversi |
| scelta | in esecuzione, secondo la classe dell'oggetto | in compilazione, secondo i tipi dichiarati |

Se in `Studente` si scrive `descrivi(String prefisso)`, si **aggiunge** un metodo: `descrivi()` resta quello ereditato. I casi più difficili sono nell'approfondimento 901.

### `super.metodo()`

Dentro la sottoclasse, `super.descrivi()` chiama la versione della superclasse. Serve a **estendere** un comportamento invece di riscriverlo. Senza `super.`, la chiamata `descrivi()` dentro `descrivi()` richiamerebbe se stessa senza fine.

Specifica ufficiale: JLS §8.4.8, Inheritance, Overriding, and Hiding: <https://docs.oracle.com/javase/specs/jls/se21/html/jls-8.html#jls-8.4.8>.

## 6. `protected`

Un membro `protected` è accessibile alle classi dello **stesso package** e alle **sottoclassi**, anche in altri package. In un altro package, la sottoclasse può usarlo sui propri oggetti (`this`, `super` o riferimenti del proprio tipo), non attraverso un riferimento qualsiasi del tipo della superclasse.

Un attributo `protected` espone lo stato a tutte le sottoclassi, che potrebbero violare le invarianti. Di solito è meglio:

- attributi `private`;  
- se serve, metodi `protected` che li modificano con i controlli necessari.  

```java
// File: ContoBase.java
public class ContoBase {
    private long saldo;

    public long getSaldo() {
        return saldo;
    }

    public void versa(long centesimi) {
        if (centesimi <= 0) {
            throw new IllegalArgumentException("importo non positivo");
        }
        saldo += centesimi;
    }

    /** Limite al di sotto del quale il saldo non può scendere. */
    protected long saldoMinimo() {
        return 0;
    }

    public final boolean preleva(long centesimi) {
        if (centesimi <= 0) {
            throw new IllegalArgumentException("importo non positivo");
        }
        if (saldo - centesimi < saldoMinimo()) {
            return false;
        }
        saldo -= centesimi;
        return true;
    }
}
```

```java
// File: ContoConFido.java
public class ContoConFido extends ContoBase {
    private final long fido;

    public ContoConFido(long fido) {
        if (fido < 0) {
            throw new IllegalArgumentException("fido negativo");
        }
        this.fido = fido;
    }

    @Override
    protected long saldoMinimo() {
        return -fido;
    }
}
```

```java
// File: ProvaConti.java
public class ProvaConti {
    public static void main(String[] args) {
        ContoBase normale = new ContoBase();
        ContoBase conFido = new ContoConFido(5_000);
        normale.versa(1_000);
        conFido.versa(1_000);

        System.out.println(normale.preleva(3_000));   // false
        System.out.println(conFido.preleva(3_000));   // true
        System.out.println(conFido.getSaldo());       // -2000
    }
}
```

La sottoclasse cambia **solo la regola** che la distingue. Il metodo `preleva` è `final`, quindi i controlli non possono essere aggirati.

## 7. `final` e classi non estendibili

- un metodo `final` non può essere ridefinito;  
- una classe `final` non può avere sottoclassi (per esempio `String`).  

Si usa per proteggere regole che non devono cambiare e per classi non progettate per essere estese.

### Non chiamare metodi ridefinibili nel costruttore

Il costruttore della superclasse viene eseguito **prima** che gli attributi della sottoclasse siano inizializzati. Se chiama un metodo ridefinito, questo può vedere valori ancora non assegnati.

```java
// File: Trappola.java
public class Trappola {
    static class Base {
        Base() {
            stampa();                        // chiama la versione di Derivata
        }

        void stampa() {
            System.out.println("Base");
        }
    }

    static class Derivata extends Base {
        private String messaggio = "pronto";

        @Override
        void stampa() {
            System.out.println("messaggio = " + messaggio);
        }
    }

    public static void main(String[] args) {
        new Derivata().stampa();
    }
}
```

Output:

```text
messaggio = null
messaggio = pronto
```

Per evitarlo, nei costruttori chiamare solo metodi `private`, `final` o `static`.

## 8. Ereditarietà o composizione?

Con la **composizione** una classe contiene un riferimento a un oggetto di un'altra classe e lo usa. La relazione è **"ha un"**.

| Frase | Relazione | Soluzione |
|---|---|---|
| un'auto **è un** veicolo | specializzazione | `class Auto extends Veicolo` |
| un'auto **ha un** motore | composizione | attributo `Motore motore` |

Prima di usare `extends` controllare il **principio di sostituzione**: un oggetto della sottoclasse deve poter essere usato ovunque si aspetta un oggetto della superclasse, senza sorprese. Non basta voler riusare del codice.

Esempio sbagliato: `Pila extends ArrayList`. Una pila permette di inserire e togliere solo in cima, ma erediterebbe i metodi che inseriscono e tolgono in qualsiasi posizione. La soluzione corretta è una pila che **contiene** una lista (o un array) e offre solo le operazioni della pila.

Nel dubbio, la composizione è di solito la scelta più flessibile: si può cambiare l'oggetto contenuto senza cambiare l'interfaccia pubblica della classe.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| manca `super(...)` e la superclasse non ha il costruttore senza argomenti | errore di compilazione | chiamare `super(...)` con gli argomenti |
| `super(...)` dopo altre istruzioni | errore di compilazione in Java 21 | metterlo come prima istruzione |
| accedere a un attributo `private` ereditato | errore di compilazione | usare il getter |
| dichiarare di nuovo nella sottoclasse un attributo della superclasse | ci sono **due** attributi diversi con lo stesso nome | eliminare la ripetizione |
| overriding con parametri diversi | si crea un overload | copiare la firma e usare `@Override` |
| visibilità ridotta nell'overriding | `attempting to assign weaker access privileges` | mantenere o ampliare la visibilità |
| `descrivi()` al posto di `super.descrivi()` | ricorsione infinita, `StackOverflowError` | aggiungere `super.` |
| usare `extends` per una relazione "ha un" | la classe eredita operazioni senza senso | usare la composizione |

## Domande di verifica

1. Che cosa si intende per superclasse e sottoclasse?  
2. I costruttori vengono ereditati?  
3. Un attributo `private` della superclasse esiste negli oggetti della sottoclasse? Si può usare per nome?  
4. In quale ordine vengono eseguiti i costruttori di una gerarchia?  
5. A che cosa serve `@Override`?  
6. Quali differenze ci sono tra overriding e overloading?  
7. Perché è pericoloso chiamare un metodo ridefinibile da un costruttore?  
8. Perché `Motore extends Auto` è un errore di progetto?  

## Esercizi

Le soluzioni sono in `006_ereditarieta_soluzioni.md`.

### Base

- **E006.1** Creare `Persona` (nome, età; `descrivi()` nel formato `Nome: Mario, età: 45`) e la sottoclasse `Studente` (classe, media), con `super(...)`, l'overriding di `descrivi()` che riusa quello della superclasse, e il metodo `isPromosso()`. Formato: `Nome: Anna, età: 16, classe: 3B, media: 7.5`.  
- **E006.2** Aggiungere `Docente extends Persona` con la materia insegnata.  
- **E006.3** Prevedere l'output dell'esempio `Ordine` dopo avere aggiunto un messaggio con un parametro in ogni costruttore, usando `super(...)` esplicito.  

### Intermedio

- **E006.4** Creare `Veicolo` (targa, velocità, `accelera(delta)` con velocità massima di 130) e `Camion`, che ha una velocità massima di 90. Ridefinire solo ciò che serve.  
- **E006.5** Creare `Dipendente` (nome, stipendio base, `stipendio()`) e `Responsabile`, che aggiunge un'indennità. Usare `super.stipendio()`.  
- **E006.6** Realizzare la classe `Pila` di stringhe con la composizione, offrendo solo `push`, `pop`, `isVuota`.  

### Avanzato

- **E006.7** Aggiungere ai conti dell'esempio `ContoRisparmio`, che non permette di scendere sotto un deposito minimo. Non modificare `ContoBase`.  
- **E006.8** Per ciascuna coppia dire se è corretto usare `extends` e motivare: `Cerchio`/`Punto`, `Moto`/`Veicolo`, `Biblioteca`/`Libro`, `Manager`/`Dipendente`, `Quadrato`/`Rettangolo` quando il rettangolo ha i metodi `setBase` e `setAltezza`.  
