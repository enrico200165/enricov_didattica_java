# 004 - Classi, oggetti, costruttori e riferimenti

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- distinguere classe e oggetto;  
- definire una classe con attributi, costruttori e metodi;  
- creare oggetti e usarli;  
- spiegare il comportamento di riferimenti, `null`, `this`, `==` e del passaggio di oggetti ai metodi;  
- fare collaborare oggetti di classi diverse.  

## Prerequisiti

- Lezione 003, in particolare metodi, array e passaggio degli argomenti.  

## 1. Perché le classi

Per gestire dei libri con le sole variabili servirebbero array separati per titoli, autori e numero di pagine, da tenere allineati tramite gli indici. I dati di uno stesso libro sarebbero sparsi, e il codice che li usa pure.

La programmazione **orientata agli oggetti** riunisce in un'unica unità i **dati** e le **operazioni** su di essi.

- Una **classe** è la descrizione di un tipo di entità: stabilisce quali dati e quali operazioni avranno i suoi oggetti.  
- Un **oggetto**, o **istanza**, è un elemento concreto creato a partire dalla classe.  

Dalla classe `Libro` si possono creare molti oggetti, ognuno con il proprio titolo e il proprio autore.

Ogni oggetto ha:

| Aspetto | Significato | In Java |
|---|---|---|
| **stato** | i valori dei suoi dati | attributi (o *campi*) |
| **comportamento** | le operazioni che sa fare | metodi |
| **identità** | è distinto dagli altri oggetti, anche se hanno lo stesso stato | il riferimento |

## 2. La prima classe

```java
// File: Libro.java
public class Libro {
    // attributi
    String titolo;
    String autore;
    int pagine;

    // metodo
    String descrivi() {
        return titolo + " di " + autore + " (" + pagine + " pagine)";
    }
}
```

```java
// File: ProvaLibro.java
public class ProvaLibro {
    public static void main(String[] args) {
        Libro primo = new Libro();
        primo.titolo = "Il barone rampante";
        primo.autore = "Italo Calvino";
        primo.pagine = 240;

        Libro secondo = new Libro();
        secondo.titolo = "Il nome della rosa";
        secondo.autore = "Umberto Eco";
        secondo.pagine = 500;

        System.out.println(primo.descrivi());
        System.out.println(secondo.descrivi());
    }
}
```

I due file stanno nella stessa cartella. Si compilano insieme e si esegue la classe che ha il `main`:

```text
javac Libro.java ProvaLibro.java
java ProvaLibro
```

- `new Libro()` crea un oggetto;  
- il punto dà accesso agli attributi e ai metodi (`primo.titolo`, `primo.descrivi()`);  
- il metodo `descrivi` **non è `static`**: viene chiamato su un oggetto e usa gli attributi di quell'oggetto.  

In questa lezione gli attributi sono accessibili direttamente per mostrare il meccanismo. Nella lezione 005 si vedrà perché di norma vanno dichiarati `private`.

### Valori iniziali degli attributi

A differenza delle variabili locali, gli attributi hanno un valore iniziale automatico.

| Tipo dell'attributo | Valore iniziale |
|---|---|
| numerico | `0` |
| `boolean` | `false` |
| `char` | carattere di codice 0 |
| riferimento (`String`, array, classi) | `null` |

## 3. Costruttori

Nell'esempio precedente si può creare un libro senza titolo, oppure dimenticare di assegnare un attributo. Un **costruttore** inizializza l'oggetto nel momento in cui viene creato.

Un costruttore:

- ha **lo stesso nome della classe**;  
- **non ha un tipo restituito**, nemmeno `void`;  
- viene eseguito da `new`.  

```java
// File: Studente.java
public class Studente {
    String nome;
    int eta;
    String classe;

    Studente(String nome, int eta, String classe) {
        this.nome = nome;
        this.eta = eta;
        this.classe = classe;
    }

    // secondo costruttore: studente non ancora assegnato a una classe
    Studente(String nome, int eta) {
        this(nome, eta, "da assegnare");
    }

    String descrivi() {
        return nome + ", " + eta + " anni, classe " + classe;
    }
}
```

```java
// File: ProvaStudente.java
public class ProvaStudente {
    public static void main(String[] args) {
        Studente anna = new Studente("Anna", 17, "4A");
        Studente luca = new Studente("Luca", 16);
        System.out.println(anna.descrivi());
        System.out.println(luca.descrivi());
    }
}
```

### `this`

