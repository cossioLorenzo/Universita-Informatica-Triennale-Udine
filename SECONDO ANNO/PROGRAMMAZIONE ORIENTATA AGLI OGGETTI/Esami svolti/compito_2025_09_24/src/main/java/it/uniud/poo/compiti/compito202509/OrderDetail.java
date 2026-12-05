package it.uniud.poo.compiti.compito202509;

import java.util.Objects;

/**
 * Mission: Rappresentare il dettaglio di una pietanza all'interno di un ordine
 * Responsabilità: Mantenere l'associazione tra una pietanza e la quantità ordinata,
 *                fornendo il calcolo del subtotale
 *
 * Stato astratto: Una tupla (dish, quantity) dove dish è la pietanza ordinata
 *                e quantity è la quantità richiesta > 0
 *
 * Stato concreto: Campi privati finali che memorizzano i valori
 *
 * Invarianti di rappresentazione:
 * - dish != null
 * - quantity > 0
 */
public class OrderDetail {
    private final Dish dish;
    private final int quantity;

    /**
     * Costruttore per creare un dettaglio ordine
     *
     * Precondizioni:
     * - dish != null
     * - quantity > 0
     *
     * Postcondizioni:
     * - Viene creato un nuovo oggetto OrderDetail con i parametri specificati
     * - Tutti i campi sono inizializzati correttamente
     */
    public OrderDetail(Dish dish, int quantity) {
        if (dish == null) {
            throw new IllegalArgumentException("La pietanza non può essere nulla");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("La quantità deve essere positiva");
        }

        this.dish = dish;
        this.quantity = quantity;
    }

    /**
     * Calcola il subtotale per questo dettaglio ordine
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce il subtotale calcolato come dish.getPrice() * quantity
     * - Il subtotale è >= 0
     * - Lo stato dell'oggetto rimane invariato
     */
    public double calculateSubtotal() {
        return dish.getPrice() * quantity;
    }

    // Getter methods

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce la pietanza, != null
     */
    public Dish getDish() {
        return dish;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce la quantità, > 0
     */
    public int getQuantity() {
        return quantity;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OrderDetail that = (OrderDetail) obj;
        return quantity == that.quantity && Objects.equals(dish, that.dish);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dish, quantity);
    }

    @Override
    public String toString() {
        return String.format("OrderDetail{dish=%s, quantity=%d, subtotal=%.2f}",
                           dish.getName(), quantity, calculateSubtotal());
    }
}