import scala.io.Source

object Exercice3 {
  def main(args: Array[String]): Unit = {
    try {
      val orderItems = Source.fromFile("part-00000").getLines.toList

      val orderItemsFilter = orderItems.filter(orderItem => orderItem.split(",")(1).toInt == 2)

      val orderItemsMap = orderItemsFilter.map(orderItem => orderItem.split(",")(4).toFloat)

      val totalRevenue = orderItemsMap.reduce((total, element) => total + element)

      println(s"La somme des prix pour le produit 2 est : $totalRevenue")

    } catch {
      case e: java.io.FileNotFoundException => println("Le fichier 'part-00000' est introuvable.")
      case e: Exception => println(s"Une erreur est survenue : $e")
    }
  }
}
