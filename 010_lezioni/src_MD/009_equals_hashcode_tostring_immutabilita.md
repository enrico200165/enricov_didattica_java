# 009 - toString, equals, hashCode e oggetti immutabili

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Obiettivi

Al termine della lezione si deve saper:

- ridefinire `toString` in modo corretto;  
- distinguere identità (`==`) e uguaglianza (`equals`);  
- ridefinire `equals` rispettando il suo contratto;  
- ridefinire `hashCode` in modo coerente con `equals`;  
- progettare una classe immutabile;  
- usare i `record`.  

## Prerequisiti

- Lezioni 006, 007 e 008.  

## 1. I metodi di `Object`

Ogni classe eredita da `Object`: <https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Object.html> tre metodi che spesso conviene ridefinire.

| Metodo | Comportamento ereditato |
|---|---|
| `public String toString()` | nome della classe, `@` e codice hash in esadecimale |
| `public boolean equals(Object obj)` | `true` solo se è lo stesso oggetto |
| `public int hashCode()` | un numero legato all'identità dell'oggetto |

## 2. `toString`

`toString` restituisce una descrizione testuale dell'oggetto, utile per leggere i risultati e cercare errori. Viene chiamato automaticamente da `println(oggetto)` e dalla concatenazione con una stringa.

L'implementazione ereditata restituisce il valore di:

```text
getClass().getName() + "@" + Integer.toHexString(hashCode())
```

Il numero dopo `@` **non è un indirizzo di memoria** da interpretare.

Per ridefinirlo, il metodo deve chiamarsi `toString`, non avere parametri, restituire `String` ed essere `public`. Deve **restituire** il testo, non stamparlo.

```java
// File: ProvaToString.java
public class ProvaToString {
    static class Senza {
    }

    static class Cane {
        private final String nome;

        Cane(String nome) {
            this.nome = nome;
        }

        @Override
        public String toString() {
            return "Cane[nome=" + nome + "]";
        }
    }

    public static void main(String[] args) {
        System.out.println(new Senza());          // per esempio: ProvaToString$Senza@1b6d3586
        Cane c = new Cane("Fido");
        System.out.println(c);                    // Cane[nome=Fido]
        System.out.println("Ho: " + c);           // Ho: Cane[nome=Fido]

        Cane nessuno = null;
        System.out.println("Ho: " + nessuno);     // Ho: null
    }
}
```

La concatenazione e `println` gestiscono `null`; la chiamata diretta `nessuno.toString()` genera invece `NullPointerException`.

Non inserire in `toString` dati riservati, come le password. Non far dipendere la logica del programma dal testo restituito: per leggere i dati si usano i metodi appositi.

## 3. Identità e uguaglianza

- **Identità**: due riferimenti indicano lo stesso oggetto. Si controlla con `==`.  
- **Uguaglianza**: due oggetti rappresentano lo stesso valore, secondo la classe. Si controlla con `equals`.  

`==` è un operatore e il suo significato non si può cambiare:

| Operandi | Che cosa confronta |
|---|---|
| due primitivi numerici | i valori |
| due `boolean` | i valori |
| un primitivo numerico e un oggetto *wrapper* (`Integer`, `Double`, ...) | converte il wrapper nel primitivo (*unboxing*) e confronta i valori |
| due riferimenti | l'identità (o se sono entrambi `null`) |

Una **classe wrapper** è la versione a oggetti di un tipo primitivo.

```java
// File: Confronti.java
public class Confronti {
    public static void main(String[] args) {
        String a = "cane";
        String c = new String("cane");
        System.out.println(a == c);            // false: oggetti diversi
        System.out.println(a.equals(c));       // true: stesso contenuto

        Integer r = 1000;
        Integer s = 1000;
        System.out.println(r.equals(s));       // true
        int t = 1000;
        System.out.println(r == t);            // true: unboxing

        int[] x = {1, 2};
        int[] y = {1, 2};
        System.out.println(x.equals(y));                   // false: gli array confrontano l'identità
        System.out.println(java.util.Arrays.equals(x, y)); // true
    }
}
```

Il risultato di `r == s` tra due `Integer` non è mostrato di proposito: per i valori piccoli Java riusa gli stessi oggetti, per gli altri in generale no. **Tra oggetti wrapper, come tra stringhe, per confrontare i valori usare `equals`.**

Riferimento: JLS §15.21, Equality Operators: <https://docs.oracle.com/javase/specs/jls/se21/html/jls-15.html#jls-15.21>.

## 4. `equals`

