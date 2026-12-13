# Lezioni Java: stato e attività rimaste

Aggiornamento: 1 dicembre 2026.  

## Ripresa del lavoro su un altro PC

Il lavoro è nel branch `lezioni-java-riordino`, non in `master`.  

```text
git fetch origin
git switch lezioni-java-riordino
git submodule update --init
```

Dopo il controllo, per portare il lavoro in `master`:  

```text
git switch master
git merge lezioni-java-riordino
git push
```

La memoria e i file temporanei di Claude Code restano sul vecchio PC. Le regole da rispettare sono riportate di seguito.  

## Regole di lavoro

- Tutte le lezioni sono di tipo `lezpub`.  
- Configurazione di stile: `005_authoring_gen/05_AI_profiles-cfgs_prpt-gen/cfg-pers_ai.md`. Nella sessione del 1 dicembre non risultava caricata in automatico in Claude Code. Per caricarla si può importare il file in `~/.claude/CLAUDE.md` con una riga composta da `@` seguita dal percorso del file, poi verificare con `/memory`.  
- Prompt per le verifiche: `005_authoring_gen/Insegnam/prompt_generali_insegn.md`.  
- Registro impersonale, anche per gli studenti: niente "tu", niente toni paternalistici.  
- Generare solo file Markdown. PDF, docx e altri formati sono prodotti a mano.  
- Avviso all'inizio di ogni lezione: "Note da esaminare opzionalmente **dopo aver esaurito il libro di testo. Lo studio è basato al 100% sul libro di testo**."  
- Nelle riscritture vanno conservati video e link dei sorgenti.  
- Non modificare `java_esercizi_graduali_semplificato.md` e `program_progress_java.md`.  
- Versione di Java: 21.  
- Argomenti esclusi: JDBC, concorrenza, moduli Java, JavaFX, Spring, REST, Gradle.  

## Struttura di `010_lezioni/`

| Percorso | Contenuto |
|---|---|
| `src_MD/` | lezioni `001`-`019` e `901`, ciascuna con il file `_soluzioni`; documenti `600` e `601` del progetto con assistente AI |
| `095_RECUPERO/src_MD/` | due originali invariati, `java_esercizi_guidati.md`, `java_esercizi_guidati_svolti.md`, cartella `img/` |
| `progetti/` | codice e cartelle dei progetti |
| `_archivio/` | sorgenti sostituiti e vecchie cartelle |

Le risposte alle verifiche sono in `scuola/IV-anno/verifiche/verifiche_complete/`, nei file con suffisso `_risp-studente.md`.  

## Attività rimaste

### Verifiche (priorità alta)

- [ ] Controllare `verifica_PDP_1.docx`, `verifica_PDP_2.docx` e `verifica_PEI.docx`: i commenti tra parentesi accanto alle opzioni rivelano la risposta. Lo stesso testo è nei sorgenti Markdown. Per il PEI potrebbe essere voluto.  
- [ ] Correggere in `soluzioni_standard_C.md`, domanda 11, la motivazione: in `o.equals(p1)` l'argomento `p1` è dichiarato `Punto`; è `o`, l'oggetto su cui si chiama il metodo, a essere dichiarato `Object`. La risposta `false false` è corretta.  
- [ ] Tenere presente che il repository è pubblico: soluzioni e risposte sono accessibili (pubblicazione confermata dal docente).  
- [ ] Il prompt delle verifiche chiede di non numerare le domande. Le verifiche esistenti e i file di risposte hanno invece il titolo "Domanda N": decidere se cambiare.  

### Conformità alla configurazione di stile

Correzioni già applicate a lezioni, esercizi guidati e risposte: URL per esteso con il titolo, due spazi dopo le voci di elenco, tema con sfondo bianco nei diagrammi Mermaid. Alla data indicata, 73 URL distinti su 73 rispondevano con codice 200 (controllati quelli nel testo, esclusi i blocchi di codice; non verificata la pertinenza di ogni pagina).  

