# 019 - Progettazione e progetto finale: soluzioni

> Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**.

## Risposte alle domande di verifica

1. Il primo descrive una funzione, il secondo una qualità o un vincolo.  
2. Per descriverne il compito servono più frasi o molte congiunzioni; cambia per motivi diversi.  
3. La coesione misura quanto gli elementi di una classe riguardano lo stesso compito; l'accoppiamento quanto le classi dipendono l'una dall'altra.  
4. Per poterlo riusare e provare indipendentemente dall'interfaccia.  
5. Si può cambiare il modo di salvare, anche nei test, senza modificare chi usa l'archivio.  
6. Proseguendo con un elenco vuoto, il primo salvataggio cancellerebbe i dati esistenti.  
7. In `Biblioteca`, con la costante `MASSIMO_PRESTITI`.  
8. Costruire il programma con passi piccoli, ognuno funzionante e verificato.  

## E019.1

Il file `libri.csv` contiene una riga per libro, con il terzo campo vuoto per i disponibili. Il log si trova in `biblioteca.log`. Entrambi nella cartella da cui si avvia il programma.

## E019.2

| Requisito | Realizzazione | Test |
|---|---|---|
| 1 (codice univoco) | `Biblioteca.aggiungi` | `codiceDuplicatoRifiutato` |
| 2 (prestito) | `Biblioteca.presta`, `Libro.presta` | `prestitoRendeIlLibroNonDisponibile`, `libroGiaPrestatoNonSiPrestaDiNuovo` |
| 3 (massimo 3) | `Biblioteca.presta` | `quartoPrestitoRifiutato`, `laRestituzioneLiberaUnPosto` |
| 4 (restituzione) | `Biblioteca.restituisci` | `laRestituzioneLiberaUnPosto`, `restituzioneDiUnLibroDisponibileRifiutata` |
| 5 (elenco) | `Biblioteca.elenco`, `Menu` | nessun test dedicato della visualizzazione |
| 6 (file) | `ArchivioCsv` | `ArchivioCsvTest` |
| 7 (interfaccia testuale) | `Menu` | nessuno (si veda E019.5) |

## E019.3

In `Biblioteca`:

```text
public void rimuovi(String codice) {
    Libro libro = trova(codice);
    if (!libro.isDisponibile()) {
        throw new IllegalStateException("libro in prestito: " + codice);
    }
    libri.remove(codice);
    log.info("rimosso il libro {}", codice);
}
```

Test:

```text
@Test
void rimuoveUnLibroDisponibile() {
    biblioteca.rimuovi("L1");
    assertEquals(3, biblioteca.elenco().size());
}

@Test
void nonRimuoveUnLibroInPrestito() {
    biblioteca.presta("L1", "Anna");
    assertThrows(IllegalStateException.class, () -> biblioteca.rimuovi("L1"));
    assertEquals(4, biblioteca.elenco().size());
}
```

Nel menu si aggiunge la voce `5`, che chiama `modifica(() -> biblioteca.rimuovi(chiedi("Codice")))`.

## E019.4

Una soluzione è restituire una **fotografia** immutabile invece degli oggetti del modello:

```text
public record SchedaLibro(String codice, String titolo, String prestatoA) { }

public List<SchedaLibro> elenco() {
    return libri.values().stream()
            .map(l -> new SchedaLibro(l.getCodice(), l.getTitolo(), l.getPrestatoA()))
            .toList();
}
```

Bisogna adattare `Menu`, `ArchivioLibri` e i test. Per il salvataggio l'archivio può lavorare con le schede; per il caricamento crea oggetti `Libro` nuovi. In alternativa si può fornire a `elenco` una copia di ciascun `Libro`: è meno codice, ma chi riceve le copie potrebbe credere di modificare gli originali.

Con la versione originale, il costruttore `Biblioteca(List<Libro>)` conserva inoltre i riferimenti ricevuti: anche in ingresso conviene copiare.

## E019.5

```text
class ArchivioInMemoria implements ArchivioLibri {
    List<Libro> salvati = new ArrayList<>();
    public List<Libro> carica() { return salvati; }
    public void salva(List<Libro> libri) { salvati = new ArrayList<>(libri); }
}

@Test
void aggiuntaDalMenu() {
    ByteArrayOutputStream uscita = new ByteArrayOutputStream();
    ArchivioInMemoria archivio = new ArchivioInMemoria();
    Scanner input = new Scanner("2\nL1\nEmma\n0\n");

    new Menu(new Biblioteca(), archivio, input,
            new PrintStream(uscita, true, StandardCharsets.UTF_8)).esegui();

    assertEquals(1, archivio.salvati.size());
    assertTrue(uscita.toString(StandardCharsets.UTF_8).contains("Fatto"));
}
```

È possibile perché `Menu` riceve dall'esterno `Scanner`, `PrintStream` e archivio. Per provare il messaggio di salvataggio fallito basta un archivio il cui `salva` lancia `IOException`.

## E019.6

Non esiste un'unica soluzione. Usare i criteri di valutazione della sezione 9 della lezione.
