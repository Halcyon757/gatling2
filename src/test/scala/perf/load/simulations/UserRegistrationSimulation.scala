package perf.load.simulations

import io.gatling.core.Predef._
import io.gatling.http.Predef._
import utils.DataGenerator

class UserRegistrationSimulation extends Simulation {

  private val httpProtocol = http
    // а куда надо было?)
    .baseUrl("http://localhost:8080")
    .acceptHeader("application/json")
    .contentTypeHeader("application/json")

  private val scn = scenario("Register users")
    .exec { session =>
      val userData = DataGenerator.randomUser()
      session
        .set("name",  userData("name"))
        .set("email", userData("email"))
    }
    .exec(
      http("Register user")
        .post("/api/users")
        .body(StringBody("""{ "name": "#{name}", "email": "#{email}" }"""))
        .asJson
        .check(status.in(200, 201))
    )

  setUp(
    scn.inject(rampUsers(10).during(10))
  ).protocols(httpProtocol)
}
