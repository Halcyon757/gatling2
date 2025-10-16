package perf.load.scenarios

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import io.gatling.core.structure.ScenarioBuilder
import perf.load.cases.RickAndMortyActions._

import scala.util.Random

object RickAndMortyScenario {
  def apply(): ScenarioBuilder = new RickAndMortyScenario().scn
}

class RickAndMortyScenario() {

  val scn: ScenarioBuilder =
    scenario("Rick and Morty Scenario")
      .exec(getCharacterIds)
      .exec { session =>
        val ids = session("characterIds").as[Seq[String]]
        require(ids.nonEmpty, "characterIds is empty")
        session
      }
      .foreach(session => session("characterIds").as[Seq[String]], "charId") {
        exec(
          http("GET /character/#{charId}")
            .get("/character/#{charId}")
            .check(
              status.is(200),
              jsonPath("$.name").ofType[String].optional.saveAs("characterName")
            )
        ).exec { s =>
          val name = s("characterName").asOption[String] match {
            case Some(n) => println(s"[INFO] Character: $n"); n
            case None    => println("[WARN] Character name not found"); "Unknown"
          }
          s.set("characterName", name)
        }
          .exec { s =>
            val id = 1 + Random.nextInt(126)
            val locMap = Map("locationId" -> id.toString)
            println(s"[INFO] Picked locationId=$id")
            s.set("locData", locMap)
          }
          .exec(
            http("GET /location/{locationId}")
              .get { sess =>
                s"/location/${sess("locData").as[Map[String, String]].getOrElse("locationId", "1")}"
              }
              .check(
                status.is(200),
                jsonPath("$.name").optional.saveAs("locationName")
              )
          )
          .exec { s =>
            val name = s("locationName").asOption[String].getOrElse("Unknown")
            val id   = s("locData").as[Map[String,String]].getOrElse("locationId","?")
            println(s"[INFO] Location $id: $name")
            s
          }
      }
}
