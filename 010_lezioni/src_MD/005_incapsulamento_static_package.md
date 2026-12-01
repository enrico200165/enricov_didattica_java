# 005 - Incapsulamento, static, enum e package

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- proteggere lo stato di un oggetto con `private` e metodi che garantiscono la sua validità;  
- decidere quando servono getter e setter;  
- distinguere membri di istanza e membri `static`;  
- usare `final` per attributi e costanti;  
- rappresentare insiemi fissi di valori con gli `enum`;  
- organizzare le classi in package e applicare i modificatori di accesso.  

## Prerequisiti

- Lezione 004.  

## 1. Il problema

```java
// File: ContoAperto.java
public class ContoAperto {
    static class Conto {
        double saldo;
    }

    public static void main(String[] args) {
        Conto c = new Conto();
        c.saldo = -1_000_000;        // niente lo impedisce
        System.out.println(c.saldo);
    }
}
```

Se qualunque parte del programma può modificare un attributo:

- l'oggetto può trovarsi in uno stato **non valido**;  
- per trovare l'errore bisogna controllare tutto il programma;  
- non si può cambiare il modo in cui i dati sono memorizzati senza modificare il codice che li usa.  

## 2. Incapsulamento

L'**incapsulamento** consiste nel nascondere i dettagli interni di un oggetto e permettere di usarlo solo attraverso un insieme controllato di metodi.

La tecnica di base:

1. gli attributi sono `private`: si possono usare solo nel codice della stessa classe;  
2. i metodi che servono dall'esterno sono `public`;  
3. ogni metodo che modifica lo stato controlla che il risultato sia valido.  

Una condizione che deve essere sempre vera per ogni oggetto si chiama **invariante**. Per un conto senza scoperto l'invariante è: il saldo non è negativo.

```java
// File: ContoCorrente.java
public class ContoCorrente {
    private final String intestatario;
    private long saldoCentesimi;           // invariante: mai negativo

    public ContoCorrente(String intestatario) {
        if (intestatario == null || intestatario.isBlank()) {
            throw new IllegalArgumentException("intestatario mancante");
        }
        this.intestatario = intestatario;
    }

    public String getIntestatario() {
        return intestatario;
    }

    public long getSaldoCentesimi() {
        return saldoCentesimi;
    }

    public void versa(long centesimi) {
        controllaImporto(centesimi);
        saldoCentesimi += centesimi;
    }

    /** Restituisce false se il saldo non è sufficiente. */
    public boolean preleva(long centesimi) {
        controllaImporto(centesimi);
        if (centesimi > saldoCentesimi) {
            return false;
        }
        saldoCentesimi -= centesimi;
        return true;
    }

    private void controllaImporto(long centesimi) {   // metodo di servizio
        if (centesimi <= 0) {
            throw new IllegalArgumentException("l'importo deve essere positivo");
        }
    }
}
```

```java
// File: ProvaConto.java
public class ProvaConto {
    public static void main(String[] args) {
        ContoCorrente conto = new ContoCorrente("Anna Rossi");
        conto.versa(10_000);
        System.out.println(conto.preleva(3_000));       // true
        System.out.println(conto.preleva(50_000));      // false
        System.out.println(conto.getSaldoCentesimi());  // 7000
        // conto.saldoCentesimi = -1;   // non compila: l'attributo è private
    }
}
```

Il saldo può cambiare solo tramite `versa` e `preleva`, quindi per verificare l'invariante basta controllare questa classe. Il denaro è contato in centesimi con un intero, per evitare gli errori di arrotondamento dei `double` visti nella lezione 002.

- Un argomento non accettabile (un importo negativo) è segnalato con un'eccezione.  
- Un esito negativo previsto (saldo insufficiente) è segnalato con `false`. Chi chiama il metodo deve controllare il risultato.  

`private` limita l'accesso al codice della **classe**, non al singolo oggetto: un metodo di `ContoCorrente` può leggere gli attributi privati di un altro `ContoCorrente`.

