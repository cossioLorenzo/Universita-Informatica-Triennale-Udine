package it.uniud.poo.compiti.compito202509;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Mission: Gestire tutti i tavoli della pizzeria e le operazioni di configurazione
 * Responsabilità: Mantenere l'inventario dei tavoli, gestire gruppi di tavoli,
 *                fornire operazioni di ricerca e prenotazione
 *
 * Stato astratto: Una collezione di tavoli organizzata per numero, più una collezione
 *                di gruppi di tavoli attivi
 *                Map<Integer, Table> per i tavoli singoli
 *                Set<TableGroup> per i gruppi attivi
 *
 * Stato concreto: Due collezioni che mantengono tavoli e gruppi
 *
 * Invarianti di rappresentazione:
 * - tables != null
 * - activeGroups != null
 * - Ogni chiave del map tables è > 0 e corrisponde al numero del tavolo
 * - Non ci sono tavoli null nel map
 * - I gruppi attivi non contengono tavoli inesistenti
 * - Non ci sono sovrapposizioni tra gruppi attivi (stesso tavolo in più gruppi)
 */
public class TableManager {
    private final Map<Integer, Table> tables;
    private final Set<TableGroup> activeGroups;

    /**
     * Costruttore per creare un nuovo gestore tavoli
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Viene creato un nuovo TableManager vuoto
     * - Le collezioni sono inizializzate ma vuote
     */
    public TableManager() {
        this.tables = new HashMap<>();
        this.activeGroups = new HashSet<>();
    }

    /**
     * Aggiunge un tavolo al sistema
     *
     * Precondizioni:
     * - table != null
     * - Non deve esistere già un tavolo con lo stesso numero
     * - Il tavolo non deve essere parte di nessun gruppo attivo
     *
     * Postcondizioni:
     * - Il tavolo è aggiunto al sistema
     * - Il tavolo è disponibile per operazioni di ricerca e prenotazione
     */
    public void addTable(Table table) {
        if (table == null) {
            throw new IllegalArgumentException("Il tavolo non può essere nullo");
        }

        if (tables.containsKey(table.getNumber())) {
            throw new IllegalArgumentException("Esiste già un tavolo con numero: " + table.getNumber());
        }

        tables.put(table.getNumber(), table);
    }

    /**
     * Rimuove un tavolo dal sistema
     *
     * Precondizioni:
     * - tableNumber > 0
     * - Il tavolo deve essere libero
     * - Il tavolo non deve essere parte di nessun gruppo attivo
     *
     * Postcondizioni:
     * - Il tavolo è rimosso dal sistema se esisteva
     * - Restituisce true se rimosso, false se non esisteva
     */
    public boolean removeTable(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }

        Table table = tables.get(tableNumber);
        if (table == null) {
            return false;
        }

        if (table.isOccupied()) {
            throw new IllegalStateException("Non è possibile rimuovere un tavolo occupato");
        }

        // Verifica che non sia parte di gruppi attivi
        boolean isInGroup = activeGroups.stream()
                .anyMatch(group -> group.getTableNumbers().contains(tableNumber));
        if (isInGroup) {
            throw new IllegalStateException("Non è possibile rimuovere un tavolo che fa parte di un gruppo attivo");
        }

