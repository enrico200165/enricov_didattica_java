# 007 - Polimorfismo e classi astratte

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- distinguere tipo statico e tipo dinamico;  
- prevedere quale metodo viene eseguito (binding dinamico);  
- usare upcasting, downcasting e `instanceof`;  
- scrivere codice che funziona con tutta una gerarchia;  
- progettare e usare classi e metodi astratti.  

## Prerequisiti

- Lezione 006.  

## 1. Tipo statico e tipo dinamico

```text
Animale a = new Cane();
```

- **Tipo statico** (o dichiarato): `Animale`. È il tipo scritto nel codice, noto al compilatore, e non cambia.  
- **Tipo dinamico**: `Cane`. È la classe dell'oggetto riferito durante l'esecuzione. La stessa variabile può riferire in momenti diversi oggetti di classi diverse.  

Un oggetto non cambia mai classe.

```mermaid
%%{init: {'theme':'base','themeVariables':{'background':'#ffffff','primaryColor':'#1e3a8a','primaryTextColor':'#ffffff','primaryBorderColor':'#0f172a','lineColor':'#111827','textColor':'#111827','edgeLabelBackground':'#ffffff','clusterBkg':'#ffffff','clusterBorder':'#ffffff','fontFamily':'Verdana, Arial, sans-serif','fontSize':'18px'}}}%%
flowchart LR
    V["variabile a<br>tipo statico: Animale"] --> O["oggetto<br>tipo dinamico: Cane"]
```

Le due regole fondamentali:

1. il **tipo statico** stabilisce **che cosa si può chiedere**, cioè quali metodi e attributi si possono usare;  
2. il **tipo dinamico** stabilisce **quale codice risponde** quando si chiama un metodo di istanza ridefinito.  

```java
// File: DueTipi.java
public class DueTipi {
    static class Animale {
        String verso() {
            return "...";
        }
    }

    static class Cane extends Animale {
        @Override
        String verso() {
            return "Bau";
        }

        String scodinzola() {
            return "scodinzolo";
        }
    }

    public static void main(String[] args) {
        Animale a = new Cane();
        System.out.println(a.verso());                       // Bau
        System.out.println(a.getClass().getSimpleName());    // Cane

        // a.scodinzola();      // non compila: Animale non ha scodinzola()

        if (a instanceof Cane c) {
            System.out.println(c.scodinzola());              // scodinzolo
        }
    }
}
```

## 2. Polimorfismo

**Polimorfismo** significa "molte forme": la stessa chiamata produce comportamenti diversi secondo la classe dell'oggetto.

La JVM sceglie il metodo in esecuzione, partendo dalla classe dinamica dell'oggetto e risalendo la gerarchia fino alla prima implementazione trovata. Questo meccanismo si chiama **binding dinamico** o *dynamic dispatch*.

```java
// File: Zoo.java
public class Zoo {
    static class Animale {
        private final String nome;

        Animale(String nome) {
            this.nome = nome;
        }

        String verso() {
            return "...";
        }

        String presentati() {
            return nome + " fa " + verso();     // chiama la versione dell'oggetto reale
        }
    }

    static class Cane extends Animale {
        Cane(String nome) {
            super(nome);
        }

        @Override
        String verso() {
            return "Bau";
        }
    }

    static class Gatto extends Animale {
        Gatto(String nome) {
            super(nome);
        }

        @Override
        String verso() {
            return "Miao";
        }
    }

    static class Pesce extends Animale {
        Pesce(String nome) {
            super(nome);
        }
    }

    static void coro(Animale[] animali) {
        for (Animale a : animali) {
            System.out.println(a.presentati());
        }
    }

    public static void main(String[] args) {
        coro(new Animale[] {new Cane("Fido"), new Gatto("Micia"), new Pesce("Nemo")});
    }
}
```

Output:

```text
Fido fa Bau
Micia fa Miao
Nemo fa ...
```

- `coro` conosce solo `Animale`.  
- `presentati`, scritto in `Animale`, chiama `verso()` e ottiene la versione dell'oggetto reale.  
- `Pesce` non ridefinisce `verso` e usa quella ereditata.  

