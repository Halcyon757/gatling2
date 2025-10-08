package perf.load.scenarios

import io.gatling.core.Predef.{pace, scenario}
import io.gatling.core.structure.ScenarioBuilder
import perf.load.cases.PetActions
import scala.concurrent.duration._

object PetStoreScenario {
  def apply(): ScenarioBuilder = new PetStoreScenario().scn
}

class PetStoreScenario {

  val scn: ScenarioBuilder = scenario("Pet Store Scenario")
    .exec(PetActions.initPetId)
    .exec(PetActions.createPet)
    .pause(500.milliseconds)
    .exec(PetActions.findPetById)
    .pause(3.seconds, 10.seconds) // как будто thinkTime
    .repeat(_ => io.gatling.commons.validation.Success(3)) { // поллинг
      pace(2.seconds)
        .exec(PetActions.findPetById)
    }
    .exec(PetActions.updatePet)
}
