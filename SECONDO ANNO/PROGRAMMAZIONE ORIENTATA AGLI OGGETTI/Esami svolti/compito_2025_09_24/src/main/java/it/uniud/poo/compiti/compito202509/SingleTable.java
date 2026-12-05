package it.uniud.poo.compiti.compito202509;

import java.util.Set;

/**
 * Mission: Implementazione leaf del pattern Composite per tavoli singoli
 * Responsabilità: Rappresentare un singolo tavolo nel pattern Composite
 *
 * Stato astratto: Un wrapper per un oggetto Table che implementa TableComponent
 * Stato concreto: Un riferimento a un oggetto Table
 *
 * Invarianti di rappresentazione:
 * - table != null
 */
public class SingleTable implements TableComponent {
    private final Table table;

    /**
     * Costruttore per creare un componente tavolo singolo
     *
     * Precondizioni:
     * - table != null
     *
     * Postcondizioni:
     * - Viene creato un nuovo componente che wrappa il tavolo
     */
    public SingleTable(Table table) {
        if (table == null) {
            throw new IllegalArgumentException("Il tavolo non può essere nullo");
        }
        this.table = table;
    }

    @Override
    public int getTotalCapacity() {
        return table.getCapacity();
    }

    @Override
    public Set<Integer> getTableNumbers() {
        return Set.of(table.getNumber());
    }

    @Override
    public boolean isFree() {
        return table.isFree();
    }

    @Override
    public void occupy() {
        table.occupy();
    }

    @Override
    public void free() {
        table.free();
    }

    @Override
    public String getDescription() {
        return String.format("Tavolo %d (%d coperti, %s)",
                           table.getNumber(), table.getCapacity(),
                           table.getArea().toString().toLowerCase());
    }

    /**
     * Ottiene il tavolo wrappato
     *
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il tavolo, != null
     */
    public Table getTable() {
        return table;
    }

    @Override
    public String toString() {
        return getDescription();
    }
}