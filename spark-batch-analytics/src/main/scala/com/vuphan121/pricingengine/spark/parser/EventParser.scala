package com.vuphan121.pricingengine.spark.parser

import org.apache.spark.sql._
import org.apache.spark.sql.types._

object EventParser {

  val schema = new StructType()
    .add("eventId", StringType)
    .add("eventType", StringType)
    .add("eventTime", DoubleType)
    .add("geoGridId", IntegerType)
    .add("latitude", DoubleType)
    .add("longitude", DoubleType)
    .add("demandId", StringType)
    .add("supplyId", StringType)
    .add("fareAmount", DoubleType)

  def parseKafkaStream(spark: SparkSession, kafkaDF: DataFrame): DataFrame = {

    import org.apache.spark.sql.functions._

    kafkaDF
      .selectExpr("CAST(value AS STRING)")
      .select(from_json(col("value"), schema).alias("data"))
      .select("data.*")
      .withColumn("eventTime", from_unixtime(col("eventTime")).cast("timestamp"))
  }
}