### Getter e setter

- Un **getter** permette di leggere un dato: `getNome()`; per i `boolean` il nome inizia di solito con `is`: `isDisponibile()`.  
- Un **setter** permette di modificarlo: `setNome(String nome)`.  

Non si devono creare automaticamente getter e setter per tutti gli attributi: un setter senza controlli equivale quasi a un attributo pubblico. Per ogni attributo chiedersi:

1. serve davvero leggerlo dall'esterno?  
2. serve davvero modificarlo dopo la creazione?  
3. quali valori sono validi?  

Spesso un metodo con un nome che esprime l'azione è migliore di un setter: `preleva(importo)` dice più di `setSaldo(valore)` e può controllare le regole.

```java
// File: Persona.java
public class Persona {
    private String nome;
    private int eta;

    public Persona(String nome, int eta) {
        setNome(nome);
        setEta(eta);
    }

    public String getNome() {
        return nome;
    }

    public final void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("nome mancante");
        }
        this.nome = nome;
    }

    public int getEta() {
        return eta;
    }

    public final void setEta(int eta) {
        if (eta < 0 || eta > 130) {
            throw new IllegalArgumentException("età non valida: " + eta);
        }
        this.eta = eta;
    }
}
```

Chiamare i setter dal costruttore evita di ripetere i controlli. Qui sono dichiarati `final`, cioè non ridefinibili da una sottoclasse: il motivo è che un costruttore non dovrebbe chiamare metodi ridefinibili (se ne parla nella lezione 006).

### Non lasciar uscire i riferimenti interni

Un attributo `private` di tipo array o oggetto modificabile non è protetto se il suo riferimento esce dalla classe.

```java
// File: Pagella.java
import java.util.Arrays;

public class Pagella {
    private final int[] voti;

    public Pagella(int[] voti) {
        this.voti = Arrays.copyOf(voti, voti.length);   // copia in ingresso
    }

    public int[] getVoti() {
        return Arrays.copyOf(voti, voti.length);        // copia in uscita
    }

    public static void main(String[] args) {
        int[] originali = {6, 7};
        Pagella p = new Pagella(originali);

        originali[0] = 2;
        p.getVoti()[1] = 2;

        System.out.println(Arrays.toString(p.getVoti()));   // [6, 7]
    }
}
```

Senza le **copie difensive** entrambe le modifiche cambierebbero la pagella. Per un array di primitivi la copia dell'array basta. Per un array di oggetti modificabili la copia dell'array non copia gli oggetti.

Le stringhe non richiedono copie, perché sono immutabili. Le classi immutabili si studiano nella lezione 009.

## 3. `final`

| Applicato a | Significato |
|---|---|
| variabile locale o parametro | si può assegnare una sola volta |
| attributo | si assegna una sola volta, nella dichiarazione o nel costruttore |
| metodo | non può essere ridefinito da una sottoclasse (lezione 006) |
| classe | non può avere sottoclassi (lezione 006) |

Per un riferimento, `final` blocca il riferimento e **non l'oggetto**:

```text
final int[] dati = {1, 2, 3};
dati[0] = 99;              // permesso: si modifica l'array
dati = new int[5];         // non compila: si cambierebbe il riferimento
```

Conviene dichiarare `final` gli attributi che non devono cambiare dopo la costruzione.

## 4. `static`

Un membro **`static`** appartiene alla **classe** e non ai singoli oggetti.

| | Membro di istanza | Membro `static` |
|---|---|---|
| quante copie | una per ogni oggetto | una per la classe |
| come si usa | `oggetto.membro` | `Classe.membro` |
| esiste senza oggetti | no | sì |

### Attributi statici

