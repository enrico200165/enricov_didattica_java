# 006 - Ereditarietà: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

Per tenere ogni soluzione in un solo file, le classi di supporto sono annidate e dichiarate `static`.

## Risposte alle domande di verifica

1. La superclasse è la classe di partenza; la sottoclasse la estende, ereditandone i membri e aggiungendo o ridefinendo comportamento.  
2. No. La sottoclasse dichiara i propri e richiama quelli della superclasse con `super(...)`.  
3. Esiste nell'oggetto, ma il codice della sottoclasse non può usarlo per nome.  
4. Dalla superclasse più in alto fino alla classe dell'oggetto creato.  
5. A far verificare al compilatore che il metodo ridefinisca (o implementi) un metodo ereditato.  
6. L'overriding ha gli stessi parametri ed è risolto in esecuzione; l'overloading ha parametri diversi ed è risolto in compilazione.  
7. La versione ridefinita può usare attributi della sottoclasse non ancora inizializzati.  
8. Un motore non è un'automobile: la relazione corretta è "un'auto ha un motore".  

## E006.1 e E006.2

```java
// File: EsercizioPersone.java
public class EsercizioPersone {
    static class Persona {
        private final String nome;
        private final int eta;

        Persona(String nome, int eta) {
            this.nome = nome;
            this.eta = eta;
        }

        String descrivi() {
            return "Nome: " + nome + ", età: " + eta;
        }
    }

    static class Studente extends Persona {
        private final String classe;
        private final double media;

        Studente(String nome, int eta, String classe, double media) {
            super(nome, eta);
            this.classe = classe;
            this.media = media;
        }

        @Override
        String descrivi() {
            return super.descrivi() + ", classe: " + classe + ", media: " + media;
        }

        boolean isPromosso() {
            return media >= 6;
        }
    }

    static class Docente extends Persona {
        private final String materia;

        Docente(String nome, int eta, String materia) {
            super(nome, eta);
            this.materia = materia;
        }

        @Override
        String descrivi() {
            return super.descrivi() + ", materia: " + materia;
        }
    }

    public static void main(String[] args) {
        Studente anna = new Studente("Anna", 16, "3B", 7.5);
        System.out.println(new Persona("Mario", 45).descrivi());
        System.out.println(anna.descrivi());
        System.out.println(anna.isPromosso());
        System.out.println(new Docente("Carla", 50, "Informatica").descrivi());
    }
}
```

## E006.3

```java
// File: OrdineParametri.java
public class OrdineParametri {
    static class A {
        A(String m) {
            System.out.println("A: " + m);
        }
    }

    static class B extends A {
        B(String m) {
            super(m + " passando da B");
            System.out.println("B: " + m);
        }
    }

    static class C extends B {
        C() {
            super("da C");
            System.out.println("C");
        }
    }

    public static void main(String[] args) {
        new C();
    }
}
```

Output: `A: da C passando da B`, poi `B: da C`, poi `C`.

## E006.4

```java
// File: EsercizioVeicoli.java
public class EsercizioVeicoli {
    static class Veicolo {
        private final String targa;
        private int velocita;

        Veicolo(String targa) {
            this.targa = targa;
        }

        protected int velocitaMassima() {
            return 130;
        }

        void accelera(int delta) {
            if (delta < 0) {
                throw new IllegalArgumentException("delta negativo");
            }
            velocita = Math.min(velocita + delta, velocitaMassima());
        }

        String descrivi() {
            return targa + " a " + velocita + " km/h";
        }
    }

    static class Camion extends Veicolo {
        Camion(String targa) {
            super(targa);
        }

        @Override
        protected int velocitaMassima() {
            return 90;
        }
    }

    public static void main(String[] args) {
        Veicolo auto = new Veicolo("AB123CD");
        Veicolo camion = new Camion("EF456GH");
        auto.accelera(200);
        camion.accelera(200);
        System.out.println(auto.descrivi());
        System.out.println(camion.descrivi());
    }
}
```