- [ ] Controllare la resa dei diagrammi Mermaid. Il tema imposta lo sfondo bianco, ma alcuni programmi di rendering possono ignorarlo e produrre uno sfondo trasparente; i diagrammi non sono stati renderizzati.  
- [ ] Rileggere le lezioni per il registro: il controllo è stato fatto solo con la ricerca di forme in seconda persona negli esercizi guidati, nelle lezioni e nelle risposte.  
- [ ] Controllare la regola sugli elenchi verticali o orizzontali.  
- [ ] Controllare la resa con Pandoc. È stato verificato solo che gli elenchi abbiano la riga vuota necessaria, con un controllo automatico.  
- [ ] Valutare dove aggiungere diagrammi: la configurazione li richiede quando pertinenti.  
- [ ] Controllare la regola di aggiungere URL ai concetti principali alla prima citazione.  

### Contenuti

- [ ] Rileggere le lezioni `001`-`019` e `901`: livello, lunghezza e adeguatezza al quarto anno. La `901` è tratta da un documento più formale, con formule.  
- [ ] Rivedere i documenti `600` e `601`: non sono stati riletti né verificati e non hanno l'avviso sul libro di testo. Il `600` contiene la soluzione e non va distribuito con la traccia. La lezione `019` richiama il `601`.  
- [ ] Esercizi guidati: rileggere per intero. Il confronto con gli originali non è stato una rilettura completa.  
- [ ] Esercizi guidati: decidere un eventuale percorso essenziale in base ai singoli PDP o PEI. Il percorso non equivale automaticamente agli obiettivi minimi.  
- [ ] `E3.8` usa il voto universitario: decidere se cambiare contesto.  
- [ ] I due file degli esercizi guidati vanno modificati insieme. Il programma che li ha generati non è nel repository.  
- [ ] Non distribuire agli studenti i file delle soluzioni insieme alle consegne.  

### Pulizia del repository

- [ ] Decidere se eliminare `_archivio/`. Contiene anche materiale generato in passato; non è stato controllato se includa argomenti esclusi. Alcuni file ignorati da git (per esempio `*_ro.pdf` e le cartelle `step*`) non sono nel repository.  
- [ ] Nella radice c'è `programmazione_progressione_java.md`, con lo stesso titolo di uno degli originali di recupero: non è stato confrontato per intero.  
- [ ] Non inclusi nel commit: `date.txt` e le modifiche locali interne al submodule `005_authoring_gen`, presenti solo sul vecchio PC. Se tra queste ci sono modifiche alla configurazione di stile, vanno salvate dal vecchio PC.  

## Verifiche già eseguite e limiti

- Lezioni `001`-`013` e `018`: file Java completi compilati con `--release 21` ed eseguiti. In `010` due programmi terminano con errore di proposito; esclusi gli avvisi `serial` e `try`.  
- Progetti Maven di `015`, `016`, `017` e `019`: costruiti con Maven 3.10.2, test superati.  
- `014`: provati i principali comandi.  
- `901`: i 25 esempi originali danno l'output dichiarato.  
- Esercizi guidati: 144 esercizi con soluzione; 141 soluzioni in un solo file compilate; 48 output confrontati con gli esempi; 102 casi mirati superati su 51 esercizi; `E15.5`-`E15.7` provati su Linux.  
- Risposte alle verifiche: 108 programmi compilati ed eseguiti; 68 frammenti originali confermano le risposte delle versioni standard.  
- Non sono stati provati tutti i frammenti, i comandi e le soluzioni solo testuali. I comandi per Windows non sono stati provati.  
- Gli script di verifica erano file temporanei e non sono nel repository.  

## Ambiente

- Sul vecchio PC Java 21 è installato senza compilatore; `javac` è la versione 25. Su ogni PC conviene installare il JDK 21 completo.  
- Versioni usate nelle lezioni: Maven 3.10.2, JUnit 6.1.3, SLF4J 2.0.20, Logback 1.6.8. Sono da ricontrollare prima dell'uso in classe.  
- La scelta di SLF4J con Logback è un orientamento diffuso, ricavato soprattutto da blog; non esiste una raccomandazione ufficiale.  