```java
// File: Tessera.java
public class Tessera {
    private static int prossimoNumero = 1;     // condiviso da tutte le tessere

    private final int numero;                  // proprio di ogni tessera
    private final String titolare;

    public Tessera(String titolare) {
        this.numero = prossimoNumero;
        prossimoNumero++;
        this.titolare = titolare;
    }

    public static int quanteCreate() {
        return prossimoNumero - 1;
    }

    @Override
    public String toString() {
        return "Tessera " + numero + ": " + titolare;
    }

    public static void main(String[] args) {
        System.out.println(Tessera.quanteCreate());   // 0
        Tessera a = new Tessera("Anna");
        Tessera b = new Tessera("Luca");
        System.out.println(a);                        // Tessera 1: Anna
        System.out.println(b);                        // Tessera 2: Luca
        System.out.println(Tessera.quanteCreate());   // 2
    }
}
```

`numero` è diverso per ogni tessera; `prossimoNumero` è uno solo.

### Metodi statici

Un metodo `static` non è chiamato su un oggetto, quindi **non ha `this`** e non può usare direttamente attributi e metodi di istanza. Può usarli tramite un riferimento ricevuto o creato.

Sono adatti alle operazioni che dipendono solo dai parametri, come `Math.sqrt(x)` o `Integer.parseInt(s)`.

`main` è `static` perché la JVM, in Java 21, lo chiama senza creare oggetti.

L'errore `non-static method ... cannot be referenced from a static context` compare quando un metodo statico, spesso `main`, chiama un metodo di istanza senza indicare l'oggetto. La soluzione non è aggiungere `static` ovunque: di solito si deve creare un oggetto e chiamare il metodo su di esso.

### Costanti

```java
// File: Geometria.java
public class Geometria {
    public static final double FATTORE_METRI_PIEDI = 3.28084;
    public static final int LATI_DEL_TRIANGOLO = 3;

    private Geometria() {            // impedisce di creare oggetti
    }

    public static double areaCerchio(double raggio) {
        return Math.PI * raggio * raggio;
    }

    public static void main(String[] args) {
        System.out.println(Geometria.areaCerchio(1));
    }
}
```

Una classe con soli membri statici è una **classe di utilità**; il costruttore privato impedisce di istanziarla.

### Quando non usare `static`

Un attributo statico modificabile è di fatto una **variabile globale**: tutto il programma lo condivide, rendendo più difficile capire chi lo cambia e provare il codice. Usarlo solo quando il dato appartiene davvero alla classe intera.

## 5. Enumerazioni (`enum`)

### Il problema delle costanti numeriche o testuali

Un dato spesso può assumere solo **pochi valori noti**: i giorni della settimana, lo stato di un prestito, il livello di un utente. Rappresentarli con numeri o stringhe è fragile.

```java
// File: SenzaEnum.java
public class SenzaEnum {
    public static final int ROSSO = 0;
    public static final int GIALLO = 1;
    public static final int VERDE = 2;

    static String azione(int colore) {
        return switch (colore) {
            case ROSSO -> "fermati";
            case GIALLO -> "rallenta";
            case VERDE -> "avanti";
            default -> "???";
        };
    }

    public static void main(String[] args) {
        System.out.println(azione(VERDE));    // avanti
        System.out.println(azione(42));       // ???  il compilatore non protesta
    }
}
```

Con una **enumerazione** si definisce un nuovo tipo, che ammette **solo** i valori elencati.

### Dichiarare e usare un enum

```java
// File: Semaforo.java
public class Semaforo {

    enum Colore { ROSSO, GIALLO, VERDE }

    static String azione(Colore c) {
        return switch (c) {
            case ROSSO -> "fermati";
            case GIALLO -> "rallenta";
            case VERDE -> "avanti";
        };
    }

    public static void main(String[] args) {
        Colore luce = Colore.VERDE;
        System.out.println(luce);             // VERDE
        System.out.println(azione(luce));     // avanti
        // azione(42);                        // non compila
        // Colore x = new Colore();           // non compila
    }
}
```

