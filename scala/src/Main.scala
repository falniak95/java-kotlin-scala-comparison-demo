/**
 * Same task in Scala 3: filter orders by status, sum amounts, print.
 * Case class, pattern matching, and functional style.
 */

case class Order(id: String, amount: Double, status: String)

@main def run(): Unit =
  val orders = List(
    Order("1", 100.0, "PAID"),
    Order("2", 250.5, "PENDING"),
    Order("3", 75.0, "PAID"),
    Order("4", 300.0, "PAID")
  )

  val totalPaid = orders
    .filter(_.status == "PAID")
    .map(_.amount)
    .sum

  println(s"Total PAID: $totalPaid")