        tables.remove(tableNumber);
        return true;
    }

    /**
     * Trova un tavolo per numero
     *
     * Precondizioni:
     * - tableNumber > 0
     *
     * Postcondizioni:
     * - Restituisce Optional.empty() se il tavolo non esiste
     * - Restituisce Optional contenente il tavolo se trovato
     * - Lo stato del manager rimane invariato
     */
    public Optional<Table> findTableByNumber(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }

        return Optional.ofNullable(tables.get(tableNumber));
    }

    /**
     * Trova tavoli disponibili con capacità sufficiente
     *
     * Precondizioni:
     * - requiredCapacity > 0
     *
     * Postcondizioni:
     * - Restituisce una lista di tavoli liberi con capacità >= requiredCapacity
     * - I tavoli sono ordinati per capacità crescente
     * - Lo stato del manager rimane invariato
     */
    public List<Table> findAvailableTables(int requiredCapacity) {
        if (requiredCapacity <= 0) {
            throw new IllegalArgumentException("La capacità richiesta deve essere positiva");
        }

        return tables.values().stream()
                .filter(Table::isFree)
                .filter(table -> table.getCapacity() >= requiredCapacity)
                .filter(table -> !isTableInActiveGroup(table.getNumber()))
                .sorted(Comparator.comparing(Table::getCapacity))
                .collect(Collectors.toList());
    }

    /**
     * Trova tavoli per area
     *
     * Precondizioni:
     * - area != null
     *
     * Postcondizioni:
     * - Restituisce una lista dei tavoli nell'area specificata
     * - I tavoli sono ordinati per numero
     * - Lo stato del manager rimane invariato
     */
    public List<Table> findTablesByArea(TableArea area) {
        if (area == null) {
            throw new IllegalArgumentException("L'area non può essere nulla");
        }

        return tables.values().stream()
                .filter(table -> table.getArea() == area)
                .sorted(Comparator.comparing(Table::getNumber))
                .collect(Collectors.toList());
    }

    /**
     * Filtra i tavoli usando un predicato personalizzato
     *
     * Precondizioni:
     * - predicate != null
     *
     * Postcondizioni:
     * - Restituisce una lista dei tavoli che soddisfano il predicato
     * - I tavoli sono ordinati per numero
     * - Lo stato del manager rimane invariato
     */
    public List<Table> filterTables(Predicate<Table> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Il predicato non può essere nullo");
        }

        return tables.values().stream()
                .filter(predicate)
                .sorted(Comparator.comparing(Table::getNumber))
                .collect(Collectors.toList());
    }

    /**
     * Crea un gruppo di tavoli
     *
     * Precondizioni:
     * - groupName != null && !groupName.trim().isEmpty()
     * - tableNumbers != null && !tableNumbers.isEmpty()
     * - Tutti i tavoli specificati devono esistere e essere liberi
     * - I tavoli non devono essere già parte di altri gruppi attivi
     *
     * Postcondizioni:
     * - Viene creato un nuovo gruppo di tavoli
     * - Il gruppo è aggiunto ai gruppi attivi
     * - I tavoli del gruppo sono occupati come gruppo
     * - Restituisce il gruppo creato
     */
    public TableGroup createTableGroup(String groupName, Set<Integer> tableNumbers) {
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del gruppo non può essere nullo o vuoto");
        }
        if (tableNumbers == null || tableNumbers.isEmpty()) {
            throw new IllegalArgumentException("I numeri dei tavoli non possono essere nulli o vuoti");
        }

        // Verifica che tutti i tavoli esistano
        List<Table> groupTables = tableNumbers.stream()
                .map(tableNumber -> findTableByNumber(tableNumber)
                        .orElseThrow(() -> new IllegalArgumentException("Tavolo " + tableNumber + " non trovato")))
                .collect(Collectors.toList());

        // Verifica che tutti i tavoli siano liberi
        if (!groupTables.stream().allMatch(Table::isFree)) {
            throw new IllegalStateException("Tutti i tavoli del gruppo devono essere liberi");
        }

        // Verifica che nessun tavolo sia già in un gruppo attivo
        if (tableNumbers.stream().anyMatch(this::isTableInActiveGroup)) {
            throw new IllegalStateException("Alcuni tavoli sono già parte di gruppi attivi");
        }

        TableGroup group = new TableGroup(groupName, groupTables.toArray(new Table[0]));
        activeGroups.add(group);
        group.occupy(); // Occupa i tavoli del gruppo

        return group;
    }

    /**
     * Dissolve un gruppo di tavoli
     *
     * Precondizioni:
     * - group != null
     * - Il gruppo deve essere presente nei gruppi attivi
     *
     * Postcondizioni:
     * - Il gruppo è rimosso dai gruppi attivi
     * - I tavoli del gruppo sono liberati
     * - Restituisce true se il gruppo è stato dissolto, false se non era attivo
     */
    public boolean dissolveTableGroup(TableGroup group) {
        if (group == null) {
            throw new IllegalArgumentException("Il gruppo non può essere nullo");
        }

        if (activeGroups.remove(group)) {
            group.free(); // Libera i tavoli del gruppo
            return true;
        }
        return false;
    }

    /**
     * Verifica se un tavolo fa parte di un gruppo attivo
     *
     * Precondizioni:
     * - tableNumber > 0
     *
     * Postcondizioni:
     * - Restituisce true se il tavolo è parte di un gruppo attivo
     * - Lo stato del manager rimane invariato
     */
    public boolean isTableInActiveGroup(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }

        return activeGroups.stream()
                .anyMatch(group -> group.getTableNumbers().contains(tableNumber));
    }

    /**
     * Trova il gruppo attivo contenente un tavolo
     *
     * Precondizioni:
     * - tableNumber > 0
     *
     * Postcondizioni:
     * - Restituisce Optional.empty() se il tavolo non è in nessun gruppo
     * - Restituisce Optional contenente il gruppo se trovato
     * - Lo stato del manager rimane invariato
     */
    public Optional<TableGroup> findActiveGroupByTable(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }

        return activeGroups.stream()
                .filter(group -> group.getTableNumbers().contains(tableNumber))
                .findFirst();
    }

    /**
     * Ottiene tutti i tavoli del sistema
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce una collezione immutabile di tutti i tavoli
     * - Lo stato del manager rimane invariato
     */
    public Collection<Table> getAllTables() {
        return tables.values().stream()
                .collect(Collectors.toUnmodifiableSet());
    }

    /**
     * Ottiene tutti i gruppi attivi
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce un set immutabile dei gruppi attivi
     * - Lo stato del manager rimane invariato
     */
    public Set<TableGroup> getActiveGroups() {
        return Set.copyOf(activeGroups);
    }

    /**
     * Calcola statistiche sull'occupazione dei tavoli
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce un map con statistiche su tavoli liberi, occupati, in gruppi
     * - Lo stato del manager rimane invariato
     */
    public Map<String, Integer> getOccupancyStatistics() {
        long totalTables = tables.size();
        long occupiedTables = tables.values().stream().filter(Table::isOccupied).count();
        long tablesInGroups = activeGroups.stream()
                .flatMap(group -> group.getTableNumbers().stream())
                .distinct()
                .count();

        Map<String, Integer> stats = new HashMap<>();
        stats.put("total", (int) totalTables);
        stats.put("occupied", (int) occupiedTables);
        stats.put("free", (int) (totalTables - occupiedTables));
        stats.put("inGroups", (int) tablesInGroups);
        stats.put("activeGroups", activeGroups.size());

        return stats;
    }

    /**
     * Conta il numero totale di tavoli
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce il numero totale di tavoli, >= 0
     * - Lo stato del manager rimane invariato
     */
    public int getTotalTableCount() {
        return tables.size();
    }

    @Override
    public String toString() {
        Map<String, Integer> stats = getOccupancyStatistics();
        return String.format("TableManager{total=%d, free=%d, occupied=%d, groups=%d}",
                           stats.get("total"), stats.get("free"),
                           stats.get("occupied"), stats.get("activeGroups"));
    }
}