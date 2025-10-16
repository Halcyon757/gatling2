// src/test/scala/perf/load/utils/DataGenerator.scala
package utils

import com.github.javafaker.Faker
import java.util.Locale
import java.util.UUID

object DataGenerator {
  private val faker = new Faker(new Locale("en"))

  def randomUser(): Map[String, String] = {
    val name  = faker.name().fullName()
    val email = faker.internet().emailAddress()
    Map("name" -> name, "email" -> email)
  }
}
