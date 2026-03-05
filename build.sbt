ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "2.12.18"

lazy val root = (project in file("."))
  .aggregate(kafkaProducer, flinkEngine, sparkBatch)
  .settings(
    name := "event-driven-dynamic-pricing-engine"
  )

lazy val kafkaProducer = (project in file("kafka-producer"))
  .settings(
    name := "kafka-producer",
    libraryDependencies ++= Seq(
      "org.apache.kafka" % "kafka-clients" % "3.7.0",
      "com.fasterxml.jackson.module" %% "jackson-module-scala" % "2.15.2",
      "com.fasterxml.jackson.datatype" % "jackson-datatype-jsr310" % "2.15.2"
    )
  )

lazy val flinkEngine = (project in file("flink-surge-engine"))
  .settings(
    name := "flink-surge-engine",
    libraryDependencies ++= Seq(
      "org.apache.flink" %% "flink-scala" % "1.17.2",
      "org.apache.flink" %% "flink-streaming-scala" % "1.17.2",
      "org.apache.flink" % "flink-clients" % "1.17.2",
      "org.apache.flink" % "flink-connector-kafka" % "3.0.2-1.17",
      "org.apache.flink" % "flink-connector-base" % "1.17.2",
      "org.slf4j" % "slf4j-simple" % "2.0.9"
    )
  )

lazy val sparkBatch = (project in file("spark-batch-analytics"))
  .settings(
    name := "spark-batch-analytics",
    libraryDependencies ++= Seq(
      "org.apache.spark" %% "spark-core" % "3.5.1",
      "org.apache.spark" %% "spark-sql" % "3.5.1",
      "org.apache.spark" %% "spark-streaming" % "3.5.1",
      "org.apache.spark" %% "spark-sql-kafka-0-10" % "3.5.1"
    )
  )