`this` indica l'**oggetto corrente**, cioè quello che si sta costruendo o su cui è stato chiamato il metodo.

- `this.nome = nome;` distingue l'attributo `this.nome` dal parametro `nome`, che lo nasconde (*shadowing*).  
- `this(...)` chiama un altro costruttore della stessa classe, per non ripetere il codice. In Java 21 deve essere la **prima istruzione** del costruttore.  

### Il costruttore predefinito

Se in una classe **non è scritto nessun costruttore**, il compilatore ne aggiunge uno senza parametri: per questo `new Libro()` funzionava.

Appena si scrive un costruttore, quello predefinito non viene più aggiunto. Nella classe `Studente` l'istruzione `new Studente()` non compila.

### Controllare i dati

Un costruttore è il posto giusto per rifiutare dati non validi, in modo che non possano esistere oggetti in uno stato impossibile.

```text
Studente(String nome, int eta) {
    if (nome == null || nome.isBlank()) {
        throw new IllegalArgumentException("nome mancante");
    }
    if (eta < 0) {
        throw new IllegalArgumentException("età negativa");
    }
    this.nome = nome;
    this.eta = eta;
}
```

## 4. Metodi di istanza

Un metodo di istanza lavora sullo stato dell'oggetto su cui è chiamato. Può **leggerlo** o **modificarlo**.

```java
// File: Contatore.java
public class Contatore {
    int valore;

    void incrementa() {
        valore++;
    }

    void azzera() {
        valore = 0;
    }

    boolean isZero() {
        return valore == 0;
    }
}
```

```java
// File: ProvaContatore.java
public class ProvaContatore {
    public static void main(String[] args) {
        Contatore a = new Contatore();
        Contatore b = new Contatore();

        a.incrementa();
        a.incrementa();
        b.incrementa();

        System.out.println(a.valore);    // 2
        System.out.println(b.valore);    // 1
        a.azzera();
        System.out.println(a.isZero());  // true
        System.out.println(b.isZero());  // false
    }
}
```

Ogni oggetto ha la propria copia degli attributi: modificare `a` non cambia `b`.

Un buon progetto mette il comportamento **vicino ai dati**. Invece di leggere base e altezza di un rettangolo e calcolare l'area fuori dalla classe, si scrive nella classe il metodo `area()`.

Un valore che si può calcolare dagli altri attributi (l'area, l'età media, il totale) di solito non va memorizzato: si calcola con un metodo, così non può diventare incoerente.

## 5. Riferimenti

Una variabile di tipo classe **non contiene l'oggetto**: contiene un **riferimento** all'oggetto. Gli oggetti si trovano in un'area di memoria chiamata **heap**.

```text
Contatore a = new Contatore();   // crea un oggetto e salva il riferimento in a
Contatore b = a;                 // copia il riferimento: l'oggetto è uno solo
b.incrementa();                  // visibile anche tramite a
```

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    a["variabile a"] --> O["oggetto Contatore<br>valore = 1"]
    b["variabile b"] --> O
```

### `null`

`null` significa che il riferimento non indica alcun oggetto. Usare un attributo o un metodo tramite un riferimento `null` genera `NullPointerException`.

```text
Studente s = null;
s.descrivi();                    // NullPointerException

if (s != null) {                 // controllo
    System.out.println(s.descrivi());
}
```

### `==` e `equals`

Tra riferimenti, `==` restituisce `true` solo se indicano **lo stesso oggetto**. Due oggetti distinti con lo stesso stato risultano diversi.

Per confrontare il contenuto si usa il metodo `equals`. In una classe scritta da noi `equals` si comporta come `==` finché non viene ridefinito: come farlo correttamente è l'argomento della lezione 009.

```java
// File: Identita.java
public class Identita {
    static class Punto {
        int x;
        int y;

        Punto(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) {
        Punto p = new Punto(1, 2);
        Punto q = new Punto(1, 2);
        Punto r = p;

        System.out.println(p == q);                  // false
        System.out.println(p == r);                  // true
        System.out.println(p.x == q.x && p.y == q.y); // true: confronto dello stato
    }
}
```

La classe `Punto` è qui **annidata** dentro `Identita` solo per tenere l'esempio in un file. Di norma ogni classe pubblica sta nel proprio file.

### Passare oggetti ai metodi

Vale la regola della lezione 003: si passa una **copia del riferimento**.

```java
// File: PassaggioOggetti.java
public class PassaggioOggetti {

    static class Conto {
        int saldo;
    }

