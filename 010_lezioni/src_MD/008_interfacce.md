# 008 - Interfacce

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- spiegare che cos'è un'interfaccia e che cos'è un contratto;  
- definire e implementare interfacce;  
- usare un'interfaccia come tipo;  
- far implementare più interfacce alla stessa classe;  
- usare i metodi `default` e `static`;  
- rendere ordinabili degli oggetti con `Comparable` e `Comparator`;  
- scegliere tra interfaccia, classe astratta e classe concreta.  

## Prerequisiti

- Lezioni 006 e 007.  

## 1. Concetti

- **Classe**: modello da cui si creano oggetti. Definisce lo stato (attributi) e il comportamento (metodi con il loro codice). Risponde alla domanda "che cosa è questo oggetto e come funziona".  
- **Interfaccia**: tipo riferimento che dichiara un insieme di operazioni, di norma senza implementarle. Non ha attributi di istanza e non si può istanziare. Risponde alla domanda "che cosa sa fare un oggetto", senza dire come.  
- **Contratto**: una classe che dichiara `implements NomeInterfaccia` si impegna a fornire il codice di tutti i metodi astratti dell'interfaccia (a meno che la classe sia astratta). Il compilatore verifica che il contratto sia rispettato.  

Documentazione: Interfaces: <https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html>.

### Differenza concettuale tra interfaccia e classe

Una classe descrive un'entità concreta, con i suoi dati e il codice che li manipola. Un'interfaccia descrive una **capacità** o un **ruolo**, separando il "che cosa" dal "come".

"Essere ridimensionabile" è una capacità che possono avere oggetti molto diversi: un cerchio, un'immagine, una finestra. Non ha senso farli derivare da una superclasse comune, perché non condividono né dati né codice. Ha senso invece che tutti dichiarino di saper eseguire l'operazione `scala(fattore)`.

| Aspetto | Classe | Interfaccia |
|---|---|---|
| descrive | che cosa è un oggetto e come funziona | che cosa sa fare un oggetto |
| attributi di istanza | sì | no (solo costanti `public static final`) |
| codice nei metodi | sì | solo nei metodi `default`, `static` e `private` |
| si istanzia con `new` | sì, se non è `abstract` | no |
| ereditarietà | `extends` di una sola classe | una classe può fare `implements` di più interfacce |
| visibilità dei metodi | qualunque | `public` se non indicato diversamente (sono ammessi metodi `private` di servizio) |
| relazione espressa | "è un" | "sa fare" |

Una classe estende al massimo una superclasse, ma può implementare più interfacce.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
classDiagram
    direction TB
    class Forma {
        <<interface>>
        +area() double
        +perimetro() double
        +descrizione() String
    }
    class Ridimensionabile {
        <<interface>>
        +scala(double fattore) void
    }
    class Rettangolo {
        -double base
        -double altezza
    }
    class Cerchio {
        -double raggio
    }
    class Immagine {
        -int larghezzaPx
        -int altezzaPx
    }
    Forma <|.. Rettangolo
    Forma <|.. Cerchio
    Ridimensionabile <|.. Rettangolo
    Ridimensionabile <|.. Cerchio
    Ridimensionabile <|.. Immagine
```

In UML la freccia tratteggiata con il triangolo vuoto indica la realizzazione di un'interfaccia; `<<interface>>` è l'etichetta che identifica un'interfaccia.

### Perché servono

- **Polimorfismo senza ereditarietà tra classi**: un metodo che riceve un parametro di tipo `Forma` funziona con qualunque classe che implementi `Forma`, anche scritta in futuro.  
- **Disaccoppiamento**: chi usa un oggetto dipende solo dal contratto e non dalla classe concreta; l'implementazione si può sostituire senza modificare il codice che la usa.  
- **Più tipi per la stessa classe**: Java non permette di estendere più classi, ma una classe può implementare più interfacce e quindi appartenere a più tipi.  
- **Lavoro in gruppo e librerie**: più persone concordano l'interfaccia e sviluppano in parallelo: una scrive le implementazioni, un'altra il codice che le usa.  

### Esempi nella libreria Java

- `Comparable<T>`: oggetti confrontabili, quindi ordinabili con `Arrays.sort` e `Collections.sort`;  
- `List<E>`: implementata da `ArrayList` e `LinkedList`; si scrive `List<String> l = new ArrayList<>();` e si cambia implementazione modificando un solo punto (lezione 012);  
- `Runnable`: un compito che può essere eseguito, per esempio da un thread;  
- i *listener* delle interfacce grafiche (per esempio `ActionListener` in Swing): la libreria chiama il metodo dell'interfaccia quando avviene un evento.  

## 2. Definire e implementare un'interfaccia

In Java ogni tipo `public` di primo livello va in un file con lo stesso nome. In questa lezione si costruisce un progetto in più passi.

```text
public interface Forma {
    double area();
    double perimetro();
}
```

I metodi non hanno corpo e terminano con `;`. Sono implicitamente `public` e `abstract`.

Una classe dichiara di rispettare il contratto con `implements`:

```text
public class Rettangolo implements Forma {

