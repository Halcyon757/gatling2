package perf.load.feeders

import io.gatling.core.Predef._

object SherlockUsersFeeder {

  val loginQueue = csv("data/users.csv").queue

  val loginCircular = csv("data/users.csv").circular
}
