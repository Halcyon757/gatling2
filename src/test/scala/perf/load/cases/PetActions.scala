package perf.load.cases

import io.gatling.core.Predef._
import io.gatling.http.Predef._

object PetActions {

  val initPetId =
    exec { s =>
      val unique = 10_000 + s.userId
      s.set("petId", unique)
    }

  val createPet = http("POST /pet")
    .post("/pet")
    .header("Accept", "application/json")
    .body(StringBody(
      s"""
        |{
        |  "id": #{petId},
        |  "name": "doggie",
        |  "category": {
        |    "id": 1,
        |    "name": "Dogs"
        |  },
        |  "photoUrls": [
        |    "string"
        |  ],
        |  "tags": [
        |    {
        |      "id": 0,
        |      "name": "string"
        |    }
        |  ],
        |  "status": "available"
        |}
        |""".stripMargin))
    .asJson
    .check(status is 200, jsonPath("$.id").saveAs("petId"))

  val findPetById = http("GET /pet/#{petId}")
    .get("/pet/#{petId}")
//    .header("Accept", "application/json")
//    .body(StringBody())
    .check(status is 200, jsonPath("$.name").saveAs("petName"))

  val updatePet = http("PUT /pet")
    .put("/pet")
    .header("Accept", "application/json")
    .body(StringBody(
      """
         |{
         |  "id": #{petId},
         |  "name": "#{petName}_#{petId}",
         |  "category": {
         |    "id": 1,
         |    "name": "Dogs"
         |  },
         |  "photoUrls": [
         |    "string"
         |  ],
         |  "tags": [
         |    {
         |      "id": 0,
         |      "name": "string"
         |    }
         |  ],
         |  "status": "available"
         |}
         |""".stripMargin))
    .asJson
    .check(status is 200)




}
