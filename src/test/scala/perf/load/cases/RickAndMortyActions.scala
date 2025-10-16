package perf.load.cases

import io.gatling.core.Predef._
import io.gatling.http.Predef._

object RickAndMortyActions {
  val getCharacterIds = http("GET /character/1,183")
    .get("/character/1,183")
    .header("Accept", "application/json")
    .check(status is 200, jsonPath("$[*].id").findAll.saveAs("characterIds"))
}
