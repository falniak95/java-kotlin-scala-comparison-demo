/**
 * Simple order type for the comparison demo.
 * In Java we use a record (Java 16+) or a class with getters.
 */
public record Order(String id, double amount, String status) {
    public static Order of(String id, double amount, String status) {
        return new Order(id, amount, status);
    }
}
