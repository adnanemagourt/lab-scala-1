object Exercice1 {
  def sum(lb: Int, ub: Int)={
    var total =0
    for (element <- lb to ub) {
      total += element
    }
    total
    // return n’est pas obligatoire
  }
  def sommeCarres(lb: Int, ub: Int): Int = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element
    }
    total
  }
  def sommeCubes(lb: Int, ub: Int): Int = {
    var total = 0
    for (element <- lb to ub) {
      total += element * element * element
    }
    total
  }
  def sommeMultipliesParDeux(lb: Int, ub: Int): Int = {
    var total = 0
    for (element <- lb to ub) {
      total += element * 2
    }
    total
  }

  def sum2(func: Int => Int, lb: Int, ub: Int)={
    var total =0
    for (element <- lb to ub) {
      total += func(element)

    }
    total
    // return n’est pas obligatoire
  }
  def carre(n: Int): Int = n * n
  def cube(n: Int): Int = n * n * n
  def multiplieParDeux(n: Int): Int = n * 2
  def main(): Unit = {
    // On passe la fonction 'carre' en paramètre
    val resultatCarres = sum2(carre, 1, 10)
    println(s"La somme des carrés de 1 à 10 est : $resultatCarres")
    // On passe la fonction 'cube' en paramètre
    val resultatCubes = sum2(cube, 1, 10)
    println(s"La somme des cubes de 1 à 10 est : $resultatCubes")
    // On passe la fonction 'multiplieParDeux' en paramètre
    val resultatMultiplies = sum2(multiplieParDeux, 1, 10)
    println(s"La somme des nombres de 1 à 10 multipliés par 2 est : $resultatMultiplies")
  }
}
