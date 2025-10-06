package perf.load.cases

import io.gatling.core.Predef._
import io.gatling.http.Predef._

object HttpSherlockActions {
  val postLogin = http("POST /api/token/")
    .post("/api/token/")
    .header("Accept", "application/json")
    .body(StringBody("""{"username": "sherlock", "password": "password1"}"""))
    .asJson
    .check(status is 200,
      jsonPath("$.access").saveAs("accessToken"),
      jsonPath("$.user_id").saveAs("userId"))

  val getUserInfo = http("GET /profile/#{userId}/")
    .get("/profile/#{userId}/")
    .header("Accept", "application/json")
    .header("Authorization", "Bearer #{accessToken}")
    .check(status is 200,
      jsonPath("$.flag").isNull,
  jsonPath("$.is_privileged").is("false"))
}
