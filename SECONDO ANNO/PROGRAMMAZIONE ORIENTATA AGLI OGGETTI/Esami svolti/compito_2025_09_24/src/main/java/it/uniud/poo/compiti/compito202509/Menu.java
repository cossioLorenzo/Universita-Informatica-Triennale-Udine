package it.uniud.poo.compiti.compito202509;

import java.time.DayOfWeek;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Mission: Gestire il menu della pizzeria con tutte le pietanze organizzate per categoria
 * Responsabilità: Mantenere la collezione di tutte le pietanze disponibili e fornire
 *                metodi di ricerca e filtraggio utilizzando streams e programmazione funzionale
 *
 * Stato astratto: Una collezione di pietanze organizzate per categoria
 *                Map<MenuCategory, Set<Dish>> dove ogni categoria ha il suo insieme di pietanze
 *
 * Stato concreto: Un Map che associa ogni categoria al set delle sue pietanze
 *
 * Invarianti di rappresentazione:
 * - dishesByCategory != null
 * - Ogni chiave del map è una categoria valida
 * - Ogni set di pietanze non è null (può essere vuoto)
 * - Non ci sono pietanze duplicate (stesso codice) in tutto il menu
 * - Ogni pietanza appartiene alla categoria corretta secondo il map
 */
public class Menu {
    private final Map<MenuCategory, Set<Dish>> dishesByCategory;

    /**
     * Costruttore per creare un menu vuoto
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Viene creato un nuovo menu vuoto
     * - Tutte le categorie sono inizializzate con set vuoti
     */
    public Menu() {
        this.dishesByCategory = Arrays.stream(MenuCategory.values())
                .collect(Collectors.toMap(
                    category -> category,
                    category -> new HashSet<>(),
                    (a, b) -> a,
                    () -> new EnumMap<>(MenuCategory.class)
                ));
    }

    /**
     * Aggiunge una pietanza al menu
     *
     * Precondizioni:
     * - dish != null
     * - Non deve esistere già una pietanza con lo stesso codice
     *
     * Postcondizioni:
     * - La pietanza è aggiunta alla categoria appropriata
     * - Il menu contiene la nuova pietanza
     */
    public void addDish(Dish dish) {
        if (dish == null) {
            throw new IllegalArgumentException("La pietanza non può essere nulla");
        }

        boolean dishExists = dishesByCategory.values().stream()
                .flatMap(Set::stream)
                .anyMatch(existingDish -> existingDish.getCode().equals(dish.getCode()));

        if (dishExists) {
            throw new IllegalArgumentException("Esiste già una pietanza con codice: " + dish.getCode());
        }

        dishesByCategory.get(dish.getCategory()).add(dish);
    }

    /**
     * Rimuove una pietanza dal menu per codice
     *
     * Precondizioni:
     * - dishCode != null && !dishCode.trim().isEmpty()
     *
     * Postcondizioni:
     * - Se la pietanza esisteva, viene rimossa dal menu
     * - Restituisce true se la pietanza è stata rimossa, false se non esisteva
     */
    public boolean removeDish(String dishCode) {
        if (dishCode == null || dishCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice della pietanza non può essere nullo o vuoto");
        }

        return dishesByCategory.values().stream()
                .anyMatch(dishes -> dishes.removeIf(dish -> dish.getCode().equals(dishCode.trim())));
    }

    /**
     * Trova una pietanza per codice
     *
     * Precondizioni:
     * - dishCode != null && !dishCode.trim().isEmpty()
     *
     * Postcondizioni:
     * - Restituisce Optional.empty() se la pietanza non è trovata
     * - Restituisce Optional contenente la pietanza se trovata
     * - Lo stato del menu rimane invariato
     */
    public Optional<Dish> findDishByCode(String dishCode) {
        if (dishCode == null || dishCode.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice della pietanza non può essere nullo o vuoto");
        }

        return dishesByCategory.values().stream()
                .flatMap(Set::stream)
                .filter(dish -> dish.getCode().equals(dishCode.trim()))
                .findFirst();
    }

    /**
     * Ottiene tutte le pietanze di una categoria
     *
     * Precondizioni:
     * - category != null
     *
     * Postcondizioni:
     * - Restituisce un set immutabile delle pietanze della categoria
     * - Il set può essere vuoto se la categoria non ha pietanze
     * - Lo stato del menu rimane invariato
     */
    public Set<Dish> getDishesByCategory(MenuCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("La categoria non può essere nulla");
        }

