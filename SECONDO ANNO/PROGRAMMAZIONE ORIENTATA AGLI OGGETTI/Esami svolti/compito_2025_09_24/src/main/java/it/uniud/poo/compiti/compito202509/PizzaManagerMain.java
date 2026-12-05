package it.uniud.poo.compiti.compito202509;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;

/**
 * Classe Main dimostrativa per il sistema PizzaManager
 * Illustra l'utilizzo di tutte le funzionalità principali del sistema
 */
public class PizzaManagerMain {

    public static void main(String[] args) {
        System.out.println("=== SISTEMA PIZZA MANAGER ===\n");

        // Inizializzazione del sistema
        PizzaManager pizzaManager = initializePizzaManager();

        // Esempi di utilizzo delle operazioni principali
        System.out.println("1. CREAZIONE E GESTIONE ORDINI");
        demonstrateOrderManagement(pizzaManager);

        System.out.println("\n2. VISUALIZZAZIONE ORDINI ATTIVI");
        demonstrateActiveOrders(pizzaManager);

        System.out.println("\n3. CALCOLO CONTI");
        demonstrateBillCalculation(pizzaManager);

        System.out.println("\n4. GESTIONE GRUPPI DI TAVOLI");
        demonstrateTableGroups(pizzaManager);

        System.out.println("\n5. RESOCONTO SERALE");
        demonstrateEveningReport(pizzaManager);

        System.out.println("\n6. RICERCHE E FILTRI");
        demonstrateSearchAndFilters(pizzaManager);
    }

    /**
     * Inizializza il sistema con dati di esempio
     */
    private static PizzaManager initializePizzaManager() {
        System.out.println("Inizializzazione sistema...");

        // Crea il menu utilizzando il Factory pattern
        Menu menu = createSampleMenu();
        System.out.println("✓ Menu creato con " + menu.getTotalDishCount() + " pietanze");

        // Crea il gestore tavoli
        TableManager tableManager = createTableManager();
        System.out.println("✓ Configurati " + tableManager.getTotalTableCount() + " tavoli");

        // Crea il sistema principale
        PizzaManager pizzaManager = new PizzaManager(menu, tableManager);

        // Aggiunge i camerieri
        addWaiters(pizzaManager);
        System.out.println("✓ Aggiunti " + pizzaManager.getWaiters().size() + " camerieri");

        System.out.println("Sistema inizializzato con successo!\n");
        return pizzaManager;
    }

    /**
     * Crea un menu di esempio utilizzando il DishFactory
     */
    private static Menu createSampleMenu() {
        Menu menu = new Menu();

        // Pizze (sempre disponibili)
        menu.addDish(DishFactory.createPizza("P001", "Margherita", "Pomodoro, mozzarella, basilico", 8.50));
        menu.addDish(DishFactory.createPizza("P002", "Quattro Stagioni", "Pomodoro, mozzarella, funghi, prosciutto, olive", 12.00));
        menu.addDish(DishFactory.createPizza("P003", "Diavola", "Pomodoro, mozzarella, salame piccante", 10.50));

        // Antipasti
        menu.addDish(DishFactory.createAppetizer("A001", "Bruschette", "Pane tostato con pomodoro e basilico", 6.00));
        menu.addDish(DishFactory.createAppetizer("A002", "Antipasto misto", "Salumi e formaggi locali", 15.00));

        // Primi piatti
        menu.addDish(DishFactory.createFirstCourse("PR001", "Spaghetti Carbonara", "Uova, guanciale, pecorino", 11.00));
        menu.addDish(DishFactory.createFirstCourse("PR002", "Risotto ai funghi", "Riso carnaroli con porcini", 13.00));

        // Secondi di carne
        menu.addDish(DishFactory.createMeatCourse("C001", "Bistecca alla griglia", "Taglio di manzo 300g", 18.00));

        // Specialità di pesce (solo weekend)
        Set<DayOfWeek> weekendDays = Set.of(DayOfWeek.FRIDAY, DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);
        menu.addDish(DishFactory.createFishSpecialty("F001", "Branzino in crosta", "Branzino con erbe", 22.00, weekendDays));

        // Contorni
        menu.addDish(DishFactory.createSideDish("CO001", "Insalata mista", "Verdure fresche di stagione", 5.50));
        menu.addDish(DishFactory.createSideDish("CO002", "Patate al forno", "Con rosmarino", 4.50));

        // Dolci
        menu.addDish(DishFactory.createDessert("D001", "Tiramisu", "Ricetta della casa", 6.50));
        menu.addDish(DishFactory.createDessert("D002", "Panna cotta", "Con frutti di bosco", 5.50));

        // Bevande
        menu.addDish(DishFactory.createBeverage("B001", "Coca Cola", "Lattina 33cl", 3.00));
        menu.addDish(DishFactory.createBeverage("B002", "Birra media", "Birra alla spina", 4.50));
        menu.addDish(DishFactory.createBeverage("B003", "Acqua naturale", "Bottiglia 1L", 2.50));

        return menu;
    }