    private double base;
    private double altezza;

    // costruttore

    @Override
    public double area() {
        return base * altezza;
    }

    @Override
    public double perimetro() {
        return 2 * (base + altezza);
    }
}
```

- L'interfaccia non contiene attributi di istanza: base e altezza sono lo stato della classe.  
- Nella classe i metodi dell'interfaccia vanno dichiarati `public`: senza il modificatore la visibilità si ridurrebbe e il compilatore segnalerebbe un errore.  

### Verifiche con il compilatore

Dopo avere copiato i file completi della sezione 6, fare queste due prove e leggere i messaggi.

1. Nel `main` scrivere `Forma f = new Forma();`. Errore atteso: `Forma is abstract; cannot be instantiated`. Un'interfaccia non si istanzia.  
2. In `Rettangolo` commentare il metodo `perimetro()`. Errore atteso: `Rettangolo is not abstract and does not override abstract method perimetro() in Forma`. Il contratto non è rispettato.  

Ripristinare il codice dopo le prove.

## 3. L'interfaccia come tipo

Una variabile, un parametro, un valore restituito o un elemento di array possono avere come tipo un'interfaccia. Possono riferire qualunque oggetto di una classe che la implementa.

```text
static double areaTotale(Forma[] forme) {
    double totale = 0;
    for (Forma f : forme) {
        totale += f.area();
    }
    return totale;
}
```

- `areaTotale` non conosce `Rettangolo` né `Cerchio`: dipende solo da `Forma`;  
- la chiamata `f.area()` esegue il metodo della classe effettiva dell'oggetto (binding dinamico);  
- aggiungendo `Quadrato implements Forma`, `areaTotale` funziona senza modifiche.  

Regola di progetto: **programmare verso l'interfaccia**, cioè usare come tipo di variabili e parametri il tipo più generale che offre le operazioni necessarie.

## 4. Metodi `default`, `static` e costanti

### `default`

Un'interfaccia può contenere metodi con corpo, marcati `default`. Le classi li ereditano e possono ridefinirli. Servono a:

- offrire un comportamento comune costruito sui metodi astratti;  
- aggiungere un metodo a un'interfaccia esistente senza obbligare a modificare le classi che la implementano.  

```text
default String descrizione() {
    return String.format("%s: area = %.2f, perimetro = %.2f",
            getClass().getSimpleName(), area(), perimetro());
}
```

`descrizione()` usa `area()` e `perimetro()`, che l'interfaccia dichiara senza implementare: funziona perché ogni oggetto concreto possiede certamente quei metodi.

Se una classe implementa due interfacce che offrono un metodo `default` con la stessa firma, il compilatore la obbliga a ridefinirlo. Dentro il metodo si può scegliere una versione con `NomeInterfaccia.super.metodo()`.

Documentazione: Default Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/defaultmethods.html>.

### `static` e costanti

```java
// File: Misurabile.java
public interface Misurabile {
    int SOGLIA = 100;                     // implicitamente public static final

    int misura();

    default boolean isGrande() {
        return misura() > SOGLIA;
    }

    static int totale(Misurabile[] elementi) {
        int somma = 0;
        for (Misurabile m : elementi) {
            somma += m.misura();
        }
        return somma;
    }
}
```

```java
// File: ProvaMisurabile.java
public class ProvaMisurabile {
    static class Testo implements Misurabile {
        private final String valore;

        Testo(String valore) {
            this.valore = valore;
        }

        @Override
        public int misura() {
            return valore.length();
        }
    }

