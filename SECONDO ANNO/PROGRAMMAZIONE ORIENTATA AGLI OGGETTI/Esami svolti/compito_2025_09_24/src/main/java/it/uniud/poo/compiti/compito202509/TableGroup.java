package it.uniud.poo.compiti.compito202509;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Mission: Implementazione composite del pattern Composite per gruppi di tavoli
 * Responsabilità: Gestire un gruppo di componenti tavolo come un'unica entità
 *
 * Stato astratto: Una collezione di componenti tavolo che possono essere tavoli singoli o altri gruppi
 * Stato concreto: Una lista di TableComponent
 *
 * Invarianti di rappresentazione:
 * - components != null && !components.isEmpty()
 * - Tutti gli elementi di components != null
 * - Non ci sono tavoli duplicati nel gruppo (stesso numero)
 * - Non ci sono riferimenti circolari nella gerarchia
 */
public class TableGroup implements TableComponent {
    private final List<TableComponent> components;
    private final String groupName;

    /**
     * Costruttore per creare un gruppo di tavoli
     *
     * Precondizioni:
     * - groupName != null && !groupName.trim().isEmpty()
     * - components != null && !components.isEmpty()
     * - Tutti gli elementi di components != null
     * - Non ci sono tavoli duplicati nel gruppo
     *
     * Postcondizioni:
     * - Viene creato un nuovo gruppo con i componenti specificati
     * - Il gruppo ha un nome identificativo
     */
    public TableGroup(String groupName, List<TableComponent> components) {
        if (groupName == null || groupName.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome del gruppo non può essere nullo o vuoto");
        }
        if (components == null || components.isEmpty()) {
            throw new IllegalArgumentException("I componenti del gruppo non possono essere nulli o vuoti");
        }
        if (components.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("Nessun componente del gruppo può essere nullo");
        }

        // Verifica che non ci siano tavoli duplicati
        Set<Integer> allTableNumbers = components.stream()
                .flatMap(component -> component.getTableNumbers().stream())
                .collect(Collectors.toSet());

        long totalTables = components.stream()
                .mapToLong(component -> component.getTableNumbers().size())
                .sum();

        if (allTableNumbers.size() != totalTables) {
            throw new IllegalArgumentException("Il gruppo contiene tavoli duplicati");
        }

        this.groupName = groupName.trim();
        this.components = new ArrayList<>(components);
    }

    /**
     * Costruttore di convenienza per creare un gruppo da tavoli singoli
     *
     * Precondizioni:
     * - groupName != null && !groupName.trim().isEmpty()
     * - tables != null && !tables.isEmpty()
     * - Tutti gli elementi di tables != null
     * - Non ci sono tavoli duplicati
     *
     * Postcondizioni:
     * - Viene creato un nuovo gruppo con i tavoli specificati
     * - Ogni tavolo è wrappato in un SingleTable
     */
    public TableGroup(String groupName, Table... tables) {
        this(groupName, Arrays.stream(tables)
                             .map(SingleTable::new)
                             .collect(Collectors.toList()));
    }

    @Override
    public int getTotalCapacity() {
        return components.stream()
                        .mapToInt(TableComponent::getTotalCapacity)
                        .sum();
    }

    @Override
    public Set<Integer> getTableNumbers() {
        return components.stream()
                        .flatMap(component -> component.getTableNumbers().stream())
                        .collect(Collectors.toUnmodifiableSet());
    }

    @Override
    public boolean isFree() {
        return components.stream()
                        .allMatch(TableComponent::isFree);
    }

    @Override
    public void occupy() {
        // Verifica prima che tutti i componenti siano liberi
        if (!isFree()) {
            throw new IllegalStateException("Non tutti i tavoli del gruppo '" + groupName + "' sono liberi");
        }

        // Occupa tutti i componenti
        components.forEach(TableComponent::occupy);
    }

    @Override
    public void free() {
        // Verifica prima che tutti i componenti siano occupati
        boolean allOccupied = components.stream()
                                       .noneMatch(TableComponent::isFree);
        if (!allOccupied) {
            throw new IllegalStateException("Non tutti i tavoli del gruppo '" + groupName + "' sono occupati");
        }

        // Libera tutti i componenti
        components.forEach(TableComponent::free);
    }

    @Override
    public String getDescription() {
        String tableNumbers = getTableNumbers().stream()
                                              .map(String::valueOf)
                                              .sorted()
                                              .collect(Collectors.joining(", "));

        return String.format("Gruppo '%s': tavoli [%s] (%d coperti totali)",
                           groupName, tableNumbers, getTotalCapacity());
    }

    /**
     * Aggiunge un componente al gruppo
     *
     * Precondizioni:
     * - component != null
     * - Il componente non deve contenere tavoli già presenti nel gruppo
     *
     * Postcondizioni:
     * - Il componente è aggiunto al gruppo
     * - La capacità totale e i numeri dei tavoli sono aggiornati
     */
    public void addComponent(TableComponent component) {
        if (component == null) {
            throw new IllegalArgumentException("Il componente non può essere nullo");
        }

        Set<Integer> existingNumbers = getTableNumbers();
        Set<Integer> newNumbers = component.getTableNumbers();

        if (existingNumbers.stream().anyMatch(newNumbers::contains)) {
            throw new IllegalArgumentException("Il componente contiene tavoli già presenti nel gruppo");
        }

        components.add(component);
    }

    /**
     * Rimuove un componente dal gruppo
     *
     * Precondizioni:
     * - component != null
     * - Il gruppo deve avere più di un componente dopo la rimozione
     *
     * Postcondizioni:
     * - Il componente è rimosso dal gruppo se presente
     * - Restituisce true se il componente è stato rimosso, false altrimenti
     */
    public boolean removeComponent(TableComponent component) {
        if (component == null) {
            throw new IllegalArgumentException("Il componente non può essere nullo");
        }
        if (components.size() <= 1) {
            throw new IllegalStateException("Il gruppo deve avere almeno un componente");
        }

        return components.remove(component);
    }

    /**
     * Ottiene una copia della lista dei componenti
     *
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia immutabile dei componenti
     */
    public List<TableComponent> getComponents() {
        return List.copyOf(components);
    }

    /**
     * Ottiene il nome del gruppo
     *
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il nome del gruppo, != null && !isEmpty()
     */
    public String getGroupName() {
        return groupName;
    }

    /**
     * Conta il numero di componenti nel gruppo
     *
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il numero di componenti, > 0
     */
    public int getComponentCount() {
        return components.size();
    }

    @Override
    public String toString() {
        return getDescription();
    }
}