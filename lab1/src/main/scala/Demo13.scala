object Demo13 {
  def main(args: Array[String]) {
    val alice = new Person13("Alice", 25)
    val bob = new Person13("Bob", 32)
    val charlie = new Person13("Charlie", 32)

    for (person <- List(alice, bob, charlie)) {
      person match {
        case Person13("Alice", 25) => println("Hi Alice!")
        case Person13("Bob", 32) => println("Hi Bob!")
        case Person13(name, age) => println(
          "Age: " + age + " year, name: " + name + "?")
      }
    }
  }
  case class Person13(name: String, age: Int)
}