Una classe che non ridefinisce `equals`, e non ne eredita un'altra versione, confronta l'identità. Va ridefinito quando oggetti distinti con gli stessi dati significativi devono essere considerati **uguali**.

Non sempre è così: due studenti omonimi della stessa età sono persone diverse. Occorre decidere **quali attributi definiscono l'uguaglianza**, per esempio il numero di matricola.

### Il contratto

Per riferimenti `x`, `y`, `z` diversi da `null`:

| Proprietà | Richiesta |
|---|---|
| riflessiva | `x.equals(x)` è `true` |
| simmetrica | `x.equals(y)` e `y.equals(x)` danno lo stesso risultato |
| transitiva | se `x.equals(y)` e `y.equals(z)`, allora `x.equals(z)` |
| consistente | chiamate ripetute danno lo stesso risultato, se i dati confrontati non cambiano |
| confronto con `null` | `x.equals(null)` è `false` |

La libreria Java si basa su queste proprietà: se non sono rispettate, le collezioni si comportano in modo imprevedibile.

### L'errore classico: `equals(Punto)`

```java
// File: EqualsSbagliato.java
import java.util.List;

public class EqualsSbagliato {
    static class Punto {
        final int x;
        final int y;

        Punto(int x, int y) {
            this.x = x;
            this.y = y;
        }

        // ERRORE: il parametro è Punto, quindi è un OVERLOAD di equals(Object)
        public boolean equals(Punto altro) {
            return altro != null && x == altro.x && y == altro.y;
        }
    }

    public static void main(String[] args) {
        Punto p = new Punto(1, 2);
        Punto q = new Punto(1, 2);
        Object oq = q;

        System.out.println(p.equals(q));                // true: usa equals(Punto)
        System.out.println(p.equals(oq));               // false: usa equals(Object) ereditato
        System.out.println(List.of(p).contains(q));     // false: la lista usa equals(Object)
    }
}
```

Il parametro **deve essere di tipo `Object`**. Con `@Override` il compilatore avrebbe segnalato l'errore.

### La versione corretta

```java
// File: Punto.java
import java.util.Objects;

public final class Punto {
    private final int x;
    private final int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;                         // stesso oggetto
        }
        if (o == null || getClass() != o.getClass()) {
            return false;                        // null o classe diversa
        }
        Punto altro = (Punto) o;                 // cast ormai sicuro
        return x == altro.x && y == altro.y;     // campi significativi
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "Punto(" + x + ", " + y + ")";
    }
}
```

```java
// File: ProvaPunto.java
import java.util.List;

public class ProvaPunto {
    public static void main(String[] args) {
        Punto p = new Punto(1, 2);
        Punto q = new Punto(1, 2);

        System.out.println(p == q);                    // false
        System.out.println(p.equals(q));               // true
        System.out.println(p.equals(null));            // false
        System.out.println(p.equals("x"));             // false
        System.out.println(List.of(p).contains(q));    // true
    }
}
```

Per confrontare i campi:

| Tipo del campo | Confronto |
|---|---|
| primitivi interi, `char`, `boolean` | `==` |
| `double`, `float` | `Double.compare(a, b) == 0`, `Float.compare(a, b) == 0` |
| riferimento che può essere `null` | `Objects.equals(a, b)` |
| array | `Arrays.equals(a, b)` |

Per una classe `final` si può scrivere in forma compatta:

```text
@Override
public boolean equals(Object o) {
    return o instanceof Punto altro && x == altro.x && y == altro.y;
}
```

## 5. `hashCode`

Le collezioni basate su hash, come `HashSet` e `HashMap`, usano il **codice hash** per decidere in quale "cassetto" cercare un oggetto, poi usano `equals` tra quelli che si trovano lì.

La regola fondamentale è:

**se `a.equals(b)` è `true`, allora `a.hashCode()` e `b.hashCode()` devono essere uguali.**

Il contrario non è richiesto: due oggetti diversi possono avere lo stesso hash (*collisione*).

Quindi **chi ridefinisce `equals` deve ridefinire anche `hashCode`**, usando gli stessi campi (o un loro sottoinsieme). Il modo più semplice è `Objects.hash(campo1, campo2, ...)`. Per un campo array si usa `Arrays.hashCode(a)`.

