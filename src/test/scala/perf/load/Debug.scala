package perf.load

import io.gatling.core.Predef._
import org.galaxio.gatling.config.SimulationConfig._
import perf.load.scenarios._
import scala.concurrent.duration._

class Debug extends Simulation {

  setUp(
    HttpSherlockScenario().inject(atOnceUsers(4)),
  ).protocols(
    httpProtocol,
  ).assertions(
    global.responseTime.mean.lt(500),
    global.successfulRequests.percent.gt(99)
  ).maxDuration(testDuration)


}