- I valori si chiamano **costanti** dell'enum e per convenzione si scrivono in maiuscolo.  
- Si usano con il nome del tipo: `Colore.VERDE`.  
- Nei `case` dello `switch` si scrive solo il nome della costante.  
- Nello `switch` con la freccia **che produce un valore**, se sono elencate tutte le costanti non serve `default`. Se poi si aggiunge una costante e si ricompila, il compilatore segnala il caso mancante.  
- Non si possono creare altre istanze con `new`.  

Un enum usato da più classi va di norma in un proprio file:

```java
// File: Giorno.java
public enum Giorno {
    LUNEDI, MARTEDI, MERCOLEDI, GIOVEDI, VENERDI, SABATO, DOMENICA
}
```

```java
// File: ProvaGiorno.java
public class ProvaGiorno {
    public static void main(String[] args) {
        Giorno oggi = Giorno.SABATO;
        boolean festa = oggi == Giorno.SABATO || oggi == Giorno.DOMENICA;
        System.out.println(festa);            // true
    }
}
```

### Confrontare i valori

Ogni costante è un **unico oggetto**, quindi per gli enum si può usare `==` senza rischi. `==` funziona anche con una variabile `null`, mentre `variabile.equals(...)` genererebbe `NullPointerException`.

### I metodi disponibili

```java
// File: MetodiEnum.java
public class MetodiEnum {

    enum Taglia { PICCOLA, MEDIA, GRANDE }

    public static void main(String[] args) {
        for (Taglia t : Taglia.values()) {                  // tutte, nell'ordine di dichiarazione
            System.out.println(t.ordinal() + " " + t.name());
        }

        Taglia scelta = Taglia.valueOf("MEDIA");            // da testo a costante
        System.out.println(scelta);                         // MEDIA

        System.out.println(Taglia.PICCOLA.compareTo(Taglia.GRANDE) < 0);   // true

        try {
            Taglia.valueOf("media");                        // maiuscole diverse
        } catch (IllegalArgumentException e) {
            System.out.println("valore sconosciuto");
        }
    }
}
```

| Metodo | Effetto |
|---|---|
| `values()` | array con tutte le costanti, nell'ordine di dichiarazione |
| `valueOf(testo)` | la costante con **esattamente** quel nome, altrimenti `IllegalArgumentException` (le eccezioni si studiano nella lezione 010) |
| `name()` | il nome della costante |
| `ordinal()` | la posizione, a partire da 0 |
| `compareTo(altra)` | confronta secondo l'ordine di dichiarazione |

Non salvare nei file il valore di `ordinal()` e non basarci la logica: inserendo una nuova costante le posizioni cambiano. Nei file è meglio salvare il nome.

### Enum con attributi, costruttore e metodi

Un enum è una classe speciale: ogni costante può avere i **propri dati**.

```java
// File: Moneta.java
public enum Moneta {
    UN_CENTESIMO(1),
    DIECI_CENTESIMI(10),
    CINQUANTA_CENTESIMI(50),
    UN_EURO(100);                      // il ; chiude l'elenco delle costanti

    private final int centesimi;

    Moneta(int centesimi) {            // il costruttore di un enum è sempre privato
        this.centesimi = centesimi;
    }

    public int getCentesimi() {
        return centesimi;
    }

    public static int somma(Moneta[] monete) {
        int totale = 0;
        for (Moneta m : monete) {
            totale += m.centesimi;
        }
        return totale;
    }
}
```

```java
// File: ProvaMoneta.java
public class ProvaMoneta {
    public static void main(String[] args) {
        Moneta[] tasca = {Moneta.UN_EURO, Moneta.DIECI_CENTESIMI, Moneta.UN_CENTESIMO};
        System.out.println(Moneta.somma(tasca));                  // 111
        System.out.println(Moneta.UN_EURO.getCentesimi());        // 100
    }
}
```

