package it.uniud.poo.compiti.compito202509;

import java.time.LocalDateTime;
import java.util.*;

/**
 * Mission: Rappresentare un ordine nel sistema con possibilità di notificare cambiamenti di stato
 * Responsabilità: Gestire i dettagli di un ordine (tavoli, cameriere, pietanze, stato, pagamento)
 *                e notificare gli observer sui cambiamenti di stato
 *
 * Stato astratto: Una tupla (timestamp, tableNumbers, waiter, orderDetails, status, paymentMethod, observers)
 *                dove timestamp è l'orario dell'ordine, tableNumbers è l'insieme dei tavoli coinvolti,
 *                waiter è il cameriere responsabile, orderDetails è la lista dei dettagli,
 *                status è lo stato corrente, paymentMethod è il metodo di pagamento (opzionale),
 *                observers è l'insieme degli observer registrati
 *
 * Stato concreto: Campi privati che memorizzano i valori
 *
 * Invarianti di rappresentazione:
 * - timestamp != null
 * - tableNumbers != null && !tableNumbers.isEmpty() && tutti gli elementi > 0
 * - waiter != null
 * - orderDetails != null && !orderDetails.isEmpty()
 * - status != null
 * - observers != null
 * - se status == PAID allora paymentMethod != null
 */
public class Order {
    private final LocalDateTime timestamp;
    private final Set<Integer> tableNumbers;
    private final Waiter waiter;
    private final List<OrderDetail> orderDetails;
    private OrderStatus status;
    private PaymentMethod paymentMethod;
    private double tip;
    private final Set<OrderStatusObserver> observers;

    /**
     * Costruttore per creare un nuovo ordine
     *
     * Precondizioni:
     * - timestamp != null
     * - tableNumbers != null && !tableNumbers.isEmpty() && tutti gli elementi > 0
     * - waiter != null
     * - orderDetails != null && !orderDetails.isEmpty()
     *
     * Postcondizioni:
     * - Viene creato un nuovo oggetto Order con stato IN_PREPARATION
     * - Gli observer sono inizializzati vuoti
     * - Il paymentMethod è null
     */
    public Order(LocalDateTime timestamp, Set<Integer> tableNumbers, Waiter waiter,
                 List<OrderDetail> orderDetails) {
        if (timestamp == null) {
            throw new IllegalArgumentException("Il timestamp non può essere nullo");
        }
        if (tableNumbers == null || tableNumbers.isEmpty()) {
            throw new IllegalArgumentException("I numeri dei tavoli non possono essere nulli o vuoti");
        }
        if (tableNumbers.stream().anyMatch(table -> table <= 0)) {
            throw new IllegalArgumentException("I numeri dei tavoli devono essere positivi");
        }
        if (waiter == null) {
            throw new IllegalArgumentException("Il cameriere non può essere nullo");
        }
        if (orderDetails == null || orderDetails.isEmpty()) {
            throw new IllegalArgumentException("I dettagli dell'ordine non possono essere nulli o vuoti");
        }

        this.timestamp = timestamp;
        this.tableNumbers = Set.copyOf(tableNumbers);
        this.waiter = waiter;
        this.orderDetails = new ArrayList<>(orderDetails);
        this.status = OrderStatus.IN_PREPARATION;
        this.paymentMethod = null;
        this.tip = 0.0;
        this.observers = new HashSet<>();
    }

