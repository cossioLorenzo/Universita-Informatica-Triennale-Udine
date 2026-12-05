package it.uniud.poo.compiti.compito202509;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class TipsExamplesTest {

    @Test
    void orderPayStoresTipAndMarksPaid() {
        Waiter w = new Waiter("W1", "Mario", "Rossi", Set.of(1));
        OrderDetail d = new OrderDetail(DishFactory.createDish("Margherita", 8.0, MenuCategory.MAIN), 1);
        Order o = new Order(LocalDateTime.now(), Set.of(1), w, List.of(d));

        // Simula che l'ordine sia stato servito
        o.changeStatus(OrderStatus.SERVED);

        o.pay(PaymentMethod.CARD, 2.5);

        assertTrue(o.isPaid(), "L'ordine dovrebbe essere pagato dopo pay(...)");
        assertEquals(2.5, o.getTip(), 1e-6, "La mancia dovrebbe essere memorizzata");
    }

    @Test
    void eveningReportAggregatesTipsByWaiter() {
        Menu menu = new Menu(List.of(DishFactory.createDish("Margherita", 8.0, MenuCategory.MAIN)));
        TableManager tableManager = TableManager.sampleSetup();
        PizzaManager pm = new PizzaManager(menu, tableManager);

        Waiter w1 = new Waiter("W1", "Mario", "Rossi", Set.of(1));
        Waiter w2 = new Waiter("W2", "Luigi", "Bianchi", Set.of(2));
        pm.addWaiter(w1);
        pm.addWaiter(w2);

        // Crea ordini per due camerieri e paga con mance
        OrderDetail d = new OrderDetail(DishFactory.createDish("Margherita", 8.0, MenuCategory.MAIN), 1);

        Order o1 = pm.createOrder(Set.of(1), "W1", List.of(d));
        o1.changeStatus(OrderStatus.SERVED);
        o1.pay(PaymentMethod.CARD, 1.0);

        Order o2 = pm.createOrder(Set.of(2), "W2", List.of(d));
        o2.changeStatus(OrderStatus.SERVED);
        o2.pay(PaymentMethod.CARD, 2.0);

        LocalDate today = LocalDate.now();
        EveningReport report = pm.generateEveningReport(today);

        assertEquals(1.0, report.tipsByWaiter().getOrDefault("W1", 0.0), 1e-6);
        assertEquals(2.0, report.tipsByWaiter().getOrDefault("W2", 0.0), 1e-6);
        assertEquals(3.0, report.totalTips(), 1e-6);
    }
}