- L'elenco delle costanti deve essere **la prima cosa** nell'enum.  
- `UN_EURO(100)` chiama il costruttore con l'argomento 100.  
- Il costruttore viene eseguito una volta per ogni costante, quando l'enum viene caricato. Non si può chiamare dal programma.  
- Conviene che gli attributi siano `final`: le costanti sono condivise da tutto il programma.  

### Mettere il comportamento nell'enum

```java
// File: Prestito.java
public class Prestito {

    enum Stato {
        DISPONIBILE, PRESTATO, SMARRITO;

        boolean puoEssereRichiesto() {
            return this == DISPONIBILE;
        }

        String descrizione() {
            return switch (this) {
                case DISPONIBILE -> "sullo scaffale";
                case PRESTATO -> "in prestito";
                case SMARRITO -> "non reperibile";
            };
        }
    }

    public static void main(String[] args) {
        for (Stato s : Stato.values()) {
            System.out.println(s + ": " + s.descrizione() + ", richiedibile " + s.puoEssereRichiesto());
        }
    }
}
```

### Per approfondire più avanti

Dopo le lezioni 007 e 008 si può far ridefinire un metodo **a ogni costante**: l'enum dichiara un metodo astratto e ciascuna costante lo implementa. Un enum può anche implementare interfacce; non può invece estendere classi.

```java
// File: Calcolo.java
public class Calcolo {

    enum Operazione {
        SOMMA("+") {
            @Override
            int applica(int a, int b) {
                return a + b;
            }
        },
        PRODOTTO("*") {
            @Override
            int applica(int a, int b) {
                return a * b;
            }
        };

        private final String simbolo;

        Operazione(String simbolo) {
            this.simbolo = simbolo;
        }

        abstract int applica(int a, int b);

        String simbolo() {
            return simbolo;
        }
    }

    public static void main(String[] args) {
        for (Operazione op : Operazione.values()) {
            System.out.println("6 " + op.simbolo() + " 3 = " + op.applica(6, 3));
        }
    }
}
```

Dopo la lezione 012 si possono usare `EnumSet` ed `EnumMap`, collezioni pensate per le costanti di un enum.

```java
// File: CollezioniEnum.java
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public class CollezioniEnum {

    enum Giorno { LUN, MAR, MER, GIO, VEN, SAB, DOM }

    public static void main(String[] args) {
        Set<Giorno> fineSettimana = EnumSet.of(Giorno.SAB, Giorno.DOM);
        Set<Giorno> lavorativi = EnumSet.range(Giorno.LUN, Giorno.VEN);
        System.out.println(fineSettimana);          // [SAB, DOM]
        System.out.println(lavorativi.size());      // 5

        Map<Giorno, String> orario = new EnumMap<>(Giorno.class);
        orario.put(Giorno.MER, "laboratorio");
        orario.put(Giorno.LUN, "teoria");
        System.out.println(orario);                 // {LUN=teoria, MER=laboratorio}
    }
}
```

## 6. Package

Un **package** raggruppa classi collegate. Serve a:

- organizzare i progetti grandi;  
- evitare conflitti tra classi con lo stesso nome;  
- controllare l'accesso tra parti del programma.  

Il nome **completo** di una classe comprende il package: `java.util.Scanner`.

### Dichiarazione e cartelle

La dichiarazione `package` è la prima istruzione del file (prima di essa possono esserci solo commenti e righe vuote). I nomi sono minuscoli e spesso partono da un dominio rovesciato, per esempio `it.scuola.registro`.

Per convenzione, e per far funzionare gli strumenti nel modo usuale, la struttura delle **cartelle rispecchia il package**:

```text
progetto/
    src/
        it/scuola/registro/
            app/
                Main.java
            modello/
                Studente.java
```

```java
// File: src/it/scuola/registro/modello/Studente.java
package it.scuola.registro.modello;

public class Studente {
    private final String nome;
    private final double media;

    public Studente(String nome, double media) {
        this.nome = nome;
        this.media = media;
    }

    public boolean isPromosso() {
        return media >= 6;
    }

    @Override
    public String toString() {
        return nome + " (" + media + ")";
    }
}
```