## E006.5

```java
// File: EsercizioDipendenti.java
public class EsercizioDipendenti {
    static class Dipendente {
        private final String nome;
        private final double base;

        Dipendente(String nome, double base) {
            this.nome = nome;
            this.base = base;
        }

        double stipendio() {
            return base;
        }

        String getNome() {
            return nome;
        }
    }

    static class Responsabile extends Dipendente {
        private final double indennita;

        Responsabile(String nome, double base, double indennita) {
            super(nome, base);
            this.indennita = indennita;
        }

        @Override
        double stipendio() {
            return super.stipendio() + indennita;
        }
    }

    public static void main(String[] args) {
        Dipendente d = new Responsabile("Sara", 1800, 400);
        System.out.println(d.getNome() + ": " + d.stipendio());   // Sara: 2200.0
    }
}
```

## E006.6

```java
// File: Pila.java
import java.util.Arrays;

public class Pila {
    private String[] elementi = new String[4];
    private int quanti;

    public void push(String s) {
        if (quanti == elementi.length) {
            elementi = Arrays.copyOf(elementi, quanti * 2);
        }
        elementi[quanti++] = s;
    }

    public String pop() {
        if (isVuota()) {
            throw new IllegalStateException("pila vuota");
        }
        String cima = elementi[--quanti];
        elementi[quanti] = null;
        return cima;
    }

    public boolean isVuota() {
        return quanti == 0;
    }

    public static void main(String[] args) {
        Pila p = new Pila();
        for (String s : new String[] {"a", "b", "c", "d", "e"}) {
            p.push(s);
        }
        while (!p.isVuota()) {
            System.out.print(p.pop() + " ");
        }
        System.out.println();
    }
}
```

La pila usa un array che viene raddoppiato quando è pieno. Chi usa la classe non può accedere agli elementi in altri modi.

## E006.7

Si usano `ContoBase` e `ProvaConti` della lezione; qui la classe base è riscritta in forma ridotta per avere un solo file.

```java
// File: EsercizioRisparmio.java
public class EsercizioRisparmio {
    static class ContoBase {
        private long saldo;

        void versa(long c) {
            saldo += c;
        }

        long getSaldo() {
            return saldo;
        }

        protected long saldoMinimo() {
            return 0;
        }

        final boolean preleva(long c) {
            if (c <= 0 || saldo - c < saldoMinimo()) {
                return false;
            }
            saldo -= c;
            return true;
        }
    }

    static class ContoRisparmio extends ContoBase {
        private final long deposito;

        ContoRisparmio(long deposito) {
            this.deposito = deposito;
        }

        @Override
        protected long saldoMinimo() {
            return deposito;
        }
    }

    public static void main(String[] args) {
        ContoBase c = new ContoRisparmio(1_000);
        c.versa(5_000);
        System.out.println(c.preleva(4_500));   // false
        System.out.println(c.preleva(4_000));   // true
        System.out.println(c.getSaldo());       // 1000
    }
}
```

Il conto nasce con saldo zero, quindi sotto il minimo: il vincolo di questa soluzione riguarda i **prelievi**. Se il minimo deve valere sempre, il costruttore deve ricevere un versamento iniziale adeguato.

## E006.8

| Coppia | `extends`? | Motivo |
|---|---|---|
| `Cerchio` / `Punto` | no | un cerchio **ha** un centro |
| `Moto` / `Veicolo` | sì | una moto è un veicolo |
| `Biblioteca` / `Libro` | no | una biblioteca **ha** libri |
| `Manager` / `Dipendente` | sì, se vale per tutta la durata dell'oggetto | un manager è un dipendente; se il ruolo può cambiare è meglio un attributo "ruolo" (composizione) |
| `Quadrato` / `Rettangolo` modificabile | no | chi usa un `Rettangolo` si aspetta di cambiare la base lasciando invariata l'altezza; un quadrato non può rispettarlo |