### Perché è utile: codice aperto alle estensioni

Per aggiungere una `Mucca` si scrive **una nuova classe**. `coro` e `presentati` non cambiano.

La soluzione senza polimorfismo controlla il tipo:

```text
if (a instanceof Cane) { ... "Bau" ... }
else if (a instanceof Gatto) { ... "Miao" ... }
else if ...
```

Ogni nuovo animale obbliga a cercare e modificare tutte queste catene, e se ne viene dimenticata una il compilatore non lo segnala. Regola pratica: **se un comportamento dipende dalla classe dell'oggetto, metterlo in un metodo ridefinito nelle sottoclassi**.

Questo è il principio **aperto/chiuso**: il codice è aperto alle estensioni e chiuso alle modifiche.

## 3. Upcasting e downcasting

| Operazione | Direzione | Scrittura | Controllo |
|---|---|---|---|
| **upcasting** | da sottoclasse a superclasse | implicita: `Animale a = cane;` | sempre valido |
| **downcasting** | da superclasse a sottoclasse | esplicita: `Cane c = (Cane) a;` | in esecuzione |

Il cast **non trasforma l'oggetto**: cambia solo il tipo con cui il codice lo guarda.

Se l'oggetto non è compatibile, il downcast genera `ClassCastException`:

```text
Animale a = new Gatto("Micia");
Cane c = (Cane) a;            // compila, ma genera ClassCastException
```

Se i tipi non hanno nessuna relazione di ereditarietà, per esempio un cast da `Gatto` a `Cane`, è il compilatore a rifiutare.

### `instanceof`

`a instanceof Cane` è `true` se l'oggetto riferito è un `Cane` **o un'istanza di una sua sottoclasse**. Con `null` è sempre `false`.

La forma con **pattern** controlla il tipo e dichiara una variabile già convertita:

```text
if (a instanceof Cane c) {
    c.scodinzola();
}
```

Per sapere se la classe è **esattamente** quella si usa `a.getClass() == Cane.class`.

Il downcast serve quando è necessario un metodo che ha senso solo in una sottoclasse. Se compaiono molti `instanceof`, conviene controllare se il comportamento andrebbe spostato in un metodo ridefinito.

## 4. Che cosa non è polimorfico

Il binding dinamico riguarda i **metodi di istanza** non privati. Non riguarda:

| Membro | Come viene scelto |
|---|---|
| attributi | dal tipo statico (un attributo con lo stesso nome in una sottoclasse **nasconde** l'altro) |
| metodi `static` | dal tipo statico, in compilazione |
| metodi `private` | sono quelli della classe in cui è scritta la chiamata |
| scelta tra overload | dai tipi statici degli argomenti, in compilazione |

```java
// File: NonPolimorfico.java
public class NonPolimorfico {
    static class Figura {
        String nome = "figura";

        static String categoria() {
            return "Figura.categoria";
        }

        String tipo() {
            return "Figura.tipo";
        }
    }

    static class Cerchio extends Figura {
        String nome = "cerchio";                 // nasconde l'attributo (da evitare)

        static String categoria() {
            return "Cerchio.categoria";
        }

        @Override
        String tipo() {
            return "Cerchio.tipo";
        }
    }

    static String visita(Figura f) {
        return "visita(Figura)";
    }

    static String visita(Cerchio c) {
        return "visita(Cerchio)";
    }

    @SuppressWarnings("static")
    public static void main(String[] args) {
        Figura f = new Cerchio();
        System.out.println(f.tipo());           // Cerchio.tipo
        System.out.println(f.nome);             // figura
        System.out.println(f.categoria());      // Figura.categoria (scrivere Figura.categoria())
        System.out.println(visita(f));          // visita(Figura)
    }
}
```

Solo la prima riga dipende dalla classe dell'oggetto. L'ultima mostra che la scelta tra due overload usa il tipo statico `Figura`, anche se l'oggetto è un `Cerchio`.

Regola di sintesi: **l'overloading si risolve in compilazione con i tipi statici; l'overriding si risolve in esecuzione con il tipo dinamico dell'oggetto su cui si chiama il metodo.**

Specifica ufficiale: JLS §15.12.4, Runtime Evaluation of Method Invocation: <https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.12.4>.

## 5. Classi astratte

Nell'esempio dello zoo non ha senso creare un "animale generico", e il verso `"..."` è un ripiego. Inoltre nulla obbliga una nuova sottoclasse a ridefinire `verso`.

Una **classe astratta**, dichiarata `abstract`:

- **non può essere istanziata** con `new`;  
- può contenere **metodi astratti**, cioè senza corpo, terminati da `;`;  
- può contenere attributi, costruttori e metodi completi.  

Una sottoclasse concreta **deve implementare tutti i metodi astratti** ereditati; altrimenti deve essere dichiarata anch'essa `abstract`. Una classe con un metodo astratto deve essere astratta. Un metodo astratto non può essere `private`, `final` o `static`.

```java
// File: Figura.java
public abstract class Figura {
    private final String nome;

    protected Figura(String nome) {          // usato solo dalle sottoclassi
        this.nome = nome;
    }

    public abstract double area();           // ogni figura ha un'area, calcolata a modo suo

    public abstract double perimetro();

    public String descrivi() {               // codice comune
        return String.format("%s: area %.2f, perimetro %.2f", nome, area(), perimetro());
    }
}
```

```java
// File: Rettangolo.java
public class Rettangolo extends Figura {
    private final double base;
    private final double altezza;

    public Rettangolo(double base, double altezza) {
        super("Rettangolo");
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
}
```

```java
// File: Cerchio.java
public class Cerchio extends Figura {
    private final double raggio;

    public Cerchio(double raggio) {
        super("Cerchio");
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
}
```

```java
// File: ProvaFigure.java
public class ProvaFigure {
    static double areaTotale(Figura[] figure) {
        double totale = 0;
        for (Figura f : figure) {
            totale += f.area();
        }
        return totale;
    }

    public static void main(String[] args) {
        Figura[] figure = {new Rettangolo(4, 5), new Cerchio(1)};
        for (Figura f : figure) {
            System.out.println(f.descrivi());
        }
        System.out.printf("Area totale: %.2f%n", areaTotale(figure));
        // new Figura("x");   // non compila: Figura è astratta
    }
}
```

Con le impostazioni italiane i decimali compaiono con la virgola.

- `new Figura(...)` non è permesso, ma `Figura` si può usare **come tipo** di variabili, parametri e array.  
- Il costruttore di una classe astratta esiste: viene chiamato con `super(...)`.  
- In UML i nomi di classi e metodi astratti si scrivono in corsivo, oppure si usa l'etichetta `<<abstract>>`.  

Documentazione: Abstract Methods and Classes: <https://docs.oracle.com/javase/tutorial/java/IandI/abstract.html>.

### Il metodo modello

`descrivi` stabilisce la struttura di un'operazione e lascia alle sottoclassi alcuni passi (`area`, `perimetro`). Questo schema si chiama **Template Method**. Se la struttura non deve essere modificata, il metodo modello si dichiara `final`.

## 6. Quando le sottoclassi sono fisse: `sealed`

Una classe o un'interfaccia `sealed` elenca con `permits` i soli sottotipi ammessi. Ogni sottotipo deve a sua volta essere `final`, `sealed` o `non-sealed`. In questo caso il compilatore conosce tutti i casi possibili e uno `switch` con i pattern non ha bisogno di `default`.

```java
// File: ProvaSealed.java
public class ProvaSealed {
    sealed abstract static class Esito permits Successo, Errore {
    }

    static final class Successo extends Esito {
    }

    static final class Errore extends Esito {
        final String motivo;

        Errore(String motivo) {
            this.motivo = motivo;
        }
    }

    static String messaggio(Esito e) {
        return switch (e) {
            case Successo s -> "tutto bene";
            case Errore err -> "problema: " + err.motivo;
        };
    }

    public static void main(String[] args) {
        System.out.println(messaggio(new Successo()));
        System.out.println(messaggio(new Errore("file mancante")));
    }
}
```

È un argomento di approfondimento. Il polimorfismo è preferibile quando si prevede di aggiungere **nuove classi**; lo `switch` su una gerarchia chiusa è utile quando le classi sono fisse e si aggiungono **nuove operazioni**. Documentazione: Pattern Matching for switch: <https://docs.oracle.com/en/java/javase/21/language/pattern-matching-switch.html>.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| chiamare un metodo della sottoclasse con un riferimento del tipo della superclasse | `cannot find symbol` | spostare il metodo nella superclasse, oppure controllare con `instanceof` |
| downcast senza controllo | `ClassCastException` | usare `instanceof` con pattern |
| aspettarsi il polimorfismo da attributi o metodi `static` | risultato inatteso | usare metodi di istanza |
| aspettarsi che l'overload sia scelto dalla classe dell'oggetto argomento | viene scelto secondo il tipo dichiarato | usare un metodo ridefinito |
| `new` su una classe astratta | `is abstract; cannot be instantiated` | istanziare una sottoclasse concreta |
| sottoclasse concreta senza un metodo astratto | `is not abstract and does not override abstract method` | implementarlo |
| corpo `{ }` in un metodo `abstract` | errore di compilazione | terminare con `;` |
| lunghe catene di `instanceof` | codice fragile | ridefinire un metodo |

## Domande di verifica

1. In `Persona p = new Studente(...);` quali sono tipo statico e dinamico?  
2. Quale dei due tipi decide se una chiamata compila? Quale decide il codice eseguito?  
3. Perché un metodo scritto nella superclasse può eseguire codice della sottoclasse?  
4. Quando un downcast genera un'eccezione?  
5. Che cosa vale `null instanceof String`?  
6. Quali membri non sono soggetti al binding dinamico?  
7. Che differenza c'è tra una classe astratta e una concreta?  
8. Perché una classe astratta può avere un costruttore?  

## Esercizi

Le soluzioni sono in `007_polimorfismo_classi_astratte_soluzioni.md`.

### Base

- **E007.1** Prevedere l'output del programma seguente, poi verificare.  

```java
// File: Previsione.java
public class Previsione {
    static class Base {
        String chi() {
            return "Base";
        }

        String saluta() {
            return "ciao da " + chi();
        }
    }

    static class Derivata extends Base {
        @Override
        String chi() {
            return "Derivata";
        }
    }

    public static void main(String[] args) {
        Base x = new Derivata();
        System.out.println(x.saluta());
        System.out.println(x instanceof Derivata);
        System.out.println(x.getClass() == Base.class);
    }
}
```

- **E007.2** Creare un array di `Persona` con una persona e due studenti, di cui uno con media insufficiente. Stampare per tutti `descrivi()` e, solo per gli studenti, se sono promossi.  
- **E007.3** Aggiungere un `Triangolo` rettangolo all'esempio delle figure, senza modificare `areaTotale`.  

### Intermedio

- **E007.4** Creare la classe astratta `Dipendente` con il metodo astratto `stipendio()` e le sottoclassi `Fisso` e `AOre`. Calcolare la spesa totale di un array di dipendenti.  
- **E007.5** Scrivere un metodo che restituisce la figura di area massima in un array. Stabilire che cosa fare con un array vuoto.  
- **E007.6** Sostituire con il polimorfismo un metodo che calcola il costo di una spedizione con `if` sul tipo (`standard`, `espressa`, `ritiro in sede`).  

### Avanzato

- **E007.7** Creare la classe astratta `Documento` con un metodo modello `final stampa()` che scrive intestazione, corpo e piè di pagina; solo il corpo è obbligatorio nelle sottoclassi, il piè di pagina ha una versione predefinita ridefinibile.  
- **E007.8** Realizzare un semplice registro di forme che conta quante forme di ciascun tipo contiene. Discutere se per questo compito sia accettabile usare `instanceof`.  
