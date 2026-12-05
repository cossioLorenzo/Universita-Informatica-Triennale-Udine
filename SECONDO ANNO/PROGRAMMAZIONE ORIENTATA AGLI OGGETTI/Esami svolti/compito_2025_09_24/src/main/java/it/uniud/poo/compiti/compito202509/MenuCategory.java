package it.uniud.poo.compiti.compito202509;

/**
 * Mission: Rappresentare le categorie del menu della pizzeria
 * Responsabilità: Fornire un insieme controllato di categorie per classificare le pietanze
 *
 * Stato astratto: Insieme di categorie {PIZZAS, APPETIZERS, FIRST_COURSES, MEAT_COURSES, FISH_COURSES, SIDE_DISHES, DESSERTS, BEVERAGES}
 * Stato concreto: Enum con otto costanti
 *
 * Invarianti di rappresentazione:
 * - L'enum contiene esattamente otto categorie
 * - Ogni categoria rappresenta una sezione distinta del menu
 */
public enum MenuCategory {
    PIZZAS,        // Pizze
    APPETIZERS,    // Antipasti
    FIRST_COURSES, // Primi piatti
    MEAT_COURSES,  // Secondi di carne
    FISH_COURSES,  // Secondi di pesce
    SIDE_DISHES,   // Contorni
    DESSERTS,      // Dolci della casa
    BEVERAGES     // Bevande
}