    public static void main(String[] args) {
        Misurabile[] elementi = {new Testo("ciao"), new Testo("Java")};
        System.out.println(Misurabile.totale(elementi));   // 8
        System.out.println(elementi[0].isGrande());        // false
    }
}
```

Un metodo `static` di un'interfaccia si chiama con il nome dell'interfaccia.

## 5. Più interfacce

```text
public interface Ridimensionabile {
    void scala(double fattore);
}

public class Cerchio implements Forma, Ridimensionabile { ... }
```

Una classe può anche estendere una classe e implementare delle interfacce: `class C extends B implements I, J`.

Un `Cerchio` e un'`Immagine` non hanno nulla in comune come dati. L'interfaccia `Ridimensionabile` permette comunque di trattarli allo stesso modo per l'unica cosa che condividono: la capacità di essere scalati.

Lo stesso oggetto può essere riferito come `Cerchio`, come `Forma` o come `Ridimensionabile`. Il tipo della variabile decide quali metodi si possono chiamare:

```text
Cerchio c = new Cerchio(1);
Forma f = c;              // vede area(), perimetro(), descrizione()
Ridimensionabile r = c;   // vede scala()
r.scala(3);               // modifica lo stesso oggetto
System.out.println(f.area());
```

## 6. `Comparable`: ordinare gli oggetti

`Arrays.sort(array)` ordina un array di oggetti se gli elementi sono confrontabili tramite l'interfaccia `java.lang.Comparable<T>`, che dichiara un solo metodo:

```text
int compareTo(T altro);
```

Il risultato deve essere:

- **negativo** se `this` precede `altro`;  
- **zero** se sono equivalenti per l'ordinamento;  
- **positivo** se `this` segue `altro`.  

La scrittura `<T>` indica il tipo degli oggetti con cui ci si confronta; i tipi generici si studiano nella lezione 011.

`Arrays.sort` non conosce le forme: conosce soltanto il contratto `Comparable`. È il meccanismo visto nella sezione 3, applicato a codice scritto da altri (la libreria standard).

Un'interfaccia può **estendere** un'altra interfaccia con `extends`. Nella versione finale, `Forma` estende `Comparable<Forma>` e fornisce un confronto per area come metodo `default`: tutte le forme diventano ordinabili senza modificare le classi.

### Il progetto completo

```java
// File: Forma.java
public interface Forma extends Comparable<Forma> {

    double area();

    double perimetro();

    default String descrizione() {
        return String.format("%s: area = %.2f, perimetro = %.2f",
                getClass().getSimpleName(), area(), perimetro());
    }

    @Override
    default int compareTo(Forma altra) {
        return Double.compare(this.area(), altra.area());
    }
}
```

```java
// File: Ridimensionabile.java
public interface Ridimensionabile {
    void scala(double fattore);
}
```

```java
// File: Rettangolo.java
public class Rettangolo implements Forma, Ridimensionabile {

    private double base;
    private double altezza;

    public Rettangolo(double base, double altezza) {
        this.base = base;
        this.altezza = altezza;
    }

    @Override
    public double area() {
        return base * altezza;
    }

    @Override
    public double perimetro() {
        return 2 * (base + altezza);
    }

    @Override
    public void scala(double fattore) {
        base = base * fattore;
        altezza = altezza * fattore;
    }
}
```

```java
// File: Cerchio.java
public class Cerchio implements Forma, Ridimensionabile {

    private double raggio;

    public Cerchio(double raggio) {
        this.raggio = raggio;
    }

    @Override
    public double area() {
        return Math.PI * raggio * raggio;
    }

    @Override
    public double perimetro() {
        return 2 * Math.PI * raggio;
    }

    @Override
    public void scala(double fattore) {
        raggio = raggio * fattore;
    }
}
```

`Immagine` non è una forma geometrica, ma è ridimensionabile:

```java
// File: Immagine.java
public class Immagine implements Ridimensionabile {

    private int larghezzaPx;
    private int altezzaPx;

    public Immagine(int larghezzaPx, int altezzaPx) {
        this.larghezzaPx = larghezzaPx;
        this.altezzaPx = altezzaPx;
    }

    @Override
    public void scala(double fattore) {
        larghezzaPx = (int) Math.round(larghezzaPx * fattore);
        altezzaPx = (int) Math.round(altezzaPx * fattore);
    }

