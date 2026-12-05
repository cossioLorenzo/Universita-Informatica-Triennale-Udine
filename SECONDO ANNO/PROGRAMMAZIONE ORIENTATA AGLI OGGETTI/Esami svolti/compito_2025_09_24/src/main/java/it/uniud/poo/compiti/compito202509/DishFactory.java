package it.uniud.poo.compiti.compito202509;

import java.time.DayOfWeek;
import java.util.Set;

/**
 * Mission: Factory per la creazione di pietanze con configurazioni predefinite
 * Responsabilità: Fornire metodi factory per creare diversi tipi di pietanze
 *                seguendo il pattern Factory Method
 *
 * Stato astratto: Classe di utilità stateless per la creazione di oggetti Dish
 * Stato concreto: Solo metodi statici, nessuno stato
 *
 * Invarianti di rappresentazione: N/A (classe con soli metodi statici)
 */
public class DishFactory {

    private DishFactory() {
        // Utility class - constructor privato
    }

    /**
     * Crea una pizza disponibile tutti i giorni
     *
     * Precondizioni:
     * - code != null && !code.trim().isEmpty()
     * - name != null && !name.trim().isEmpty()
     * - description != null
     * - price >= 0
     *
     * Postcondizioni:
     * - Restituisce una nuova Dish di categoria PIZZAS
     * - La pietanza è disponibile tutti i giorni della settimana
     */
    public static Dish createPizza(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.PIZZAS,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea un antipasto disponibile tutti i giorni
     */
    public static Dish createAppetizer(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.APPETIZERS,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea una bevanda disponibile tutti i giorni
     */
    public static Dish createBeverage(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.BEVERAGES,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea una specialità di pesce disponibile solo in giorni specifici
     *
     * Precondizioni:
     * - code != null && !code.trim().isEmpty()
     * - name != null && !name.trim().isEmpty()
     * - description != null
     * - price >= 0
     * - availableDays != null && !availableDays.isEmpty()
     *
     * Postcondizioni:
     * - Restituisce una nuova Dish di categoria FISH_COURSES
     * - La pietanza è disponibile solo nei giorni specificati
     */
    public static Dish createFishSpecialty(String code, String name, String description,
                                          double price, Set<DayOfWeek> availableDays) {
        return new Dish(code, name, description, price, MenuCategory.FISH_COURSES, availableDays);
    }

    /**
     * Crea un secondo di carne disponibile tutti i giorni
     */
    public static Dish createMeatCourse(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.MEAT_COURSES,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea un primo piatto disponibile tutti i giorni
     */
    public static Dish createFirstCourse(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.FIRST_COURSES,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea un contorno disponibile tutti i giorni
     */
    public static Dish createSideDish(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.SIDE_DISHES,
                       Set.of(DayOfWeek.values()));
    }

    /**
     * Crea un dolce della casa disponibile tutti i giorni
     */
    public static Dish createDessert(String code, String name, String description, double price) {
        return new Dish(code, name, description, price, MenuCategory.DESSERTS,
                       Set.of(DayOfWeek.values()));
    }
}