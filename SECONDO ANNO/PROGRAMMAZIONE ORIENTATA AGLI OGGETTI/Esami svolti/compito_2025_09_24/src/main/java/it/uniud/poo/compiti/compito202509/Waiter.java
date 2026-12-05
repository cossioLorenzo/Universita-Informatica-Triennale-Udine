package it.uniud.poo.compiti.compito202509;

import java.util.Objects;
import java.util.Set;

/**
 * Mission: Rappresentare un cameriere del ristorante con le sue informazioni e responsabilità
 * Responsabilità: Mantenere i dati identificativi del cameriere e l'insieme dei tavoli
 *                di cui è responsabile
 *
 * Stato astratto: Una tupla (code, firstName, lastName, assignedTables)
 *                dove code è un identificatore univoco, firstName è il nome,
 *                lastName è il cognome, assignedTables è l'insieme dei numeri
 *                dei tavoli assegnati al cameriere
 *
 * Stato concreto: Campi privati finali che memorizzano i valori
 *
 * Invarianti di rappresentazione:
 * - code != null && !code.trim().isEmpty()
 * - firstName != null && !firstName.trim().isEmpty()
 * - lastName != null && !lastName.trim().isEmpty()
 * - assignedTables != null && !assignedTables.isEmpty()
 * - tutti gli elementi di assignedTables sono > 0
 */
public class Waiter {
    private final String code;
    private final String firstName;
    private final String lastName;
    private final Set<Integer> assignedTables;

    /**
     * Costruttore per creare un nuovo cameriere
     *
     * Precondizioni:
     * - code != null && !code.trim().isEmpty()
     * - firstName != null && !firstName.trim().isEmpty()
     * - lastName != null && !lastName.trim().isEmpty()
     * - assignedTables != null && !assignedTables.isEmpty()
     * - tutti gli elementi di assignedTables sono > 0
     *
     * Postcondizioni:
     * - Viene creato un nuovo oggetto Waiter con i parametri specificati
     * - Tutti i campi sono inizializzati correttamente
     */
    public Waiter(String code, String firstName, String lastName, Set<Integer> assignedTables) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice del cameriere non può essere nullo o vuoto");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome non può essere nullo o vuoto");
        }
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("Il cognome non può essere nullo o vuoto");
        }
        if (assignedTables == null || assignedTables.isEmpty()) {
            throw new IllegalArgumentException("I tavoli assegnati non possono essere nulli o vuoti");
        }
        if (assignedTables.stream().anyMatch(table -> table <= 0)) {
            throw new IllegalArgumentException("I numeri dei tavoli devono essere positivi");
        }

        this.code = code.trim();
        this.firstName = firstName.trim();
        this.lastName = lastName.trim();
        this.assignedTables = Set.copyOf(assignedTables);
    }

    /**
     * Verifica se il cameriere è responsabile di un dato tavolo
     *
     * Precondizioni:
     * - tableNumber > 0
     *
     * Postcondizioni:
     * - Restituisce true se il cameriere è responsabile del tavolo, false altrimenti
     * - Lo stato dell'oggetto rimane invariato
     */
    public boolean isResponsibleForTable(int tableNumber) {
        if (tableNumber <= 0) {
            throw new IllegalArgumentException("Il numero del tavolo deve essere positivo");
        }
        return assignedTables.contains(tableNumber);
    }

    // Getter methods

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il codice del cameriere, != null && !isEmpty()
     */
    public String getCode() {
        return code;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il nome del cameriere, != null && !isEmpty()
     */
    public String getFirstName() {
        return firstName;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il cognome del cameriere, != null && !isEmpty()
     */
    public String getLastName() {
        return lastName;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia dei tavoli assegnati, != null && !isEmpty()
     */
    public Set<Integer> getAssignedTables() {
        return Set.copyOf(assignedTables);
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il nome completo del cameriere
     */
    public String getFullName() {
        return firstName + " " + lastName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Waiter waiter = (Waiter) obj;
        return Objects.equals(code, waiter.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return String.format("Waiter{code='%s', name='%s %s', tables=%s}",
                           code, firstName, lastName, assignedTables);
    }
}