    @Override
    public String toString() {
        return "Immagine " + larghezzaPx + "x" + altezzaPx + " px";
    }
}
```

```java
// File: Main.java
import java.util.Arrays;

public class Main {

    static double areaTotale(Forma[] forme) {
        double totale = 0;
        for (Forma f : forme) {
            totale += f.area();
        }
        return totale;
    }

    static void raddoppiaTutti(Ridimensionabile[] oggetti) {
        for (Ridimensionabile r : oggetti) {
            r.scala(2);
        }
    }

    public static void main(String[] args) {
        Forma[] forme = {
            new Rettangolo(4, 5),
            new Cerchio(1),
            new Rettangolo(1, 2)
        };

        System.out.println("--- Forme ---");
        for (Forma f : forme) {
            System.out.println(f.descrizione());
        }
        System.out.printf("Area totale: %.2f%n", areaTotale(forme));

        System.out.println("--- Ordinate per area ---");
        Arrays.sort(forme);
        for (Forma f : forme) {
            System.out.println(f.descrizione());
        }

        System.out.println("--- Raddoppio ---");
        Cerchio c = new Cerchio(1);
        Immagine img = new Immagine(800, 600);
        Ridimensionabile[] daScalare = {c, img};
        raddoppiaTutti(daScalare);
        System.out.println(c.descrizione());
        System.out.println(img);
    }
}
```

Output con impostazioni locali italiane (con impostazioni inglesi compare il punto al posto della virgola, perché `String.format` e `printf` usano le impostazioni locali):

```text
--- Forme ---
Rettangolo: area = 20,00, perimetro = 18,00
Cerchio: area = 3,14, perimetro = 6,28
Rettangolo: area = 2,00, perimetro = 6,00
Area totale: 25,14
--- Ordinate per area ---
Rettangolo: area = 2,00, perimetro = 6,00
Cerchio: area = 3,14, perimetro = 6,28
Rettangolo: area = 20,00, perimetro = 18,00
--- Raddoppio ---
Cerchio: area = 12,57, perimetro = 12,57
Immagine 1600x1200 px
```

Per confrontare numeri usare `Integer.compare` e `Double.compare`. La scrittura `return a - b;` è sbagliata quando la sottrazione va in overflow.

## 7. `Comparator`: altri criteri di ordinamento

`Comparable` definisce **un solo** ordine, detto *ordine naturale*, scritto dentro il tipo. L'interfaccia `java.util.Comparator<T>` descrive un criterio **esterno**, con il metodo `int compare(T a, T b)`. Si possono avere molti comparatori per gli stessi oggetti, senza modificare la loro classe.

```java
// File: Ordinamenti.java
import java.util.Arrays;
import java.util.Comparator;

public class Ordinamenti {
    static class Alunno {
        final String nome;
        final double media;

        Alunno(String nome, double media) {
            this.nome = nome;
            this.media = media;
        }

        @Override
        public String toString() {
            return nome + " " + media;
        }
    }

    static class PerNome implements Comparator<Alunno> {
        @Override
        public int compare(Alunno a, Alunno b) {
            return a.nome.compareTo(b.nome);
        }
    }