```java
// File: src/it/scuola/registro/app/Main.java
package it.scuola.registro.app;

import it.scuola.registro.modello.Studente;

public class Main {
    public static void main(String[] args) {
        Studente s = new Studente("Anna", 7.5);
        System.out.println(s + " promosso: " + s.isPromosso());
    }
}
```

Dalla cartella `progetto`:

```text
javac -d bin src/it/scuola/registro/modello/Studente.java src/it/scuola/registro/app/Main.java
java -cp bin it.scuola.registro.app.Main
```

- `-d bin` scrive i file `.class` in `bin`, creando le cartelle dei package;  
- `-cp bin` indica il punto di partenza per cercare le classi;  
- la classe si indica con il **nome completo**, con i punti.  

Compilazione, classpath e archivi JAR sono approfonditi nella lezione 014.

### `import`

`import` permette di usare il nome breve di una classe di un altro package. Non copia codice e non carica librerie.

```text
import java.util.Scanner;      // una classe
import java.util.*;            // tutte le classi di java.util, non dei suoi sottopackage
```

Le classi di `java.lang` (`String`, `System`, `Math`, `Integer`, ...) e quelle dello stesso package non richiedono `import`.

I nomi con i punti non creano una gerarchia di permessi: `it.scuola` e `it.scuola.modello` sono due package distinti.

## 7. Modificatori di accesso

Per attributi, metodi e costruttori:

| Modificatore | Stessa classe | Stesso package | Sottoclasse in altro package | Ovunque |
|---|---|---|---|---|
| `private` | sì | no | no | no |
| nessuno (*package-private*) | sì | sì | no | no |
| `protected` | sì | sì | sì, con le regole spiegate nella lezione 006 | no |
| `public` | sì | sì | sì | sì |

Una classe di primo livello (non annidata) può essere solo `public` oppure senza modificatore; nel secondo caso è visibile solo nel suo package.

Regola pratica: usare il **livello più restrittivo** che permette al programma di funzionare. Partire da `private` per gli attributi e rendere pubblico solo ciò che serve agli altri. L'insieme dei membri pubblici è l'**interfaccia pubblica** della classe: modificarla obbliga a modificare chi la usa.

## 8. Organizzare un piccolo progetto

Una suddivisione frequente:

| Package | Contenuto |
|---|---|
| `modello` | le classi che rappresentano le entità (`Studente`, `Libro`) |
| `servizio` | le operazioni e le regole che coinvolgono più oggetti (`GestionePrestiti`) |
| `app` | il `main` e l'interazione con l'utente |

Le classi del modello non dovrebbero leggere da tastiera né stampare: così si possono usare sia con un programma testuale sia con un'interfaccia grafica. La progettazione è ripresa nella lezione 019.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| attributi pubblici | stato modificabile senza controlli | dichiararli `private` |
| setter senza controlli per ogni attributo | l'incapsulamento è solo apparente | creare solo i metodi necessari, con i controlli |
| restituire l'array interno | l'esterno può modificare lo stato | restituire una copia |
| aggiungere `static` per far sparire un errore | i dati diventano condivisi tra tutti gli oggetti | creare un oggetto e usare membri di istanza |
| `default` aggiunto per abitudine a uno `switch` completo su un enum | una nuova costante non viene segnalata | elencare tutte le costanti |
| `valueOf` su testo scritto dall'utente senza controlli | `IllegalArgumentException` | normalizzare il testo e gestire il caso errato |
| salvare `ordinal()` in un file | i dati cambiano significato se cambia l'elenco | salvare `name()` |
| attributo contatore non statico | ogni oggetto ha il suo contatore, che resta a 1 | dichiararlo `static` |
| cartelle che non corrispondono al package | classi non trovate dagli strumenti | allineare cartelle e dichiarazione `package` |
| eseguire `java Main` per una classe in un package | `Could not find or load main class` | usare il nome completo e il classpath corretto |
| classe o costruttore non `public` usati da un altro package | `is not public in ...; cannot be accessed from outside package` | rendere pubblico ciò che deve essere usato da fuori |

