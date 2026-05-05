package spp.nosariev.lab1

import java.util.{Calendar, TimeZone, Scanner}
import java.io.File
import scala.collection.mutable
import scala.jdk.CollectionConverters._

object Main {

  def main(args: Array[String]): Unit = {
    println("=== Task 1: Sign ===")
    println(s"Sign of 10: ${sign(10)}")
    println(s"Sign of -10: ${sign(-10)}")
    println(s"Sign of 0: ${sign(0)}")

    println("\n=== Task 2 & 3: Unicode Product ===")
    val s = "Hello"
    println(s"For-loop: ${utf_prod_for(s)}")
    println(s"Reduce:   ${utf_prod_reduce(s)}")

    println("\n=== Task 4: Swap In-Place ===")
    val a4 = Array(1, 2, 3, 4, 5)
    println(s"Original: ${a4.mkString(", ")} -> Swapped: ${swap_pairs_in_place(a4).mkString(", ")}")

    println("\n=== Task 5: Swap Yield and Func ===")
    val a5 = Array(1, 2, 3, 4, 5)
    println(s"Yield: ${swap_pairs_yield(a5).mkString(", ")}")
    println(s"Func:  ${swap_pairs_func(a5).mkString(", ")}")

    println("\n=== Task 6: Sort by Sign ===")
    println(sort_by_sign(Array(-1, 2, 0, 4, -5, 3)).mkString(", "))

    println("\n=== Task 7: Distinct vs Distinct Only (Depends on task 7 interpretation) ===")
    val a7 = Array(1, 2, 1, 3, 2, 4)
    println("Original: Array(1, 2, 1, 3, 2, 4)")
    println(s"Distinct:      ${distinct(a7).mkString(", ")}")
    println(s"Distinct Only: ${distinct_only(a7).mkString(", ")}")

    println("\n=== Task 8: America TimeZones ===")
    println(us_sorted_timezones().mkString("[ ",", "," ]"))

    println("\n=== Task 9: Prices ===")
    val (p1, p2) = prices()
    println(s"Original: $p1")
    println(s"Sale:     $p2")

    println("\n=== Task 10: Week Demonstration ===")
    week_demonstration()

    println("\n=== Task 11: Process File ===")
    val path = "./datafiles/lab1_task11.txt"
    if (new java.io.File(path).exists()) process_file(path)
    else println("File not found for Task 11")

    println("\n=== Task 12: Process File Sorted ===")
    if (new java.io.File(path).exists()) process_file_sorted(path)
    else println("File not found for Task 12")

    println("\n=== Task 13: System Properties ===")
    print_system_properties()

    println("\n=== Task 14: Lteqgt ===")
    println("Checking: lteqgt(Array(1, 3, 0, 5, 8, 9, -2, -5, 3, 2, 0, 4), 0)")
    println(s"Result: ${lteqgt(Array(1, 3, 0, 5, 8, 9, -2, -5, 3, 2, 0, 4), 0)}")
  }

  // 1)
  def sign(x: Int): Int = if (x > 0) 1 else if (x < 0) -1 else 0

  // 2)
  def utf_prod_for(s: String): Long = {
    var prod: Long = 1
    for (c <- s) prod *= c.toLong
    prod
  }

  // 3)
  def utf_prod_reduce(s: String): Long = s.foldLeft(1L)(_ * _.toLong);

  // 4)
  def swap_pairs_in_place(v: Array[Int]): Array[Int] = {
    for (i <- 0 until (v.length - 1, 2)) {
      val temp = v(i)
      v(i) = v(i + 1)
      v(i + 1) = temp
    }
    v
  }

  // 5)
  def swap_pairs_yield(v: Array[Int]): Array[Int] = {
    val length = v.length
    (for (i <- v.indices) yield {
      if (i % 2 == 1) v(i - 1)
      else if (i + 1 < length) v(i + 1)
      else v(i)
    }).toArray
  }
  def swap_pairs_func(v: Array[Int]): Array[Int] = {
    v.grouped(2).flatMap {
      case Array(x, y) => Array(y, x)
      case Array(x) => Array(x)
    }.toArray
  }

  // 6)
  def sort_by_sign(v: Array[Int]): Array[Int] = {
    v.filter(_ > 0) ++ v.filter(_ < 0) ++ v.filter(_ == 0)
  }

  // 7)
  // якщо потрібні тільки унікальні значення
  //def distinct(v: Array[Int]): Array[Int] = v.distinct
  def distinct(v: Array[Int]): Array[Int] = v.toSet.toArray
  // якщо потрібні ті значення, що зустрічаються рівно 1 раз
  def distinct_only(v: Array[Int]): Array[Int] = {
    v.groupBy(identity).filter(_._2.length == 1).keys.toArray
  }


  // 8)
  def us_sorted_timezones(): Array[String] = {
    val prefix = "America/"
    TimeZone.getAvailableIDs
      .filter(_.startsWith(prefix))
      .map(_.stripPrefix(prefix))
      .sorted
  }

  // 9)
  def prices(): (Map[String, Float], Map[String, Float]) = {
    val price_map: Map[String, Float] = Map(
      ("Potato", 4), ("Carrot", 6), ("Milk", 12), ("Bread", 5), ("Cheese", 25)
    )
    val sale = 0.9f
    val price_map_sale = price_map.map(x => (x._1, x._2 * sale))
    //val price_map_sale = price_map.view.mapValues(_ * sale).toMap
    (price_map, price_map_sale)
  }

  // 10)
  def week_demonstration(): Unit = {
    val weekdays = mutable.LinkedHashMap[Int, String](
      Calendar.MONDAY -> "Monday",
      Calendar.TUESDAY -> "Tuesday",
      Calendar.WEDNESDAY -> "Wednesday",
      Calendar.THURSDAY -> "Thursday",
      Calendar.FRIDAY -> "Friday",
      Calendar.SATURDAY -> "Saturday",
      Calendar.SUNDAY -> "Sunday",
    )
    println("Days in insertion order:")
    weekdays.foreach((k, v) => println(s"ID: $k -> Name: $v"))
  }

  // 11)
  def process_file(filename: String): Unit = {
    val in = new Scanner(new File(filename))
    val word_counter = mutable.Map[String, Int]().withDefaultValue(0)
    while (in.hasNext()) word_counter(in.next()) += 1
    in.close()
    println(word_counter)
  }

  // 12)
  def process_file_sorted(filename: String): Unit = {
    val in = new Scanner(new File(filename))
    val word_counter = mutable.TreeMap[String, Int]().withDefaultValue(0)
    while (in.hasNext()) word_counter(in.next()) += 1
    in.close()
    println(word_counter)
  }

  // 13)
  def print_system_properties(): Unit = {
    val props: Map[String, String] = System.getProperties.asScala.toMap
    val max_length = props.keys.map(_.length).max
    for ((k, v) <- props) {
      val k_padded = k.padTo(max_length, ' ')
      println(s"$k_padded | $v")
    }
  }

  // 14)
  def lteqgt(values: Array[Int], v: Int): (Int, Int, Int) = {
    values.foldLeft((0, 0, 0)) { case ((lt, eq, gt), n) =>
      if (n < v) (lt + 1, eq, gt)
      else if (n == v) (lt, eq + 1, gt)
      else (lt, eq, gt + 1)
    }
  }
}

