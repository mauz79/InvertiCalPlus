# InvertiCalPlus 📊⚽

**InvertiCalPlus** è l'evoluzione definitiva del celebre tool per l'analisi statistica delle leghe di Fantacalcio gestite con **FCM (Fantacalcio Manager)**.

Questo software permette di generare report avanzati per rispondere alla domanda che ogni fantallenatore si pone: *"Cosa sarebbe successo se avessi avuto il calendario di un altro?"*. Oltre a questo, introduce nuove metriche per valutare la reale forza delle squadre al netto della fortuna negli accoppiamenti.
Nato come fork del progetto originale [Invertical di Arghami](https://github.com/arghami/invertical), questo software è stato completamente riscritto nel motore grafico e nell'interfaccia per offrire una visione "meritocratica" e statistica profonda della tua lega, con un occhio di riguardo al design moderno.

![Java](https://img.shields.io/badge/Java-Swing-orange.svg)
![Version](https://img.shields.io/badge/release-v1.0-blue.svg)
![License](https://img.shields.io/badge/license-MIT-green.svg)

---

## 🌟 Funzionalità Principali

### 1. Calendari Incrociati (Il Classico)

Calcola i punti che ogni squadra avrebbe ottenuto giocando contro gli avversari di tutte le altre squadre.

* **Matrice completa:** Visualizza i punti virtuali per ogni combinazione calendario/squadra.
* **Analisi Fortuna/Sfortuna:** Calcola lo scostamento tra i punti reali e la media dei punti ottenibili con tutti i calendari possibili.
* **Difficulty Rating:** Individua il calendario oggettivamente più facile e quello più difficile della lega.

### 2. Classifica Normalizzata (Novità "Plus") 🚀

Una classifica "avulsa" che elimina il fattore "avversario di giornata".

* **Performance Index:** Calcola la media punti che una squadra avrebbe fatto affrontando *tutti* gli avversari in ogni singola giornata.
* **Gap Analysis:**
* *"La fortuna è cieca":* Squadre con punti reali molto superiori alla loro performance statistica.
* *"La sfiga ci vede benissimo":* Squadre che hanno raccolto meno di quanto seminato.


* **Dettaglio Giornata:** Analisi approfondita turno per turno con badge colorati per vittorie, pareggi e sconfitte virtuali.

---

## 🧠 La Logica di Calcolo

Il software risponde a tre domande fondamentali per ogni fantallenatore:

### 1. "Come sarebbe finita con il calendario di un altro?" (Calendari Incrociati)
Questa tabella simula il campionato della tua squadra se avesse affrontato la sequenza di avversari di un'altra squadra.
* **Diagonale (Bianco):** È il tuo punteggio reale in campionato.
* **Celle Colorate:** Indicano la differenza tra la simulazione e la realtà.
    * 🟢 **VERDE (Meglio):** Con quel calendario avresti fatto **più punti** del tuo totale reale. *(Significato: Il tuo calendario reale è stato difficile).*
    * 🔴 **ROSSO (Peggio):** Con quel calendario avresti fatto **meno punti** del tuo totale reale. *(Significato: Il tuo calendario reale ti ha favorito).*

### 2. "Chi è la squadra più costante?" (Performance Index)
Oltre alla classifica reale, viene calcolata la **Classifica Normalizzata**.
Ogni giornata, la tua squadra gioca virtualmente contro **tutti gli altri avversari**.
* **Indice Performance:** Viene calcolato sommando, giornata per giornata, la media punti ottenuta contro l'intero roster.
* Questo valore premia la costanza di rendimento indipendentemente dall'avversario di turno.

### 3. Curiosità & Statistiche
Vengono calcolate automaticamente le metriche di fortuna/sfortuna:
* **"La fortuna è cieca":** Squadre con punti reali molto superiori alla loro performance statistica.
* **"La sfiga ci vede benissimo":** Squadre che hanno raccolto meno di quanto seminato (Gap negativo tra Punti Reali e Performance Index).

---

### 3. Skin Grafiche Avanzate 🎨

Il tool supporta nativamente diversi temi grafici per adattarsi al tuo sito web:

* **Maelstrom (Classico):** Lo stile storico, fedele all'originale.
* **AlterRevo:** Design pulito con pillole colorate, ideale per skin chiare.
* **FMS Revo (Authentic):** Riproduzione fedele dello stile "FMS" (Trebuchet MS, bordi rossi/blu, nessuna alternanza righe).
* **Modern:** Un design contemporaneo con effetti *glassmorphism*, ombreggiature, angoli arrotondati e palette colori vivace.
* **Personalizzato:** Possibilità di caricare un file CSS esterno.

---

## 🚀 Istruzioni per l'Uso

### 0. Requisiti
* PC con sistema operativo Windows.
* [Java Runtime Environment (JRE)](https://www.java.com/it/download/) aggiornato (versione 8 o superiore).

### 1. Installazione e Avvio

1. Scarica l'ultima release (file `.zip` o `.jar`).
2. Estrai i file in una cartella.
3. Doppio click sul file **`InvertiCalPlus.bat`** (su Windows) o avvia il file `.jar` da terminale (`java -jar InvertiCalPlus.jar`).

### 2. Configurazione (GUI)

L'interfaccia grafica ti guiderà passo dopo passo:

1. **File Lega (.fcm):** Seleziona il file del database della tua lega.
2. **Cartella Output:** Scegli dove salvare i file HTML/JS generati (solitamente la cartella locale del tuo sito).
3. **Stile Grafico:** Scegli la skin che preferisci dal menu a tendina.
4. **Selezione Competizioni:**
* Scegli la **Competizione** dal menu.
* Scegli il **Girone**.
* Clicca su **Aggiungi (+)** per metterlo in coda di elaborazione.
* *Nota: Puoi aggiungere più gironi/competizioni contemporaneamente.*


5. **Elaborazione:** Clicca sul pulsante bianco **ELABORA TUTTO**.

### 3. Pubblicazione

Il software genererà nella cartella di output:

* `calendarioincrociato.htm` (Viewer principale per gli incroci).
* `classifica_normalizzata.htm` (Viewer per la classifica performance).
* Cartella `incrodet` (Dati JSON e dettagli).
* Cartella `js` e file `incroci.css`.

Carica tutto via FTP sul tuo sito web.

---

## 💾 Dati Elaborati

InvertiCalPlus legge direttamente le tabelle `dati`, `formazioni`, `incontri` e `regole` dal database FCM.
Non modifica in alcun modo il file `.fcm` originale (lettura *read-only*).
Le impostazioni dell'utente (percorsi, skin scelta, competizioni) vengono salvate automaticamente nel file `invertical.properties` per gli utilizzi successivi.

---

## CREDITS & RICONOSCIMENTI

Questo progetto è un fork/evoluzione basato sul lavoro originale di **Arghami**, creatore storico di *InvertiCal*.
Tutto il merito per l'idea originale e l'algoritmo di calcolo degli incroci va a lui.

**InvertiCalPlus** estende il software originale con:

* Interfaccia grafica (GUI) moderna in Java Swing.
* Supporto CSS avanzato e responsivo.
* Nuove metriche statistiche (Classifica Normalizzata).
* Compatibilità migliorata con i nuovi standard web.

Sviluppato e mantenuto da **Mauz79** (2026).

---

*Per segnalare bug o richiedere feature, apri una Issue su questo repository.*