    static void accredita(Conto c) {
        c.saldo += 100;              // modifica l'oggetto del chiamante
    }

    static void rimpiazza(Conto c) {
        c = new Conto();             // cambia solo la variabile locale
        c.saldo = 5000;
    }

    public static void main(String[] args) {
        Conto mio = new Conto();
        accredita(mio);
        System.out.println(mio.saldo);   // 100
        rimpiazza(mio);
        System.out.println(mio.saldo);   // 100
    }
}
```

### Memoria non più usata

Quando un oggetto non è più raggiungibile da alcun riferimento utilizzabile, il **garbage collector** della JVM può liberare la sua memoria. Il programmatore non deve distruggere gli oggetti, e non può prevedere quando la memoria sarà liberata.

## 6. Stampare un oggetto: `toString`

Stampando un oggetto si ottiene un testo poco utile, come `Studente@5ca881b5`. Per scegliere il testo si definisce il metodo `toString`.

```java
// File: Prodotto.java
public class Prodotto {
    String nome;
    double prezzo;
    int quantita;

    Prodotto(String nome, double prezzo, int quantita) {
        this.nome = nome;
        this.prezzo = prezzo;
        this.quantita = quantita;
    }

    double totale() {
        return prezzo * quantita;
    }

    @Override
    public String toString() {
        return nome + " x" + quantita + " = " + totale();
    }

    public static void main(String[] args) {
        Prodotto p = new Prodotto("Quaderno", 1.5, 4);
        System.out.println(p);       // Quaderno x4 = 6.0
    }
}
```

`println` chiama automaticamente `toString`. Il metodo deve essere `public`. L'annotazione `@Override` chiede al compilatore di verificare che si stia ridefinendo un metodo esistente: se il nome è scritto male, la compilazione fallisce. Il significato di ridefinizione si studia con l'ereditarietà (lezione 006).

## 7. Oggetti che collaborano

Un attributo può essere un riferimento a un oggetto di un'altra classe, oppure un array di oggetti. Questa relazione si chiama **associazione**; quando esprime l'idea che un oggetto *ha* altri oggetti come parti si parla di **composizione** o **aggregazione**.

```java
// File: Alunno.java
public class Alunno {
    String nome;
    double media;

    Alunno(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }

    boolean isPromosso() {
        return media >= 6;
    }

    @Override
    public String toString() {
        return nome + " (" + media + ")";
    }
}
```

```java
// File: Registro.java
public class Registro {
    Alunno[] alunni;
    int quanti;

    Registro(int capienza) {
        alunni = new Alunno[capienza];   // array di riferimenti, tutti null
    }

    boolean aggiungi(Alunno a) {
        if (a == null || quanti == alunni.length) {
            return false;
        }
        alunni[quanti] = a;
        quanti++;
        return true;
    }

    int contaPromossi() {
        int totale = 0;
        for (int i = 0; i < quanti; i++) {     // solo le posizioni occupate
            if (alunni[i].isPromosso()) {
                totale++;
            }
        }
        return totale;
    }

