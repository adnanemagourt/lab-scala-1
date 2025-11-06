import scala.io.Source

object Demo16 {
  def main(args: Array[String]) {
    println("Following is the content read:" )

    Source.fromFile("test.txt" ).foreach {
      print
    }
  }
}
