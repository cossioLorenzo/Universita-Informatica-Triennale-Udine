package it.uniud.poo.compiti.compito202509;

import java.util.Objects;

/**
 * Mission: Rappresentare un tavolo della pizzeria con le sue caratteristiche fisiche
 * Responsabilità: Mantenere informazioni su numero, capacità, area e stato del tavolo
 *
 * Stato astratto: Una tupla (number, capacity, area, isOccupied)
 *                dove number è l'identificatore univoco del tavolo > 0,
 *                capacity è il numero di coperti > 0,
 *                area indica se è interno o esterno,
 *                isOccupied indica se il tavolo è attualmente occupato
 *
 * Stato concreto: Campi privati che memorizzano i valori
 *
 * Invarianti di rappresentazione:
 * - number > 0
 * - capacity > 0
 * - area != null
 * - per tavoli interni: 2 <= capacity <= 8
 * - per tavoli esterni: 2 <= capacity <= 6
 */
public class Table {
    private final int number;
    private final int capacity;
    private final TableArea area;
    private boolean isOccupied;

    /**
     * Costruttore per creare un nuovo tavolo
     *
     * Precondizioni:
     * - number > 0
     * - capacity > 0
     * - area != null
     * - se area == INDOOR allora 2 <= capacity <= 8
     * - se area == OUTDOOR allora 2 <= capacity <= 6
     *
     * Postcondizioni:
     * - Viene creato un nuovo oggetto Table con i parametri specificati
     * - Il tavolo è inizialmente libero (isOccupied = false)
     */
    public Table(int number, int capacity, TableArea area) {
        if (number <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("La capacità del tavolo deve essere positiva");
        }
        if (area == null) {
            throw new IllegalArgumentException("L'area del tavolo non può essere nulla");
        }

        validateCapacityForArea(capacity, area);

        this.number = number;
        this.capacity = capacity;
        this.area = area;
        this.isOccupied = false;
    }

    /**
     * Valida che la capacità sia appropriata per l'area del tavolo
     */
    private void validateCapacityForArea(int capacity, TableArea area) {
        switch (area) {
            case INDOOR:
                if (capacity < 2 || capacity > 8) {
                    throw new IllegalArgumentException("Capacità per tavoli interni deve essere tra 2 e 8");
                }
                break;
            case OUTDOOR:
                if (capacity < 2 || capacity > 6) {
                    throw new IllegalArgumentException("Capacità per tavoli esterni deve essere tra 2 e 6");
                }
                break;
        }
    }

    /**
     * Occupa il tavolo
     *
     * Precondizioni:
     * - Il tavolo deve essere libero (!isOccupied)
     *
     * Postcondizioni:
     * - isOccupied = true
     */
    public void occupy() {
        if (isOccupied) {
            throw new IllegalStateException("Il tavolo " + number + " è già occupato");
        }
        this.isOccupied = true;
    }

    /**
     * Libera il tavolo
     *
     * Precondizioni:
     * - Il tavolo deve essere occupato (isOccupied)
     *
     * Postcondizioni:
     * - isOccupied = false
     */
    public void free() {
        if (!isOccupied) {
            throw new IllegalStateException("Il tavolo " + number + " è già libero");
        }
        this.isOccupied = false;
    }

    // Getter methods

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il numero del tavolo, > 0
     */
    public int getNumber() {
        return number;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce la capacità del tavolo, > 0
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce l'area del tavolo, != null
     */
    public TableArea getArea() {
        return area;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce true se il tavolo è occupato, false altrimenti
     */
    public boolean isOccupied() {
        return isOccupied;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce true se il tavolo è libero, false altrimenti
     */
    public boolean isFree() {
        return !isOccupied;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Table table = (Table) obj;
        return number == table.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(number);
    }

    @Override
    public String toString() {
        return String.format("Table{number=%d, capacity=%d, area=%s, occupied=%s}",
                           number, capacity, area, isOccupied);
    }
}