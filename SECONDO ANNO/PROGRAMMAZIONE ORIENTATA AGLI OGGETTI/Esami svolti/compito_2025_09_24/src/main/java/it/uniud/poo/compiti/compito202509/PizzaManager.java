package it.uniud.poo.compiti.compito202509;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Mission: Sistema principale di gestione della pizzeria che coordina tutte le operazioni
 * Responsabilità: Orchestrare le operazioni tra menu, tavoli, camerieri e ordini,
 *                fornire le funzionalità principali richieste dal sistema
 *
 * Stato astratto: Un coordinatore che mantiene:
 *                - Menu delle pietanze
 *                - TableManager per gestione tavoli
 *                - Lista dei camerieri
 *                - Lista degli ordini attivi
 *                - Observer per monitorare cambiamenti di stato
 *
 * Stato concreto: Campi che mantengono le componenti del sistema
 *
 * Invarianti di rappresentazione:
 * - menu != null
 * - tableManager != null
 * - waiters != null
 * - orders != null
 * - Tutti i camerieri hanno codici univoci
 * - Ogni ordine ha un cameriere che esiste nella lista waiters
 * - Ogni ordine si riferisce a tavoli che esistono nel tableManager
 */
public class PizzaManager implements OrderStatusObserver {
    private final Menu menu;
    private final TableManager tableManager;
    private final Map<String, Waiter> waiters;
    private final List<Order> orders;

    /**
     * Costruttore per creare il sistema di gestione
     *
     * Precondizioni:
     * - menu != null
     * - tableManager != null
     *
     * Postcondizioni:
     * - Viene creato un nuovo PizzaManager
     * - Le collezioni sono inizializzate
     */
    public PizzaManager(Menu menu, TableManager tableManager) {
        if (menu == null) {
            throw new IllegalArgumentException("Il menu non può essere nullo");
        }
        if (tableManager == null) {
            throw new IllegalArgumentException("Il table manager non può essere nullo");
        }

        this.menu = menu;
        this.tableManager = tableManager;
        this.waiters = new HashMap<>();
        this.orders = new ArrayList<>();
    }

    /**
     * Aggiunge un cameriere al sistema
     *
     * Precondizioni:
     * - waiter != null
     * - Non deve esistere già un cameriere con lo stesso codice
     *
     * Postcondizioni:
     * - Il cameriere è aggiunto al sistema
     * - Il cameriere è disponibile per gestire ordini
     */
    public void addWaiter(Waiter waiter) {
        if (waiter == null) {
            throw new IllegalArgumentException("Il cameriere non può essere nullo");
        }
        if (waiters.containsKey(waiter.getCode())) {
            throw new IllegalArgumentException("Esiste già un cameriere con codice: " + waiter.getCode());
        }

        waiters.put(waiter.getCode(), waiter);
    }

    /**
     * Crea un nuovo ordine
     *
     * Precondizioni:
     * - tableNumbers != null && !tableNumbers.isEmpty()
     * - waiterCode != null && !waiterCode.trim().isEmpty()
     * - orderDetails != null && !orderDetails.isEmpty()
     * - Il cameriere deve esistere nel sistema
     * - Tutti i tavoli devono esistere ed essere disponibili
     *
     * Postcondizioni:
     * - Viene creato un nuovo ordine
     * - L'ordine è aggiunto alla lista degli ordini attivi
     * - I tavoli specificati sono occupati
     * - L'ordine ha questo manager come observer
     * - Restituisce l'ordine creato
     */
    public Order createOrder(Set<Integer> tableNumbers, String waiterCode,
                           List<OrderDetail> orderDetails) {
        if (tableNumbers == null || tableNumbers.isEmpty()) {
            throw new IllegalArgumentException("I numeri dei tavoli non possono essere nulli o vuoti");
        }
        if (waiterCode == null || waiterCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice del cameriere non può essere nullo o vuoto");
        }
        if (orderDetails == null || orderDetails.isEmpty()) {
            throw new IllegalArgumentException("I dettagli dell'ordine non possono essere nulli o vuoti");
        }

        Waiter waiter = waiters.get(waiterCode.trim());
        if (waiter == null) {
            throw new IllegalArgumentException("Cameriere non trovato: " + waiterCode);
        }

        // Verifica che tutti i tavoli esistano e siano liberi
        List<Table> orderTables = tableNumbers.stream()
                .map(tableNumber -> tableManager.findTableByNumber(tableNumber)
                        .orElseThrow(() -> new IllegalArgumentException("Tavolo " + tableNumber + " non trovato")))
                .collect(Collectors.toList());

        if (!orderTables.stream().allMatch(Table::isFree)) {
            throw new IllegalStateException("Alcuni tavoli non sono liberi");
        }

        // Occupa i tavoli
        orderTables.forEach(Table::occupy);

        // Crea l'ordine
        Order order = new Order(LocalDateTime.now(), tableNumbers, waiter, orderDetails);
        order.addObserver(this);
        orders.add(order);

        return order;
    }