```java
// File: SenzaHash.java
import java.util.HashSet;
import java.util.Set;

public class SenzaHash {
    @SuppressWarnings("overrides")   // avviso voluto: manca hashCode
    static class SoloEquals {
        final int lato;

        SoloEquals(int lato) {
            this.lato = lato;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof SoloEquals s && lato == s.lato;
        }
        // manca hashCode()
    }

    public static void main(String[] args) {
        Set<SoloEquals> insieme = new HashSet<>();
        insieme.add(new SoloEquals(3));
        insieme.add(new SoloEquals(3));
        System.out.println(insieme.size());   // quasi certamente 2, ma dovrebbe essere 1
    }
}
```

`Set` è un insieme senza duplicati (lezione 012). Qui il contratto è violato: due oggetti uguali hanno, quasi sempre, hash diversi e l'insieme li conserva entrambi. Con `-Xlint:all` il compilatore può segnalare la classe che ridefinisce `equals` senza `hashCode`.

**Attenzione:** non modificare i campi usati da `equals` e `hashCode` mentre l'oggetto è in un `HashSet` o è chiave di una `HashMap`: l'oggetto potrebbe non essere più trovato. Per questo conviene che quei campi siano `final`.

## 6. `equals` ed ereditarietà

Si consideri `PuntoColorato extends Punto`, con `instanceof` in entrambe le classi e il colore confrontato solo nella sottoclasse. Con un punto semplice `p` e un punto colorato `pc` nella stessa posizione:

- `p.equals(pc)` è `true` (un punto colorato è un punto con quelle coordinate);  
- `pc.equals(p)` è `false` (`p` non è un punto colorato).  

La **simmetria è violata**.

| Soluzione | Effetto | Quando |
|---|---|---|
| confrontare con `getClass()` | oggetti di classi diverse sono sempre diversi | ogni classe rappresenta valori distinti |
| `instanceof` con `equals` dichiarato `final` nella superclasse | le sottoclassi seguono la stessa regola | le sottoclassi non aggiungono dati rilevanti per l'uguaglianza |
| classe `final` con `instanceof` | il problema non si pone | classi che rappresentano valori e non vanno estese |
| composizione | il tipo più ricco contiene l'altro invece di estenderlo | si aggiungono informazioni a un valore |

L'analisi completa, compresa la violazione della transitività, è nell'approfondimento 901.

## 7. Oggetti immutabili

Un oggetto è **immutabile** se il suo stato osservabile non può cambiare dopo la costruzione. `String` e le classi wrapper sono immutabili.

Vantaggi:

- non può trovarsi in uno stato diverso da quello controllato alla costruzione;  
- si può condividere senza copie e senza sorprese;  
- è adatto come chiave di una mappa o elemento di un insieme;  
- il codice è più facile da capire.  

### Come si costruisce

1. dichiarare la classe `final` (o impedire in altro modo che sottoclassi aggiungano stato modificabile);  
2. dichiarare gli attributi `private final`;  
3. non offrire metodi che modificano lo stato;  
4. controllare i dati nel costruttore;  
5. per attributi che riferiscono oggetti modificabili, fare **copie difensive** in ingresso e in uscita;  
6. le operazioni di "modifica" **restituiscono un nuovo oggetto**.  

```java
// File: Verifica.java
import java.util.Arrays;

public final class Verifica {
    private final String materia;
    private final int[] voti;

    public Verifica(String materia, int[] voti) {
        if (materia == null || materia.isBlank()) {
            throw new IllegalArgumentException("materia mancante");
        }
        this.materia = materia;
        this.voti = Arrays.copyOf(voti, voti.length);
    }

    public String getMateria() {
        return materia;
    }

    public int[] getVoti() {
        return Arrays.copyOf(voti, voti.length);
    }

    public Verifica conVoto(int voto) {
        int[] nuovi = Arrays.copyOf(voti, voti.length + 1);
        nuovi[voti.length] = voto;
        return new Verifica(materia, nuovi);       // l'originale non cambia
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Verifica v
                && materia.equals(v.materia)
                && Arrays.equals(voti, v.voti);
    }

    @Override
    public int hashCode() {
        return 31 * materia.hashCode() + Arrays.hashCode(voti);
    }

    @Override
    public String toString() {
        return materia + " " + Arrays.toString(voti);
    }

    public static void main(String[] args) {
        Verifica prima = new Verifica("Informatica", new int[] {7, 6});
        Verifica dopo = prima.conVoto(9);
        System.out.println(prima);    // Informatica [7, 6]
        System.out.println(dopo);     // Informatica [7, 6, 9]
    }
}
```

`final` da solo non basta: un attributo `final int[]` ha un riferimento fisso, ma il contenuto dell'array si può modificare.

Il costo dell'immutabilità è la creazione di nuovi oggetti. Per costruire testi con molti passaggi si usa per questo `StringBuilder` (lezione 003).

