package it.uniud.poo.compiti.compito202509;

/**
 * Mission: Rappresentare le modalità di pagamento accettate dalla pizzeria
 * Responsabilità: Fornire un insieme controllato di metodi di pagamento
 *
 * Stato astratto: Insieme di modalità {CASH, CARD, MEAL_VOUCHERS}
 * Stato concreto: Enum con tre costanti
 *
 * Invarianti di rappresentazione:
 * - L'enum contiene esattamente tre modalità
 * - Ogni modalità rappresenta un metodo di pagamento mutuamente esclusivo
 */
public enum PaymentMethod {
    CASH,         // Contanti
    CARD,         // Carta
    MEAL_VOUCHERS // Buoni pasto
}