    /**
     * Visualizza gli ordini attivi (non ancora pagati)
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce una lista degli ordini non ancora pagati
     * - Gli ordini sono ordinati per timestamp
     * - Lo stato del sistema rimane invariato
     */
    public List<Order> getActiveOrders() {
        return orders.stream()
                .filter(order -> !order.isPaid())
                .sorted(Comparator.comparing(Order::getTimestamp))
                .collect(Collectors.toList());
    }

    /**
     * Calcola il conto per un tavolo o gruppo di tavoli
     *
     * Precondizioni:
     * - tableNumbers != null && !tableNumbers.isEmpty()
     *
     * Postcondizioni:
     * - Restituisce la somma di tutti gli ordini non pagati per i tavoli specificati
     * - Il totale è >= 0
     * - Lo stato del sistema rimane invariato
     */
    public double calculateBill(Set<Integer> tableNumbers) {
        if (tableNumbers == null || tableNumbers.isEmpty()) {
            throw new IllegalArgumentException("I numeri dei tavoli non possono essere nulli o vuoti");
        }

        return orders.stream()
                .filter(order -> !order.isPaid())
                .filter(order -> order.getTableNumbers().stream()
                        .anyMatch(tableNumbers::contains))
                .mapToDouble(Order::calculateTotal)
                .sum();
    }

    /**
     * Ottiene tutti gli ordini non pagati per tavoli specifici
     *
     * Precondizioni:
     * - tableNumbers != null && !tableNumbers.isEmpty()
     *
     * Postcondizioni:
     * - Restituisce una lista degli ordini non pagati per i tavoli specificati
     * - Gli ordini sono ordinati per timestamp
     * - Lo stato del sistema rimane invariato
     */
    public List<Order> getUnpaidOrdersForTables(Set<Integer> tableNumbers) {
        if (tableNumbers == null || tableNumbers.isEmpty()) {
            throw new IllegalArgumentException("I numeri dei tavoli non possono essere nulli o vuoti");
        }

        return orders.stream()
                .filter(order -> !order.isPaid())
                .filter(order -> order.getTableNumbers().stream()
                        .anyMatch(tableNumbers::contains))
                .sorted(Comparator.comparing(Order::getTimestamp))
                .collect(Collectors.toList());
    }

    /**
     * Genera il resoconto serale
     *
     * Precondizioni:
     * - date != null
     *
     * Postcondizioni:
     * - Restituisce un resoconto completo per la data specificata
     * - Include incassi per cameriere, categoria e metodo di pagamento
     * - Include statistiche su tavoli e coperti
     * - Lo stato del sistema rimane invariato
     */
    public EveningReport generateEveningReport(LocalDate date) {
        if (date == null) {
            throw new IllegalArgumentException("La data non può essere nulla");
        }

        // Filtra gli ordini pagati della data specificata
        List<Order> dayOrders = orders.stream()
                .filter(Order::isPaid)
                .filter(order -> order.getTimestamp().toLocalDate().equals(date))
                .collect(Collectors.toList());

        // Calcola incassi per cameriere
        Map<String, Double> revenueByWaiter = dayOrders.stream()
                .collect(Collectors.groupingBy(
                    order -> order.getWaiter().getCode(),
                    Collectors.summingDouble(Order::calculateTotal)
                ));

        // Calcola tavoli serviti per cameriere
        Map<String, Integer> tablesByWaiter = dayOrders.stream()
                .collect(Collectors.groupingBy(
                    order -> order.getWaiter().getCode(),
                    Collectors.collectingAndThen(
                        Collectors.flatMapping(
                            order -> order.getTableNumbers().stream(),
                            Collectors.toSet()
                        ),
                        Set::size
                    )
                ));

        // Calcola coperti per cameriere (stima basata sulla capacità dei tavoli)
        Map<String, Integer> coversByWaiter = dayOrders.stream()
                .collect(Collectors.groupingBy(
                    order -> order.getWaiter().getCode(),
                    Collectors.summingInt(this::estimateCoversForOrder)
                ));

        // Calcola incassi per categoria
        Map<MenuCategory, Double> revenueByCategory = dayOrders.stream()
                .flatMap(order -> order.getOrderDetails().stream())
                .collect(Collectors.groupingBy(
                    detail -> detail.getDish().getCategory(),
                    Collectors.summingDouble(OrderDetail::calculateSubtotal)
                ));

        // Calcola incassi per metodo di pagamento
        Map<PaymentMethod, Double> revenueByPaymentMethod = dayOrders.stream()
                .collect(Collectors.groupingBy(
                    Order::getPaymentMethod,
                    Collectors.summingDouble(Order::calculateTotal)
                ));

    // Calcola mance per cameriere
    Map<String, Double> tipsByWaiter = dayOrders.stream()
        .collect(Collectors.groupingBy(
            order -> order.getWaiter().getCode(),
            Collectors.summingDouble(Order::getTip)
        ));

    double totalTips = tipsByWaiter.values().stream()
        .mapToDouble(Double::doubleValue)
        .sum();

        // Calcola totali
        double totalRevenue = dayOrders.stream()
                .mapToDouble(Order::calculateTotal)
                .sum();

        int totalTables = dayOrders.stream()
                .flatMap(order -> order.getTableNumbers().stream())
                .collect(Collectors.toSet())
                .size();

        int totalCovers = dayOrders.stream()
                .mapToInt(this::estimateCoversForOrder)
                .sum();

        return new EveningReport(
            date,
            Map.copyOf(revenueByWaiter),
            Map.copyOf(tablesByWaiter),
            Map.copyOf(coversByWaiter),
            Map.copyOf(revenueByCategory),
            Map.copyOf(revenueByPaymentMethod),
            Map.copyOf(tipsByWaiter),
            totalTips,
            totalRevenue,
            totalTables,
            totalCovers
        );
    }

