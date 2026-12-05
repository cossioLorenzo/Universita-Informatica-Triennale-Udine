# Pizza Manager System

Sistema di gestione per pizzeria sviluppato in Java - Compito del 24/09/2025

## Descrizione

Questo progetto implementa un sistema completo per la gestione di una pizzeria che include:

- **Gestione Menu**: Menu dinamico con pietanze organizzate per categoria
- **Gestione Tavoli**: Sistema per tavoli singoli e gruppi di tavoli
- **Gestione Ordini**: Creazione, monitoraggio e pagamento degli ordini
- **Gestione Camerieri**: Assegnazione di zone e monitoraggio delle performance
- **Reporting**: Resoconti serali con statistiche dettagliate

## Struttura del Progetto

```
src/
├── main/
│   ├── java/
│   │   └── it/uniud/poo/compiti/compito202509/
│   │       ├── PizzaManagerMain.java    # Classe principale con esempi
│   │       ├── PizzaManager.java        # Sistema centrale di gestione
│   │       ├── Menu.java                # Gestione menu delle pietanze
│   │       ├── Order.java               # Rappresentazione ordini
│   │       ├── Table.java               # Gestione tavoli
│   │       ├── TableManager.java        # Coordinamento tavoli
│   │       ├── Waiter.java              # Rappresentazione camerieri
│   │       └── [altri file...]
│   └── resources/
└── test/
    ├── java/
    │   └── it/uniud/poo/compiti/compito202509/
    │       └── PizzaManagerTest.java     # Test di base
    └── resources/
```

## Pattern Implementati

- **Factory Pattern**: `DishFactory` per la creazione delle pietanze
- **Composite Pattern**: `TableComponent` per la gestione di tavoli e gruppi
- **Observer Pattern**: `OrderStatusObserver` per le notifiche di stato
- **Strategy Pattern**: Gestione dei metodi di pagamento

## Compilazione ed Esecuzione

### Prerequisiti
- Java 11 o superiore
- Maven 3.6 o superiore

### Compilazione
```bash
mvn compile
```

### Esecuzione
```bash
mvn exec:java
```
oppure:
```bash
mvn exec:java -Dexec.mainClass="it.uniud.poo.compiti.compito202509.PizzaManagerMain"
```

### Test
```bash
mvn test
```

### Pulizia
```bash
mvn clean
```

## Funzionalità Principali

### 1. Gestione Menu
- Organizzazione pietanze per categoria (Pizze, Antipasti, Primi, etc.)
- Disponibilità basata sui giorni della settimana
- Ricerca e filtraggio avanzato
- Statistiche sui prezzi

### 2. Gestione Tavoli
- Tavoli singoli con diverse capacità
- Gruppi di tavoli per eventi speciali
- Gestione stato (libero/occupato)
- Separazione tra area interna ed esterna

### 3. Gestione Ordini
- Creazione ordini con dettagli multipli
- Monitoraggio stato (in preparazione → servito → pagato)
- Calcolo automatico dei totali
- Supporto per più metodi di pagamento

### 4. Reporting
- Resoconto serale completo
- Statistiche per cameriere
- Incassi per categoria
- Analisi metodi di pagamento

## Esempio di Utilizzo

Il file `PizzaManagerMain.java` contiene un esempio completo che dimostra tutte le funzionalità del sistema, inclusi:

- Inizializzazione del sistema con menu e tavoli
- Creazione e gestione degli ordini
- Calcolo dei conti
- Generazione del resoconto serale
- Utilizzo dei pattern di ricerca e filtraggio

## Note di Implementazione

- Uso estensivo di **Java Streams** per operazioni funzionali
- **Immutabilità** delle collezioni restituite dai metodi pubblici
- **Validazione rigorosa** degli input con precondizioni e postcondizioni
- **Gestione degli errori** con eccezioni specifiche
- **Documentazione Javadoc** completa per tutti i metodi pubblici