    /**
     * Aggiunge un observer per le notifiche di cambiamento stato
     *
     * Precondizioni:
     * - observer != null
     *
     * Postcondizioni:
     * - L'observer è aggiunto alla lista degli observer
     * - Se l'observer era già presente, non viene aggiunto nuovamente
     */
    public void addObserver(OrderStatusObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("L'observer non può essere nullo");
        }
        observers.add(observer);
    }

    /**
     * Rimuove un observer dalla lista delle notifiche
     *
     * Precondizioni:
     * - observer != null
     *
     * Postcondizioni:
     * - L'observer è rimosso dalla lista degli observer
     * - Se l'observer non era presente, non succede nulla
     */
    public void removeObserver(OrderStatusObserver observer) {
        if (observer == null) {
            throw new IllegalArgumentException("L'observer non può essere nullo");
        }
        observers.remove(observer);
    }

    /**
     * Cambia lo stato dell'ordine e notifica gli observer
     *
     * Precondizioni:
     * - newStatus != null
     * - newStatus != status (non può cambiare allo stesso stato)
     *
     * Postcondizioni:
     * - Lo stato dell'ordine è cambiato a newStatus
     * - Tutti gli observer sono stati notificati del cambiamento
     */
    public void changeStatus(OrderStatus newStatus) {
        if (newStatus == null) {
            throw new IllegalArgumentException("Il nuovo stato non può essere nullo");
        }
        if (newStatus == this.status) {
            throw new IllegalArgumentException("Non è possibile cambiare allo stesso stato");
        }

        OrderStatus oldStatus = this.status;
        this.status = newStatus;

        // Notifica tutti gli observer
        notifyObservers(oldStatus, newStatus);
    }

    /**
     * Notifica tutti gli observer del cambiamento di stato
     */
    private void notifyObservers(OrderStatus oldStatus, OrderStatus newStatus) {
        for (OrderStatusObserver observer : observers) {
            observer.onOrderStatusChanged(this, oldStatus, newStatus);
        }
    }

    /**
     * Imposta il metodo di pagamento e cambia lo stato a PAID
     *
     * Precondizioni:
     * - paymentMethod != null
     * - status == SERVED (si può pagare solo dopo che è stato servito)
     *
     * Postcondizioni:
     * - Il metodo di pagamento è impostato
     * - Lo stato è cambiato a PAID
     * - Gli observer sono stati notificati
     */
    public void pay(PaymentMethod paymentMethod) {
        if (paymentMethod == null) {
            throw new IllegalArgumentException("Il metodo di pagamento non può essere nullo");
        }
        if (this.status != OrderStatus.SERVED) {
            throw new IllegalStateException("Non è possibile pagare un ordine non servito");
        }

        this.paymentMethod = paymentMethod;
        changeStatus(OrderStatus.PAID);
    }

    /**
     * Calcola il totale dell'ordine
     *
     * Precondizioni: nessuna
     * Postcondizioni:
     * - Restituisce la somma di tutti i subtotali dei dettagli ordine
     * - Il totale è >= 0
      * - Lo stato dell'oggetto rimane invariato
     */
    public double calculateTotal() {
        return orderDetails.stream()
                          .mapToDouble(OrderDetail::calculateSubtotal)
                          .sum();
    }

    /**
     * Verifica se l'ordine è stato pagato
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce true se status == PAID, false altrimenti
     * - Lo stato dell'oggetto rimane invariato
     */
    public boolean isPaid() {
        return status == OrderStatus.PAID;
    }

    /**
     * Overload di pay che consente di registrare anche la mancia.
     * La mancia viene memorizzata sull'ordine e poi l'ordine viene pagato.
     *
     * Precondizioni:
     * - paymentMethod != null
     * - tip >= 0
     * - status == SERVED
     */
    public void pay(PaymentMethod paymentMethod, double tip) {
        if (tip < 0) {
            throw new IllegalArgumentException("La mancia non può essere negativa");
        }
        if (paymentMethod == null) {
            throw new IllegalArgumentException("Il metodo di pagamento non può essere nullo");
        }
        if (this.status != OrderStatus.SERVED) {
            throw new IllegalStateException("Non è possibile pagare un ordine non servito");
        }

        this.tip = tip;
        // Riusa la logica esistente per impostare il metodo di pagamento e cambiare stato
        pay(paymentMethod);
    }

    /**
     * Restituisce la mancia associata all'ordine (0.0 se non impostata)
     */
    public double getTip() {
        return tip;
    }
    // Getter methods

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il timestamp dell'ordine, != null
     */
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia dei numeri dei tavoli, != null && !isEmpty()
     */
    public Set<Integer> getTableNumbers() {
        return Set.copyOf(tableNumbers);
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il cameriere responsabile, != null
     */
    public Waiter getWaiter() {
        return waiter;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia dei dettagli ordine, != null && !isEmpty()
     */
    public List<OrderDetail> getOrderDetails() {
        return new ArrayList<>(orderDetails);
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce lo stato corrente dell'ordine, != null
     */
    public OrderStatus getStatus() {
        return status;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il metodo di pagamento (può essere null se non ancora pagato)
     */
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Order order = (Order) obj;
        return Objects.equals(timestamp, order.timestamp) &&
               Objects.equals(tableNumbers, order.tableNumbers) &&
               Objects.equals(waiter, order.waiter);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp, tableNumbers, waiter);
    }

    @Override
    public String toString() {
        return String.format("Order{timestamp=%s, tables=%s, waiter=%s, status=%s, total=%.2f}",
                           timestamp, tableNumbers, waiter.getCode(), status, calculateTotal());
    }
}