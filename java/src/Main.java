import java.util.List;

/**
 * Same task in Java: filter orders by status, sum amounts, print.
 * Uses Java 16+ records and List.of. No null safety in the type system.
 */
public class Main {

    public static void main(String[] args) {
        List<Order> orders = List.of(
            Order.of("1", 100.0, "PAID"),
            Order.of("2", 250.5, "PENDING"),
            Order.of("3", 75.0, "PAID"),
            Order.of("4", 300.0, "PAID")
        );

        double totalPaid = orders.stream()
            .filter(o -> "PAID".equals(o.status()))
            .mapToDouble(Order::amount)
            .sum();

        System.out.println("Total PAID: " + totalPaid);
    }
}