        return Set.copyOf(dishesByCategory.get(category));
    }

    /**
     * Ottiene tutte le pietanze disponibili in un dato giorno
     *
     * Precondizioni:
     * - day != null
     *
     * Postcondizioni:
     * - Restituisce una lista di pietanze disponibili nel giorno specificato
     * - Le pietanze sono ordinate per categoria e poi per nome
     * - Lo stato del menu rimane invariato
     */
    public List<Dish> getAvailableDishesForDay(DayOfWeek day) {
        if (day == null) {
            throw new IllegalArgumentException("Il giorno non può essere nullo");
        }

        return dishesByCategory.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .flatMap(entry -> entry.getValue().stream())
                .filter(dish -> dish.isAvailableOnDay(day))
                .sorted(Comparator.comparing(Dish::getName))
                .collect(Collectors.toList());
    }

    /**
     * Filtra le pietanze usando un predicato personalizzato
     *
     * Precondizioni:
     * - predicate != null
     *
     * Postcondizioni:
     * - Restituisce una lista delle pietanze che soddisfano il predicato
     * - Le pietanze sono ordinate per nome
     * - Lo stato del menu rimane invariato
     */
    public List<Dish> filterDishes(Predicate<Dish> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Il predicato non può essere nullo");
        }

        return getAllDishes().stream()
                .filter(predicate)
                .sorted(Comparator.comparing(Dish::getName))
                .collect(Collectors.toList());
    }

    /**
     * Trova pietanze per nome (ricerca parziale case-insensitive)
     *
     * Precondizioni:
     * - nameFragment != null && !nameFragment.trim().isEmpty()
     *
     * Postcondizioni:
     * - Restituisce una lista delle pietanze il cui nome contiene il frammento
     * - La ricerca è case-insensitive
     * - Le pietanze sono ordinate per nome
     * - Lo stato del menu rimane invariato
     */
    public List<Dish> findDishesByName(String nameFragment) {
        if (nameFragment == null || nameFragment.trim().isEmpty()) {
            throw new IllegalArgumentException("Il frammento del nome non può essere nullo o vuoto");
        }

        String searchTerm = nameFragment.trim().toLowerCase();
        return filterDishes(dish -> dish.getName().toLowerCase().contains(searchTerm));
    }

    /**
     * Trova pietanze in un range di prezzo
     *
     * Precondizioni:
     * - minPrice >= 0
     * - maxPrice >= minPrice
     *
     * Postcondizioni:
     * - Restituisce una lista delle pietanze con prezzo nel range [minPrice, maxPrice]
     * - Le pietanze sono ordinate per prezzo crescente
     * - Lo stato del menu rimane invariato
     */
    public List<Dish> findDishesByPriceRange(double minPrice, double maxPrice) {
        if (minPrice < 0) {
            throw new IllegalArgumentException("Il prezzo minimo non può essere negativo");
        }
        if (maxPrice < minPrice) {
            throw new IllegalArgumentException("Il prezzo massimo non può essere inferiore al minimo");
        }

        return filterDishes(dish -> dish.getPrice() >= minPrice && dish.getPrice() <= maxPrice)
                .stream()
                .sorted(Comparator.comparing(Dish::getPrice))
                .collect(Collectors.toList());
    }

    /**
     * Ottiene statistiche sui prezzi per categoria
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce un map con statistiche (min, max, media) per ogni categoria
     * - Solo le categorie con pietanze sono incluse
     * - Lo stato del menu rimane invariato
     */
    public Map<MenuCategory, DoubleSummaryStatistics> getPriceStatisticsByCategory() {
        return dishesByCategory.entrySet().stream()
                .filter(entry -> !entry.getValue().isEmpty())
                .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    entry -> entry.getValue().stream()
                            .mapToDouble(Dish::getPrice)
                            .summaryStatistics()
                ));
    }

    /**
     * Ottiene tutte le pietanze del menu
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce un set immutabile di tutte le pietanze
     * - Lo stato del menu rimane invariato
     */
    public Set<Dish> getAllDishes() {
        return dishesByCategory.values().stream()
                .flatMap(Set::stream)
                .collect(Collectors.toUnmodifiableSet());
    }

    /**
     * Conta il numero totale di pietanze nel menu
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce il numero totale di pietanze, >= 0
     * - Lo stato del menu rimane invariato
     */
    public int getTotalDishCount() {
        return dishesByCategory.values().stream()
                .mapToInt(Set::size)
                .sum();
    }

    /**
     * Verifica se il menu è vuoto
     *
     * Precondizioni: nessuna
     *
     * Postcondizioni:
     * - Restituisce true se non ci sono pietanze, false altrimenti
     * - Lo stato del menu rimane invariato
     */
    public boolean isEmpty() {
        return dishesByCategory.values().stream()
                .allMatch(Set::isEmpty);
    }

    @Override
    public String toString() {
        return String.format("Menu{totalDishes=%d, categoriesWithDishes=%d}",
                           getTotalDishCount(),
                           (int) dishesByCategory.entrySet().stream()
                                   .filter(entry -> !entry.getValue().isEmpty())
                                   .count());
    }
}