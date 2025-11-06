
class OrderV1(orderId: Int, orderDate: String, orderCustomerId: Int, orderStatus: String) {
  println("Je suis dans le constructeur de OrderV1")

  override def toString: String = s"OrderV1($orderId, $orderDate, $orderCustomerId, $orderStatus)"
}


class OrderV2(val orderId: Int, val orderDate: String, val orderCustomerId: Int, val orderStatus: String) {
  println("Je suis dans le constructeur de OrderV2")

  override def toString: String = s"OrderV2($orderId, $orderDate, $orderCustomerId, $orderStatus)"
}



class OrderV3(var orderId: Int, var orderDate: String, var orderCustomerId: Int, var orderStatus: String) {
  println("Je suis dans le constructeur de OrderV3")

  override def toString: String = s"OrderV3($orderId, $orderDate, $orderCustomerId, $orderStatus)"
}


object Exercice2 {
  def main(args: Array[String]): Unit = {
    println("--- Démonstration de la classe OrderV1 ---")
    val order1 = new OrderV1(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Affichage de l'objet order1 via toString : $order1")

    // println(order1.orderId)
    println("-> Tentative d'accès à order1.orderId : Erreur ! 'orderId' n'est pas un membre.")
    println("-" * 20)


    println("\n--- Démonstration de la classe OrderV2 (avec val) ---")
    val order2 = new OrderV2(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Affichage de l'objet order2 via toString : $order2")

    println(s"-> Accès à order2.orderId : ${order2.orderId}") // Affiche 1

    // order2.orderId = 2
    println("-> Tentative de modification de order2.orderId : Erreur ! Réassignation à une val.")
    println("-" * 20)


    println("\n--- Démonstration de la classe OrderV3 (avec var) ---")
    val order3 = new OrderV3(1, "2013-10-01 00:00:00.00", 100, "COMPLETE")
    println(s"Objet order3 avant modification : $order3")

    order3.orderId = 2
    order3.orderStatus = "PENDING_PAYMENT"
    println(s"-> Modification de order3.orderId et order3.orderStatus réussie.")
    println(s"Objet order3 après modification : $order3")
    println("-" * 20)
  }
}