    public static void main(String[] args) {
        Alunno[] classe = {
            new Alunno("Sara", 8.1), new Alunno("Anna", 7.5), new Alunno("Luca", 5.2)
        };

        Arrays.sort(classe, new PerNome());
        System.out.println(Arrays.toString(classe));

        // stessa idea con una espressione lambda (lezione 018)
        Arrays.sort(classe, (a, b) -> Double.compare(a.media, b.media));
        System.out.println(Arrays.toString(classe));
    }
}
```

Un'interfaccia con **un solo metodo astratto** si chiama **interfaccia funzionale** e si può implementare con un'espressione lambda.

## 8. Interfaccia, classe astratta o classe concreta?

La classe astratta è una via intermedia: non si istanzia, può avere metodi astratti, ma anche attributi di istanza, costruttori e codice condiviso. Criterio pratico:

- **classe astratta**: quando più classi strettamente imparentate condividono dati e codice (per esempio `Veicolo`, con targa e velocità comuni ad `Auto` e `Moto`);  
- **interfaccia**: quando si vuole descrivere un comportamento che possono avere classi non imparentate, oppure quando una classe deve appartenere a più tipi.  

Le due soluzioni si combinano spesso: nella libreria standard `HashMap` estende la classe astratta `AbstractMap` e implementa le interfacce `Map`, `Cloneable` e `Serializable`.

Documentazione: Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>, sezione "Abstract Classes Compared to Interfaces".

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| metodo implementato senza `public` | `attempting to assign weaker access privileges` | aggiungere `public` |
| manca un metodo dell'interfaccia | `is not abstract and does not override abstract method` | implementarlo |
| `new` su un'interfaccia | `is abstract; cannot be instantiated` | istanziare una classe che la implementa |
| `extends` al posto di `implements` (o il contrario) | errore di compilazione | classe con interfaccia: `implements`; interfaccia con interfaccia: `extends` |
| provare a modificare una costante dell'interfaccia | errore di compilazione | usare un attributo in una classe |
| `compareTo` con sottrazione | ordine errato in caso di overflow | usare `Integer.compare`, `Double.compare` |
| `Arrays.sort` su oggetti non confrontabili | `ClassCastException` in esecuzione | implementare `Comparable` o passare un `Comparator` |
| chiamare con il riferimento di un'interfaccia un metodo che non ne fa parte | `cannot find symbol` | usare un tipo che dichiara il metodo |

## Domande di verifica

1. Perché `new Forma()` non compila?  
2. Che cosa succede se una classe dichiara `implements Forma` ma non implementa `perimetro()`?  
3. Perché per `Cerchio` e `Immagine` un'interfaccia è preferibile a una superclasse comune?  
4. Una variabile di tipo `Ridimensionabile` che riferisce un `Cerchio` permette di chiamare `area()`? Perché?  
5. Quali due problemi risolvono i metodi `default`?  
6. Quale contratto deve rispettare una classe perché i suoi oggetti si possano ordinare con `Arrays.sort` senza altri argomenti?  
7. Qual è la differenza tra `Comparable` e `Comparator`?  
8. Quando conviene una classe astratta invece di un'interfaccia?  

## Esercizi

Le soluzioni sono in `008_interfacce_soluzioni.md`.

### Base

- **E008.1** Scrivere `Quadrato implements Forma, Ridimensionabile`, aggiungerlo all'array `forme` e verificare che `areaTotale` e l'ordinamento funzionino senza altre modifiche.  
- **E008.2** Scrivere `Triangolo implements Forma` con i tre lati come attributi; calcolare l'area con la formula di Erone. Rifiutare lati che non formano un triangolo.  
- **E008.3** Ridefinire `descrizione()` in `Cerchio` in modo che riporti anche il raggio e osservare quale versione viene eseguita.  

### Intermedio

- **E008.4** Definire l'interfaccia `Pagabile` con il metodo `double importo()`. Implementarla in due classi non imparentate, `Fattura` e `Stipendio`, e scrivere `static double totale(Pagabile[] voci)`.  
- **E008.5** Rendere `Libro` ordinabile per titolo con `Comparable<Libro>`.  
- **E008.6** Ordinare le forme per perimetro invece che per area, senza modificare `Forma`, usando `Arrays.sort(forme, (a, b) -> Double.compare(a.perimetro(), b.perimetro()));` e spiegare perché funziona.  

### Avanzato

- **E008.7** Ordinare gli alunni per media decrescente e, a parità di media, per nome. Scrivere il `Comparator` come classe.  
- **E008.8** Definire l'interfaccia `Notificatore` con `void invia(String messaggio)` e due implementazioni che simulano e-mail e SMS. Scrivere la classe `Registro` che riceve un `Notificatore` nel costruttore e lo usa quando viene inserita un'insufficienza. Spiegare quale vantaggio si ha per provare `Registro`.  

## Riferimenti

- Oracle, The Java Tutorials, Lesson: Interfaces and Inheritance: <https://docs.oracle.com/javase/tutorial/java/IandI/>  
- Oracle, The Java Tutorials, Interfaces: <https://docs.oracle.com/javase/tutorial/java/IandI/createinterface.html>  
- Oracle, The Java Tutorials, Default Methods: <https://docs.oracle.com/javase/tutorial/java/IandI/defaultmethods.html>  
- Oracle, The Java Tutorials, Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>  

I tutorial Oracle sono scritti per JDK 8. Sulle interfacce, dalle versioni successive vanno aggiunti i metodi `private` (Java 9).
