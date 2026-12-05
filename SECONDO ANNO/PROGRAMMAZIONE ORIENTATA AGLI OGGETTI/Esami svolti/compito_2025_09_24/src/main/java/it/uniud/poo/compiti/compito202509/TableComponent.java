package it.uniud.poo.compiti.compito202509;

import java.util.Set;

/**
 * Mission: Interfaccia base per il pattern Composite nella gestione dei tavoli
 * Responsabilità: Definire operazioni comuni per tavoli singoli e gruppi di tavoli
 *
 * Stato astratto: Interfaccia che definisce operazioni sui componenti tavolo
 * Stato concreto: N/A (interfaccia)
 *
 * Invarianti di rappresentazione: N/A (interfaccia)
 */
public interface TableComponent {

    /**
     * Ottiene la capacità totale del componente
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce la capacità totale > 0
     * - Per tavoli singoli: la loro capacità
     * - Per gruppi: somma delle capacità dei tavoli componenti
     */
    int getTotalCapacity();

    /**
     * Ottiene i numeri di tutti i tavoli del componente
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce un set con i numeri dei tavoli
     * - Per tavoli singoli: set con un solo elemento
     * - Per gruppi: set con tutti i numeri dei tavoli componenti
     * - Il set non è vuoto
     */
    Set<Integer> getTableNumbers();

    /**
     * Verifica se il componente è completamente libero
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce true se tutti i tavoli del componente sono liberi
     * - Per tavoli singoli: true se il tavolo è libero
     * - Per gruppi: true se tutti i tavoli del gruppo sono liberi
     */
    boolean isFree();

    /**
     * Occupa tutti i tavoli del componente
     *
     * Precondizioni:
     * - Tutti i tavoli del componente devono essere liberi
     *
     * Postcondizioni:
     * - Tutti i tavoli del componente sono occupati
     */
    void occupy();

    /**
     * Libera tutti i tavoli del componente
     *
     * Precondizioni:
     * - Tutti i tavoli del componente devono essere occupati
     *
     * Postcondizioni:
     * - Tutti i tavoli del componente sono liberi
     */
    void free();

    /**
     * Ottiene una descrizione del componente
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce una stringa descrittiva del componente
     */
    String getDescription();
}