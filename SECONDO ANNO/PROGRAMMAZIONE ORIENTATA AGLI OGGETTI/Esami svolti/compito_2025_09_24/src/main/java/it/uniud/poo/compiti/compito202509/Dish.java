package it.uniud.poo.compiti.compito202509;

import java.time.DayOfWeek;
import java.util.Objects;
import java.util.Set;

/**
 * Mission: Rappresentare una pietanza del menu con le sue caratteristiche
 * Responsabilità: Mantenere informazioni su codice, nome, descrizione, prezzo,
 *                categoria e disponibilità di una pietanza
 *
 * Stato astratto: Una tupla (code, name, description, price, category, availableDays)
 *                dove code è un identificatore univoco, name è il nome della pietanza,
 *                description è la descrizione, price è il prezzo >= 0,
 *                category è la categoria di appartenenza, availableDays è l'insieme
 *                dei giorni in cui la pietanza è disponibile
 *
 * Stato concreto: Campi privati finali che memorizzano i valori
 *
 * Invarianti di rappresentazione:
 * - code != null && !code.trim().isEmpty()
 * - name != null && !name.trim().isEmpty()
 * - description != null
 * - price >= 0
 * - category != null
 * - availableDays != null && !availableDays.isEmpty()
 */
public class Dish {
    private final String code;
    private final String name;
    private final String description;
    private final double price;
    private final MenuCategory category;
    private final Set<DayOfWeek> availableDays;

    /**
     * Costruttore per creare una nuova pietanza
     *
     * Precondizioni:
     * - code != null && !code.trim().isEmpty()
     * - name != null && !name.trim().isEmpty()
     * - description != null
     * - price >= 0
     * - category != null
     * - availableDays != null && !availableDays.isEmpty()
     *
     * Postcondizioni:
     * - Viene creato un nuovo oggetto Dish con i parametri specificati
     * - Tutti i campi sono inizializzati correttamente
     */
    public Dish(String code, String name, String description, double price,
                MenuCategory category, Set<DayOfWeek> availableDays) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Il codice della pietanza non può essere nullo o vuoto");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Il nome della pietanza non può essere nullo o vuoto");
        }
        if (description == null) {
            throw new IllegalArgumentException("La descrizione non può essere nulla");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Il prezzo non può essere negativo");
        }
        if (category == null) {
            throw new IllegalArgumentException("La categoria non può essere nulla");
        }
        if (availableDays == null || availableDays.isEmpty()) {
            throw new IllegalArgumentException("I giorni di disponibilità non possono essere nulli o vuoti");
        }

        this.code = code.trim();
        this.name = name.trim();
        this.description = description;
        this.price = price;
        this.category = category;
        this.availableDays = Set.copyOf(availableDays);
    }

    /**
     * Verifica se la pietanza è disponibile in un dato giorno
     *
     * Precondizioni:
     * - day != null
     *
     * Postcondizioni:
     * - Restituisce true se la pietanza è disponibile nel giorno specificato, false altrimenti
     * - Lo stato dell'oggetto rimane invariato
     */
    public boolean isAvailableOnDay(DayOfWeek day) {
        if (day == null) {
            throw new IllegalArgumentException("Il giorno non può essere nullo");
        }
        return availableDays.contains(day);
    }

    // Getter methods

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il codice della pietanza, != null && !isEmpty()
     */
    public String getCode() {
        return code;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il nome della pietanza, != null && !isEmpty()
     */
    public String getName() {
        return name;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce la descrizione della pietanza, != null
     */
    public String getDescription() {
        return description;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce il prezzo della pietanza, >= 0
     */
    public double getPrice() {
        return price;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce la categoria della pietanza, != null
     */
    public MenuCategory getCategory() {
        return category;
    }

    /**
     * Precondizioni: nessuna
     * Postcondizioni: restituisce una copia dei giorni di disponibilità, != null && !isEmpty()
     */
    public Set<DayOfWeek> getAvailableDays() {
        return Set.copyOf(availableDays);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dish dish = (Dish) obj;
        return Objects.equals(code, dish.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return String.format("Dish{code='%s', name='%s', price=%.2f, category=%s}",
                           code, name, price, category);
    }
}