    /**
     * Configura i tavoli della pizzeria secondo le specifiche
     */
    private static TableManager createTableManager() {
        TableManager manager = new TableManager();

        // 15 tavoli interni (2-8 coperti)
        manager.addTable(new Table(1, 2, TableArea.INDOOR));
        manager.addTable(new Table(2, 2, TableArea.INDOOR));
        manager.addTable(new Table(3, 4, TableArea.INDOOR));
        manager.addTable(new Table(4, 4, TableArea.INDOOR));
        manager.addTable(new Table(5, 4, TableArea.INDOOR));
        manager.addTable(new Table(6, 4, TableArea.INDOOR));
        manager.addTable(new Table(7, 6, TableArea.INDOOR));
        manager.addTable(new Table(8, 6, TableArea.INDOOR));
        manager.addTable(new Table(9, 6, TableArea.INDOOR));
        manager.addTable(new Table(10, 8, TableArea.INDOOR));
        manager.addTable(new Table(11, 8, TableArea.INDOOR));
        manager.addTable(new Table(12, 8, TableArea.INDOOR));
        manager.addTable(new Table(13, 4, TableArea.INDOOR));
        manager.addTable(new Table(14, 6, TableArea.INDOOR));
        manager.addTable(new Table(15, 2, TableArea.INDOOR));

        // 10 tavoli esterni (2-6 coperti)
        manager.addTable(new Table(16, 2, TableArea.OUTDOOR));
        manager.addTable(new Table(17, 2, TableArea.OUTDOOR));
        manager.addTable(new Table(18, 4, TableArea.OUTDOOR));
        manager.addTable(new Table(19, 4, TableArea.OUTDOOR));
        manager.addTable(new Table(20, 4, TableArea.OUTDOOR));
        manager.addTable(new Table(21, 6, TableArea.OUTDOOR));
        manager.addTable(new Table(22, 6, TableArea.OUTDOOR));
        manager.addTable(new Table(23, 6, TableArea.OUTDOOR));
        manager.addTable(new Table(24, 2, TableArea.OUTDOOR));
        manager.addTable(new Table(25, 4, TableArea.OUTDOOR));

        return manager;
    }

    /**
     * Aggiunge i camerieri al sistema
     */
    private static void addWaiters(PizzaManager pizzaManager) {
        // 6 camerieri con le loro zone di competenza
        pizzaManager.addWaiter(new Waiter("W001", "Mario", "Rossi", Set.of(1, 2, 3, 4, 16, 17)));
        pizzaManager.addWaiter(new Waiter("W002", "Lucia", "Bianchi", Set.of(5, 6, 7, 8, 18, 19)));
        pizzaManager.addWaiter(new Waiter("W003", "Marco", "Verdi", Set.of(9, 10, 11, 20, 21)));
        pizzaManager.addWaiter(new Waiter("W004", "Anna", "Neri", Set.of(12, 13, 14, 22, 23)));
        pizzaManager.addWaiter(new Waiter("W005", "Giuseppe", "Ferrari", Set.of(15, 24, 25)));
        // Rimuoviamo il cameriere jolly per evitare problemi con set vuoto
    }