    /**
     * Stima il numero di coperti per un ordine basandosi sulla capacità dei tavoli
     */
    private int estimateCoversForOrder(Order order) {
        return order.getTableNumbers().stream()
                .mapToInt(tableNumber -> tableManager.findTableByNumber(tableNumber)
                        .map(Table::getCapacity)
                        .orElse(0))
                .sum();
    }

    /**
     * Trova ordini per cameriere
     *
     * Precondizioni:
     * - waiterCode != null && !waiterCode.trim().isEmpty()
     *
     * Postcondizioni:
     * - Restituisce una lista degli ordini gestiti dal cameriere
     * - Gli ordini sono ordinati per timestamp
     * - Lo stato del sistema rimane invariato
     */
    public List<Order> findOrdersByWaiter(String waiterCode) {
        if (waiterCode == null || waiterCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice del cameriere non può essere nullo o vuoto");
        }

        return orders.stream()
                .filter(order -> order.getWaiter().getCode().equals(waiterCode.trim()))
                .sorted(Comparator.comparing(Order::getTimestamp))
                .collect(Collectors.toList());
    }

    /**
     * Trova ordini per stato
     *
     * Precondizioni:
     * - status != null
     *
     * Postcondizioni:
     * - Restituisce una lista degli ordini con lo stato specificato
     * - Gli ordini sono ordinati per timestamp
     * - Lo stato del sistema rimane invariato
     */
    public List<Order> findOrdersByStatus(OrderStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Lo stato non può essere nullo");
        }

        return orders.stream()
                .filter(order -> order.getStatus() == status)
                .sorted(Comparator.comparing(Order::getTimestamp))
                .collect(Collectors.toList());
    }

    /**
     * Libera i tavoli quando un ordine viene pagato
     */
    @Override
    public void onOrderStatusChanged(Order order, OrderStatus oldStatus, OrderStatus newStatus) {
        if (newStatus == OrderStatus.PAID) {
            // Libera i tavoli dell'ordine
            order.getTableNumbers().forEach(tableNumber -> {
                tableManager.findTableByNumber(tableNumber)
                          .ifPresent(Table::free);
            });
        }
    }

    // Getter methods per accesso alle componenti

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il menu, != null
     */
    public Menu getMenu() {
        return menu;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il table manager, != null
     */
    public TableManager getTableManager() {
        return tableManager;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una collezione immutabile dei camerieri
     */
    public Collection<Waiter> getWaiters() {
        return waiters.values().stream()
                     .collect(Collectors.toUnmodifiableSet());
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia della lista degli ordini
     */
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    /**
     * Trova un cameriere per codice
     *
     * Precondizioni:
     * - waiterCode != null && !waiterCode.trim().isEmpty()
     *
     * Postcondizioni:
     * - Restituisce Optional contenente il cameriere se trovato
     * - Restituisce Optional.empty() se non trovato
     * - Lo stato del sistema rimane invariato
     */
    public Optional<Waiter> findWaiterByCode(String waiterCode) {
        if (waiterCode == null || waiterCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice del cameriere non può essere nullo o vuoto");
        }

        return Optional.ofNullable(waiters.get(waiterCode.trim()));
    }

    @Override
    public String toString() {
        return String.format("PizzaManager{waiters=%d, orders=%d, activeOrders=%d}",
                           waiters.size(), orders.size(), getActiveOrders().size());
    }
}