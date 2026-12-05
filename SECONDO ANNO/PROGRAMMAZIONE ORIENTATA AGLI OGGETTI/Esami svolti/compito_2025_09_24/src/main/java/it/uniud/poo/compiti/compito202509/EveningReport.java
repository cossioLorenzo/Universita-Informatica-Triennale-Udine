package it.uniud.poo.compiti.compito202509;

import java.time.LocalDate;
import java.util.Map;

/**
 * Mission: Rappresentare il resoconto serale con tutti i dati aggregati
 * Responsabilità: Contenere le statistiche della serata per ogni cameriere
 *
 * Stato astratto: Un record immutabile con i dati del resoconto serale
 *                (date, revenueByWaiter, tablesByWaiter, coversByWaiter,
 *                 revenueByCategory, revenueByPaymentMethod)
 *
 * Stato concreto: Campi finali che memorizzano i dati aggregati
 *
 * Invarianti di rappresentazione:
 * - date != null
 * - revenueByWaiter != null
 * - tablesByWaiter != null
 * - coversByWaiter != null
 * - revenueByCategory != null
 * - revenueByPaymentMethod != null
 * - Tutti i valori numerici sono >= 0
 */
public record EveningReport(
    LocalDate date,
    Map<String, Double> revenueByWaiter,
    Map<String, Integer> tablesByWaiter,
    Map<String, Integer> coversByWaiter,
    Map<MenuCategory, Double> revenueByCategory,
    Map<PaymentMethod, Double> revenueByPaymentMethod,
    Map<String, Double> tipsByWaiter,
    double totalTips,
    double totalRevenue,
    int totalTables,
    int totalCovers
) {

    /**
     * Costruttore compatto con validazioni
     *
     * Precondizioni:
     * - date != null
     * - revenueByWaiter != null
     * - tablesByWaiter != null
     * - coversByWaiter != null
     * - revenueByCategory != null
     * - revenueByPaymentMethod != null
     * - totalRevenue >= 0
     * - totalTables >= 0
     * - totalCovers >= 0
     *
     * Postcondizioni:
     * - Viene creato un nuovo record EveningReport immutabile
     * - Tutti i campi sono inizializzati e validati
     */
    public EveningReport {
        if (date == null) {
            throw new IllegalArgumentException("La data non può essere nulla");
        }
        if (revenueByWaiter == null) {
            throw new IllegalArgumentException("Gli incassi per cameriere non possono essere nulli");
        }
        if (tablesByWaiter == null) {
            throw new IllegalArgumentException("I tavoli per cameriere non possono essere nulli");
        }
        if (coversByWaiter == null) {
            throw new IllegalArgumentException("I coperti per cameriere non possono essere nulli");
        }
        if (revenueByCategory == null) {
            throw new IllegalArgumentException("Gli incassi per categoria non possono essere nulli");
        }
        if (revenueByPaymentMethod == null) {
            throw new IllegalArgumentException("Gli incassi per metodo di pagamento non possono essere nulli");
        }
        if (totalRevenue < 0) {
            throw new IllegalArgumentException("L'incasso totale non può essere negativo");
        }
        if (totalTables < 0) {
            throw new IllegalArgumentException("Il numero totale di tavoli non può essere negativo");
        }
        if (totalCovers < 0) {
            throw new IllegalArgumentException("Il numero totale di coperti non può essere negativo");
        }

        // Crea copie immutabili delle mappe
        revenueByWaiter = Map.copyOf(revenueByWaiter);
        tablesByWaiter = Map.copyOf(tablesByWaiter);
        coversByWaiter = Map.copyOf(coversByWaiter);
        revenueByCategory = Map.copyOf(revenueByCategory);
        revenueByPaymentMethod = Map.copyOf(revenueByPaymentMethod);
        tipsByWaiter = Map.copyOf(tipsByWaiter);
    }
}