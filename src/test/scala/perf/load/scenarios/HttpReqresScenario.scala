package perf.load.scenarios

import io.gatling.core.Predef._
import io.gatling.core.structure.ScenarioBuilder
import perf.load.cases._

object HttpReqresScenario {
  def apply(): ScenarioBuilder = new HttpSherlockScenario().scn
}

class HttpReqresScenario {

  val scn: ScenarioBuilder = scenario("Http Reqres Scenario")
    .exec(HttpReqres.postCreate)     // 1) POST – получаем id
    .exec(HttpReqres.getSingleUser)  // 2) GET – подставляем тот же id

}