    /**
     * Dimostra la creazione e gestione degli ordini
     */
    private static void demonstrateOrderManagement(PizzaManager pizzaManager) {
        Menu menu = pizzaManager.getMenu();

        try {
            // Ordine 1: Tavolo 1 - Pizza e bevanda
            List<OrderDetail> order1Details = List.of(
                new OrderDetail(menu.findDishByCode("P001").get(), 2), // 2 Margherite
                new OrderDetail(menu.findDishByCode("B001").get(), 2)  // 2 Coca Cola
            );
            Order order1 = pizzaManager.createOrder(Set.of(1), "W001", order1Details);
            System.out.println("✓ Creato ordine per tavolo 1: " + order1.calculateTotal() + "€");

            // Ordine 2: Tavoli 3 e 4 uniti - Cena completa
            List<OrderDetail> order2Details = List.of(
                new OrderDetail(menu.findDishByCode("A001").get(), 1), // Bruschette
                new OrderDetail(menu.findDishByCode("PR001").get(), 2), // 2 Carbonara
                new OrderDetail(menu.findDishByCode("P002").get(), 1), // Quattro Stagioni
                new OrderDetail(menu.findDishByCode("B002").get(), 3)  // 3 Birre
            );
            Order order2 = pizzaManager.createOrder(Set.of(3, 4), "W001", order2Details);
            System.out.println("✓ Creato ordine per tavoli 3-4: " + order2.calculateTotal() + "€");

            // Cambio stato degli ordini
            order1.changeStatus(OrderStatus.SERVED);
            System.out.println("✓ Ordine tavolo 1 servito");

            order1.pay(PaymentMethod.CARD);
            System.out.println("✓ Ordine tavolo 1 pagato con carta");

            order2.changeStatus(OrderStatus.SERVED);
            order2.pay(PaymentMethod.CASH);
            System.out.println("✓ Ordine tavoli 3-4 pagato in contanti");

        } catch (Exception e) {
            System.err.println("Errore nella gestione ordini: " + e.getMessage());
        }
    }

    /**
     * Dimostra la visualizzazione degli ordini attivi
     */
    private static void demonstrateActiveOrders(PizzaManager pizzaManager) {
        // Crea alcuni ordini non ancora pagati
        Menu menu = pizzaManager.getMenu();

        List<OrderDetail> order3Details = List.of(
            new OrderDetail(menu.findDishByCode("P003").get(), 1), // Diavola
            new OrderDetail(menu.findDishByCode("CO001").get(), 1) // Insalata
        );
        pizzaManager.createOrder(Set.of(7), "W002", order3Details);

        List<OrderDetail> order4Details = List.of(
            new OrderDetail(menu.findDishByCode("C001").get(), 1), // Bistecca
            new OrderDetail(menu.findDishByCode("B002").get(), 1)  // Birra
        );
        Order order4 = pizzaManager.createOrder(Set.of(10), "W003", order4Details);
        order4.changeStatus(OrderStatus.SERVED);

        // Visualizza ordini attivi
        List<Order> activeOrders = pizzaManager.getActiveOrders();
        System.out.println("Ordini attivi: " + activeOrders.size());

        activeOrders.forEach(order -> {
            System.out.println("- Tavoli " + order.getTableNumbers() +
                             ", Cameriere: " + order.getWaiter().getFullName() +
                             ", Stato: " + order.getStatus() +
                             ", Totale: " + String.format("%.2f€", order.calculateTotal()));
        });
    }

    /**
     * Dimostra il calcolo dei conti
     */
    private static void demonstrateBillCalculation(PizzaManager pizzaManager) {
        // Calcola conto per tavolo singolo
        double billTable7 = pizzaManager.calculateBill(Set.of(7));
        System.out.println("Conto tavolo 7: " + String.format("%.2f€", billTable7));

        // Calcola conto per più tavoli
        double billTables10 = pizzaManager.calculateBill(Set.of(10));
        System.out.println("Conto tavolo 10: " + String.format("%.2f€", billTables10));

        // Mostra dettaglio ordini non pagati
        List<Order> unpaidTable7 = pizzaManager.getUnpaidOrdersForTables(Set.of(7));
        System.out.println("Dettaglio ordini non pagati tavolo 7:");
        unpaidTable7.forEach(order -> {
            order.getOrderDetails().forEach(detail -> {
                System.out.println("  - " + detail.getQuantity() + "x " +
                                 detail.getDish().getName() +
                                 " (" + String.format("%.2f€", detail.calculateSubtotal()) + ")");
            });
        });
    }

