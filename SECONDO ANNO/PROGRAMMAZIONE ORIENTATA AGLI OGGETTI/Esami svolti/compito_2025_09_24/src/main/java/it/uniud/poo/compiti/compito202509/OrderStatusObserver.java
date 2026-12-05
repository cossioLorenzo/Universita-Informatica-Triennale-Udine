package it.uniud.poo.compiti.compito202509;

/**
 * Mission: Interfaccia per implementare il pattern Observer sui cambiamenti di stato degli ordini
 * Responsabilità: Definire il contratto per ricevere notifiche sui cambiamenti di stato degli ordini
 *
 * Stato astratto: Interfaccia funzionale che definisce un metodo di callback
 * Stato concreto: N/A (interfaccia)
 *
 * Invarianti di rappresentazione: N/A (interfaccia)
 */
public interface OrderStatusObserver {

    /**
     * Metodo chiamato quando lo stato di un ordine cambia
     *
     * Precondizioni:
     * - order != null
     * - oldStatus != null
     * - newStatus != null
     * - oldStatus != newStatus
     *
     * Postcondizioni:
     * - L'observer ha ricevuto la notifica del cambiamento di stato
     */
    void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus);
}