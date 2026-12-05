package it.uniud.poo.compiti.compito202509;

/**
 * Mission: Rappresentare le aree dove sono collocati i tavoli nella pizzeria
 * Responsabilità: Distinguere tra tavoli interni ed esterni
 *
 * Stato astratto: Insieme di aree {INDOOR, OUTDOOR}
 * Stato concreto: Enum con due costanti
 *
 * Invarianti di rappresentazione:
 * - L'enum contiene esattamente due aree
 * - Ogni area rappresenta una zona fisica distinta della pizzeria
 */
public enum TableArea {
    INDOOR,  // Area interna
    OUTDOOR  // Area esterna
}