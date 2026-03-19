/**
 * Same task in Kotlin: filter orders by status, sum amounts, print.
 * Data class, null-safe types, and concise collection API.
 */

data class Order(val id: String, val amount: Double, val status: String)

fun main() {
    val orders = listOf(
        Order("1", 100.0, "PAID"),
        Order("2", 250.5, "PENDING"),
        Order("3", 75.0, "PAID"),
        Order("4", 300.0, "PAID")
    )

    val totalPaid = orders
        .filter { it.status == "PAID" }
        .sumOf { it.amount }

    println("Total PAID: $totalPaid")
}