## 8. I `record`

Un `record`: <https://docs.oracle.com/en/java/javase/21/language/records.html> è una forma compatta per una classe che rappresenta un insieme di dati. Il compilatore genera:

- un costruttore con tutti i componenti;  
- un metodo di accesso per ciascuno, con lo **stesso nome** del componente (`p.x()`, non `getX()`);  
- `equals`, `hashCode` e `toString` basati sui componenti.  

Un record è implicitamente `final` e i suoi campi sono `final`. Si possono aggiungere metodi, implementare interfacce e controllare i dati con il **costruttore compatto**.

```java
// File: ProvaRecord.java
public class ProvaRecord {
    record Coordinate(int x, int y) {
        Coordinate spostate(int dx, int dy) {
            return new Coordinate(x + dx, y + dy);
        }
    }

    record Voto(String materia, int valore) {
        Voto {                                     // costruttore compatto: controlli
            if (valore < 1 || valore > 10) {
                throw new IllegalArgumentException("voto non valido: " + valore);
            }
        }
    }

    public static void main(String[] args) {
        Coordinate p = new Coordinate(1, 2);
        System.out.println(p);                                // Coordinate[x=1, y=2]
        System.out.println(p.x());                            // 1
        System.out.println(p.equals(new Coordinate(1, 2)));   // true
        System.out.println(p.spostate(2, 0));                 // Coordinate[x=3, y=2]
        System.out.println(new Voto("Storia", 8));            // Voto[materia=Storia, valore=8]
    }
}
```

**Un record non è automaticamente immutabile in profondità:** se un componente è un array o una lista modificabile, il suo contenuto può cambiare. Per un componente array, inoltre, l'`equals` generato confronta l'identità dell'array.

## Errori frequenti

| Errore | Effetto | Correzione |
|---|---|---|
| `equals(Punto)` invece di `equals(Object)` | le collezioni non lo usano | parametro `Object` e `@Override` |
| ridefinire `equals` senza `hashCode` | `HashSet` e `HashMap` si comportano male | ridefinirli insieme |
| `hashCode` basato su campi non usati da `equals` | oggetti uguali con hash diversi | usare gli stessi campi, o meno |
| `toString` che stampa e restituisce stringa vuota | stampe in posti inattesi | restituire il testo |
| modificare un oggetto usato come chiave | non viene più trovato | usare chiavi immutabili |
| credere che `final` renda immutabile l'oggetto riferito | il contenuto cambia | copie difensive |
| confrontare `Integer` con `==` | risultato non affidabile | usare `equals` |
| ignorare il risultato di un metodo che restituisce un nuovo oggetto | sembra che non succeda niente | assegnare il risultato |

## Domande di verifica

1. Quando viene chiamato automaticamente `toString`?  
2. Qual è la differenza tra identità e uguaglianza?  
3. Perché `equals(Punto altro)` è un errore?  
4. Quali proprietà deve rispettare `equals`?  
5. Due oggetti con lo stesso `hashCode` sono necessariamente uguali?  
6. Perché i campi usati da `hashCode` dovrebbero essere `final`?  
7. Quali accorgimenti servono per una classe immutabile con un attributo array?  
8. Che cosa genera il compilatore per un record?  

## Esercizi

Le soluzioni sono in `009_equals_hashcode_tostring_immutabilita_soluzioni.md`.

### Base

- **E009.1** Aggiungere `toString` a una classe `Libro` (titolo, autore, anno).  
- **E009.2** Ridefinire `equals` e `hashCode` di `Libro`: due libri sono uguali se hanno lo stesso codice ISBN.  
- **E009.3** Verificare con un `HashSet` che due oggetti uguali non vengano inseriti due volte.  

### Intermedio

- **E009.4** Scrivere la classe immutabile `Denaro` (importo in centesimi, valuta) con i metodi `piu` e `meno`, che restituiscono nuovi oggetti e rifiutano valute diverse.  
- **E009.5** Riscrivere `Denaro` come record, con il costruttore compatto per i controlli.  
- **E009.6** Nel record `Squadra(String nome, String[] giocatori)` trovare i problemi di immutabilità e di uguaglianza e correggerli.  

### Avanzato

- **E009.7** Scrivere un programma che verifica riflessività, simmetria e confronto con `null` su un array di oggetti campione. Provarlo con la coppia `Punto`/`PuntoColorato` della sezione 6.  
- **E009.8** Sostituire l'ereditarietà `PuntoColorato extends Punto` con la composizione.  