    /**
     * Dimostra l'uso del pattern Composite per i gruppi di tavoli
     */
    private static void demonstrateTableGroups(PizzaManager pizzaManager) {
        TableManager tableManager = pizzaManager.getTableManager();

        try {
            // Crea un gruppo per evento speciale
            TableGroup eventGroup = tableManager.createTableGroup("Evento Aziendale", Set.of(12, 13, 14));
            System.out.println("✓ Creato gruppo: " + eventGroup.getDescription());

            // Il gruppo è ora occupato (i tavoli sono stati automaticamente occupati)
            System.out.println("Stato gruppo: " + (eventGroup.isFree() ? "Libero" : "Occupato"));
            System.out.println("Capacità totale: " + eventGroup.getTotalCapacity() + " coperti");

            // Crea ordine per il gruppo
            Menu menu = pizzaManager.getMenu();
            List<OrderDetail> groupOrderDetails = List.of(
                new OrderDetail(menu.findDishByCode("A002").get(), 3), // Antipasti misti
                new OrderDetail(menu.findDishByCode("P001").get(), 5), // Margherite
                new OrderDetail(menu.findDishByCode("P002").get(), 3), // Quattro Stagioni
                new OrderDetail(menu.findDishByCode("B002").get(), 8)  // Birre
            );

            // Non possiamo creare l'ordine perché i tavoli sono già occupati dal gruppo
            // Dissolviamo il gruppo per simulare la preparazione dell'evento
            tableManager.dissolveTableGroup(eventGroup);
            System.out.println("✓ Gruppo dissolto, tavoli liberati");

        } catch (Exception e) {
            System.err.println("Errore nella gestione gruppi: " + e.getMessage());
        }
    }

    /**
     * Dimostra la generazione del resoconto serale
     */
    private static void demonstrateEveningReport(PizzaManager pizzaManager) {
        LocalDate today = LocalDate.now();
        EveningReport report = pizzaManager.generateEveningReport(today);

        System.out.println("=== RESOCONTO SERALE del " + report.date() + " ===");
        System.out.println("Incasso totale: " + String.format("%.2f€", report.totalRevenue()));
        System.out.println("Tavoli serviti: " + report.totalTables());
        System.out.println("Coperti totali: " + report.totalCovers());

        System.out.println("\nIncassi per cameriere:");
        report.revenueByWaiter().entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    System.out.println("- " + entry.getKey() + ": " +
                                     String.format("%.2f€", entry.getValue()) +
                                     " (tavoli: " + report.tablesByWaiter().getOrDefault(entry.getKey(), 0) +
                                     ", coperti: " + report.coversByWaiter().getOrDefault(entry.getKey(), 0) + ")");
                });

        System.out.println("\nIncassi per categoria:");
        report.revenueByCategory().entrySet().stream()
                .sorted(Map.Entry.<MenuCategory, Double>comparingByValue().reversed())
                .forEach(entry -> {
                    System.out.println("- " + entry.getKey() + ": " +
                                     String.format("%.2f€", entry.getValue()));
                });

        System.out.println("\nIncassi per metodo di pagamento:");
        report.revenueByPaymentMethod().forEach((method, amount) -> {
            System.out.println("- " + method + ": " + String.format("%.2f€", amount));
        });
    }

    /**
     * Dimostra le funzionalità di ricerca e filtro
     */
    private static void demonstrateSearchAndFilters(PizzaManager pizzaManager) {
        Menu menu = pizzaManager.getMenu();
        TableManager tableManager = pizzaManager.getTableManager();

        // Ricerca pietanze per nome
        System.out.println("Pietanze che contengono 'pizza':");
        menu.findDishesByName("pizza").forEach(dish -> {
            System.out.println("- " + dish.getName() + " (" + dish.getPrice() + "€)");
        });

        // Pietanze disponibili oggi
        System.out.println("\nPietanze disponibili di lunedì:");
        menu.getAvailableDishesForDay(DayOfWeek.MONDAY).stream()
                .limit(5)
                .forEach(dish -> {
                    System.out.println("- " + dish.getName() + " [" + dish.getCategory() + "]");
                });

        // Tavoli liberi per 6 persone
        System.out.println("\nTavoli disponibili per 6 persone:");
        tableManager.findAvailableTables(6).forEach(table -> {
            System.out.println("- Tavolo " + table.getNumber() +
                             " (" + table.getCapacity() + " coperti, " +
                             table.getArea().toString().toLowerCase() + ")");
        });

        // Statistiche sui prezzi
        System.out.println("\nStatistiche prezzi per categoria:");
        menu.getPriceStatisticsByCategory().forEach((category, stats) -> {
            System.out.println("- " + category +
                             ": min=" + String.format("%.2f€", stats.getMin()) +
                             ", max=" + String.format("%.2f€", stats.getMax()) +
                             ", media=" + String.format("%.2f€", stats.getAverage()));
        });

        // Ordini per cameriere
        System.out.println("\nOrdini gestiti dal cameriere W001:");
        pizzaManager.findOrdersByWaiter("W001").forEach(order -> {
            System.out.println("- Tavoli " + order.getTableNumbers() +
                             ", " + order.getStatus() +
                             ", " + String.format("%.2f€", order.calculateTotal()));
        });
    }
}