package it.uniud.poo.compiti.compito202509;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Set;

/**
 * Test class for Pizza Manager System basic functionality
 */
public class PizzaManagerTest {

    private PizzaManager pizzaManager;
    private Menu menu;
    private TableManager tableManager;

    @BeforeEach
    public void setUp() {
        // Create a simple menu for testing
        menu = new Menu();
        menu.addDish(DishFactory.createPizza("P001", "Margherita", "Pomodoro, mozzarella, basilico", 8.50));
        menu.addDish(DishFactory.createBeverage("B001", "Coca Cola", "Lattina 33cl", 3.00));

        // Create a simple table manager for testing
        tableManager = new TableManager();
        tableManager.addTable(new Table(1, 4, TableArea.INDOOR));
        tableManager.addTable(new Table(2, 6, TableArea.OUTDOOR));

        // Create the pizza manager
        pizzaManager = new PizzaManager(menu, tableManager);
        pizzaManager.addWaiter(new Waiter("W001", "Mario", "Rossi", Set.of(1, 2)));
    }

    @Test
    public void testPizzaManagerCreation() {
        assertNotNull(pizzaManager);
        assertNotNull(pizzaManager.getMenu());
        assertNotNull(pizzaManager.getTableManager());
        assertEquals(1, pizzaManager.getWaiters().size());
    }

    @Test
    public void testMenuBasicFunctionality() {
        assertFalse(menu.isEmpty());
        assertEquals(2, menu.getTotalDishCount());
        assertTrue(menu.findDishByCode("P001").isPresent());
        assertTrue(menu.findDishByCode("B001").isPresent());
        assertFalse(menu.findDishByCode("X999").isPresent());
    }

    @Test
    public void testTableManagerBasicFunctionality() {
        assertEquals(2, tableManager.getTotalTableCount());
        assertTrue(tableManager.findTableByNumber(1).isPresent());
        assertTrue(tableManager.findTableByNumber(2).isPresent());
        assertFalse(tableManager.findTableByNumber(99).isPresent());
    }
}