    Alunno migliore() {
        if (quanti == 0) {
            return null;
        }
        Alunno best = alunni[0];
        for (int i = 1; i < quanti; i++) {
            if (alunni[i].media > best.media) {
                best = alunni[i];
            }
        }
        return best;
    }
}
```

```java
// File: ProvaRegistro.java
public class ProvaRegistro {
    public static void main(String[] args) {
        Registro registro = new Registro(30);
        registro.aggiungi(new Alunno("Anna", 7.5));
        registro.aggiungi(new Alunno("Luca", 5.2));
        registro.aggiungi(new Alunno("Sara", 8.1));

        System.out.println("Promossi: " + registro.contaPromossi());
        System.out.println("Migliore: " + registro.migliore());
    }
}
```

`new Alunno[30]` **non crea 30 alunni**: crea 30 posti per riferimenti, inizialmente `null`.

## 8. Progettare una classe

Un procedimento semplice:

1. individuare nel testo del problema le **entità** (spesso sono nomi: libro, studente, prestito);  
2. per ognuna elencare i **dati** necessari;  
3. elencare le **operazioni** (spesso sono verbi: prestare, restituire, calcolare);  
4. stabilire quali stati **non sono ammessi** e come impedirli;  
5. scrivere i costruttori, poi i metodi, e provarli con un `main`.  

Per descrivere una classe si usa spesso il **diagramma delle classi UML**.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    class Alunno {
        String nome
        double media
        isPromosso() boolean
        toString() String
    }
    class Registro {
        int quanti
        aggiungi(Alunno a) boolean
        contaPromossi() int
        migliore() Alunno
    }
    Registro o-- Alunno : contiene
```

Una classe dovrebbe avere **un solo compito chiaro**. Il `main` e l'interazione con l'utente conviene tenerli in una classe diversa da quelle che rappresentano i dati.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| `void` davanti al costruttore | diventa un normale metodo e gli attributi non vengono inizializzati | togliere `void` |
| `nome = nome;` nel costruttore | l'attributo resta `null` | scrivere `this.nome = nome;` |
| `new Studente()` dopo aver scritto un costruttore con parametri | errore di compilazione | passare gli argomenti o aggiungere il costruttore voluto |
| usare un elemento di un array di oggetti mai assegnato | `NullPointerException` | creare gli oggetti, o scorrere solo le posizioni occupate |
| chiamare un metodo di istanza dal `main` senza oggetto | `non-static method ... cannot be referenced from a static context` | creare un oggetto e chiamare il metodo su di esso |
| confrontare oggetti con `==` per sapere se hanno gli stessi dati | restituisce `false` per oggetti distinti | confrontare lo stato, o ridefinire `equals` (lezione 009) |
| credere che `b = a` copi l'oggetto | le modifiche tramite `b` si vedono anche tramite `a` | creare un nuovo oggetto con gli stessi dati |
| ripetere il tipo davanti a un attributo nel costruttore (`String nome = n;`) | si crea una variabile locale e l'attributo non cambia | assegnare senza ripetere il tipo |

## Domande di verifica

1. Qual è la differenza tra classe e oggetto?  
2. Quando il compilatore aggiunge il costruttore predefinito?  
3. A che cosa servono `this.attributo` e `this(...)`?  
4. Quanti oggetti `Alunno` crea l'istruzione `Alunno[] v = new Alunno[10];`?  
5. Dopo `Contatore a = new Contatore(); Contatore b = a;` quanti oggetti esistono?  
6. Che cosa significa `null`?  
7. Perché il metodo `rimpiazza` dell'esempio non modifica il conto del chiamante?  
8. Che differenza c'è tra un attributo e una variabile locale per quanto riguarda il valore iniziale?  

## Esercizi

Le soluzioni sono in `004_classi_oggetti_riferimenti_soluzioni.md`.

### Base

- **E004.1** Definire la classe `Persona` con nome ed età, un costruttore e `toString`. Creare due oggetti e stamparli.  
- **E004.2** Definire `Rettangolo` con base e altezza, un costruttore e i metodi `area` e `perimetro`. Il costruttore rifiuta misure non positive.  
- **E004.3** Aggiungere a `Rettangolo` un secondo costruttore, con un solo parametro, che crea un quadrato usando `this(...)`.  

### Intermedio

- **E004.4** Definire `Lampadina` con gli stati accesa, spenta e rotta, il metodo `click` e il numero massimo di accensioni, superato il quale la lampadina si rompe.  
- **E004.5** Definire `Punto` con coordinate `x` e `y`, il metodo `distanzaDa(Punto altro)` e il metodo `spostato(double dx, double dy)` che restituisce un **nuovo** punto. Per la radice quadrata si usa `Math.sqrt`.  
- **E004.6** Definire `Prodotto` (nome, prezzo, quantità) e `Carrello`, che contiene un array di prodotti e calcola il totale. Il carrello ha una capienza massima.  
- **E004.7** Senza eseguirlo, prevedere che cosa stampa il codice seguente, poi verificare.  

```java
// File: Previsione.java
public class Previsione {
    static class Scatola {
        int n;
    }

    static void cambia(Scatola s, Scatola t) {
        s.n = 10;
        s = t;
        s.n = 20;
    }

    public static void main(String[] args) {
        Scatola a = new Scatola();
        Scatola b = new Scatola();
        cambia(a, b);
        System.out.println(a.n + " " + b.n);
    }
}
```

### Avanzato

- **E004.8** Definire `Libro` (titolo, autore, disponibile) e `Biblioteca`. La biblioteca permette di aggiungere libri, cercarne uno per titolo senza distinguere maiuscole e minuscole, prestarlo (solo se disponibile) e restituirlo. I metodi segnalano con un `boolean` se l'operazione è riuscita.  
- **E004.9** Trasformare l'esercizio E003.12 in una classe `ElencoVoti`, con array e contatore come attributi. Confrontare le due soluzioni.  
