trait Equal11 {
  def isEqual(x: Any): Boolean
  def isNotEqual(x: Any): Boolean = !isEqual(x)
}
class Point11(xc: Int, yc: Int) extends Equal11 {
  var x: Int = xc
  var y: Int = yc

  def isEqual(obj: Any) = obj.isInstanceOf[Point11] && obj.asInstanceOf[Point11].x == y
}

object Demo11 {
  def main(args: Array[String]) : Unit = {
    val p1 = new Point11(2, 3)
    val p2 = new Point11(112, 4)
    val p3 = new Point11(3, 3)

    println(p1.isNotEqual(p2))
    println(p1.isNotEqual(p3))
    println(p1.isNotEqual(2))
  }
}