## Domande di verifica

1. Che cos'è un'invariante? Fare un esempio.  
2. Perché non conviene generare sempre getter e setter per tutti gli attributi?  
3. In quale caso un attributo `private` può comunque essere modificato dall'esterno?  
4. Che cosa impedisce `final` applicato a un riferimento?  
5. Quante copie esistono di un attributo `static` se ci sono 100 oggetti? E se non ce n'è nessuno?  
6. Perché un metodo statico non può usare `this`?  
7. A che cosa serve `import`?  
8. Quale accesso ha un attributo dichiarato senza modificatore?  
9. Perché un enum è più sicuro di un insieme di costanti `int`?  
10. Perché gli enum si possono confrontare con `==`?  
11. Quando viene eseguito il costruttore di un enum?  

## Esercizi

Le soluzioni sono in `005_incapsulamento_static_package_soluzioni.md`.

### Base

- **E005.1** Modificare la classe `Rettangolo` di E004.2: attributi privati, getter e un metodo `ridimensiona(base, altezza)` che mantiene l'invariante di misure positive.  
- **E005.2** Scrivere la classe di utilità `Conversioni` con i metodi statici per convertire gradi Celsius in Fahrenheit e viceversa.  
- **E005.3** Aggiungere a una classe `Biglietto` un numero progressivo assegnato automaticamente.  

### Intermedio

- **E005.4** Scrivere la classe `Serbatoio` con capacità fissa e livello corrente. I metodi `riempi(litri)` e `consuma(litri)` non devono permettere di superare la capacità o di scendere sotto zero. Documentare che cosa succede quando l'operazione non è possibile.  
- **E005.5** Scrivere la classe `Squadra`, che contiene al massimo 11 nomi. Deve permettere di aggiungere un nome non duplicato e di ottenere l'elenco senza che dall'esterno si possa modificare lo stato.  
- **E005.6** Organizzare il conto corrente in due package, `banca.modello` e `banca.app`, poi compilare ed eseguire da terminale con le opzioni `-d` e `-cp`.  

### Esercizi sugli enum

- **E005.9** (base) Definire l'enum `Stagione` e stampare tutte le stagioni con i relativi mesi, usando uno `switch`.  
- **E005.10** (intermedio) Definire l'enum `Pianeta` limitato a tre pianeti, con il diametro approssimato in chilometri come attributo, e trovare quello più grande.  
- **E005.11** (intermedio) Scrivere un metodo che converte un testo scritto dall'utente in un `Colore`, ignorando spazi e maiuscole, e restituisce `null` se non corrisponde a nessuna costante. Non usare le eccezioni.  
- **E005.12** (avanzato) Definire l'enum `StatoOrdine` (`NUOVO`, `PAGATO`, `SPEDITO`, `ANNULLATO`) con il metodo `puoPassareA(StatoOrdine nuovo)`, e una classe `Ordine` che rifiuta le transizioni non ammesse.  

### Avanzato

- **E005.7** Aggiungere al conto corrente il metodo `trasferisci(ContoCorrente destinazione, long centesimi)`. Il trasferimento deve avvenire completamente oppure non avvenire. Controllare anche destinazione assente e destinazione uguale al conto di partenza.  
- **E005.8** Scrivere la classe `Orario` con ore e minuti, in cui non possano esistere orari non validi. Memorizzare internamente solo i minuti trascorsi dalla mezzanotte, offrendo comunque `getOre()` e `getMinuti()`. Spiegare perché la rappresentazione interna si può cambiare senza modificare il codice che usa la classe.  
