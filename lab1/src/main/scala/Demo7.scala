import java.io._

class Point7(val xc: Int, val yc: Int) {
  var x: Int = xc
  var y: Int = yc

  def move(dx: Int, dy: Int) {
    x = x + dx
    y = y + dy
    println ("Point x location : " + x);
    println ("Point y location : " + y);
  }
}

class Location7(override val xc: Int, override val yc: Int,
               val zc :Int) extends Point7(xc, yc){
  var z: Int = zc

  def move(dx: Int, dy: Int, dz: Int) {
    x = x + dx
    y = y + dy
    z = z + dz
    println ("Point x location : " + x);
    println ("Point y location : " + y);
    println ("Point z location : " + z);
  }
}
// Demo est un objet singleton
object Demo7 {
  def main(args: Array[String]) {
    val loc = new Location7(10, 20, 15);

    // Move to a new location
    loc.move(10, 10, 5);
  }
}