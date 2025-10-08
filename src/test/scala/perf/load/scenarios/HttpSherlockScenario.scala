package perf.load.scenarios

import io.gatling.core.Predef.scenario
import io.gatling.core.structure.ScenarioBuilder
import perf.load.cases.HttpSherlockActions
import perf.load.feeders.SherlockUsersFeeder

object HttpSherlockScenario {
  def apply(): ScenarioBuilder = new HttpSherlockScenario().scn
}

class HttpSherlockScenario {

  val scn: ScenarioBuilder = scenario("Http Sherlock Scenario")
    .feed(SherlockUsersFeeder.loginQueue)
    .exec(HttpSherlockActions.postLogin)
    // .exec(HttpSherlockActions.getUserInfo)

}
