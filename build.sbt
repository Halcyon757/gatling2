import Dependencies._

enablePlugins(GatlingPlugin)

lazy val root = (project in file("."))
  .settings(
    inThisBuild(
      List(
        organization := "perf",
        scalaVersion := "2.13.16",
        version      := "0.1.0"
      )
    ),

    name := "load",

    // репозитории
    resolvers += "confluent" at "https://packages.confluent.io/maven/",

    // зависимости из вашего Dependencies._
    libraryDependencies ++= gatling,
    libraryDependencies ++= gatlingPicatinny,
    libraryDependencies ++= janino,
    libraryDependencies ++= amqpPlugin,
    libraryDependencies ++= kafkaPlugin,
    libraryDependencies ++= kafkaSerializer,
    libraryDependencies ++= avro4s,
    libraryDependencies ++= jdbcPlugin,
    libraryDependencies ++= postgresJdbc,

    libraryDependencies += "com.google.code.gson" % "gson" % "2.11.0",

    libraryDependencies += ("com.github.javafaker" % "javafaker" % "1.0.2")
      .exclude("org.yaml", "snakeyaml"),

    libraryDependencies += "org.yaml" % "snakeyaml" % "2.4",

    dependencyOverrides += "org.yaml" % "snakeyaml" % "2.4",

    scalacOptions ++= Seq(
      "-encoding", "UTF-8",
      "-Xfatal-warnings",
      "-deprecation",
      "-feature",
      "-unchecked",
      "-language:implicitConversions",
      "-language:higherKinds",
      "-language:existentials",
      "-language:postfixOps"
    )
  )