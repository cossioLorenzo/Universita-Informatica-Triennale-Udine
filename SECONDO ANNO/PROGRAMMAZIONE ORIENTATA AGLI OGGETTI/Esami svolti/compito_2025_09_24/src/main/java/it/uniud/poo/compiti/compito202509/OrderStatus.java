package it.uniud.poo.compiti.compito202509;

/**
 * Mission: Rappresentare gli stati possibili di un ordine nel sistema
 * Responsabilità: Fornire un insieme finito e controllato di stati per gli ordini
 *
 * Stato astratto: Insieme di valori {IN_PREPARATION, SERVED, PAID}
 * Stato concreto: Enum con tre costanti
 *
 * Invarianti di rappresentazione:
 * - L'enum contiene esattamente tre valori
 * - Ogni valore rappresenta uno stato mutuamente esclusivo
 */
public enum OrderStatus {
    IN_PREPARATION, // Ordine in preparazione
    SERVED,        // Ordine servito al tavolo
    PAID          // Ordine pagato
}