package com.vuphan121.pricingengine.spark

import org.apache.spark.sql.SparkSession
import com.vuphan121.pricingengine.spark.parser.EventParser
import com.vuphan121.pricingengine.spark.analytics.TrafficAnalytics

object BatchAnalyticsJob {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Marketplace Batch Analytics")
      .master("local[*]")
      .getOrCreate()

    val kafkaDF = spark
      .read
      .format("kafka")
      .option("kafka.bootstrap.servers", "localhost:9092")
      .option("subscribe", "marketplace-events")
      .option("startingOffsets", "earliest")
      .load()

    val events = EventParser.parseKafkaStream(spark, kafkaDF)

    val demandSupply = TrafficAnalytics.demandSupplySummary(events)
    val fareStats = TrafficAnalytics.fareAnalytics(events)
    val geoTraffic = TrafficAnalytics.geoTraffic(events)

    demandSupply.show()
    fareStats.show()
    geoTraffic.show()

    spark.stop()
  }
}