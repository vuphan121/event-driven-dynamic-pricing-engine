package com.vuphan121.pricingengine.spark.analytics

import org.apache.spark.sql._
import org.apache.spark.sql.functions._

object TrafficAnalytics {

  def demandSupplySummary(events: DataFrame): DataFrame = {

    events
      .groupBy(
        window(col("eventTime"), "1 hour"),
        col("geoGridId")
      )
      .agg(
        sum(when(col("eventType") === "Demand", 1).otherwise(0)).alias("demand_events"),
        sum(when(col("eventType") === "Supply", 1).otherwise(0)).alias("supply_events"),
        sum(when(col("eventType") === "Completion", 1).otherwise(0)).alias("completed_transactions")
      )
  }

  def fareAnalytics(events: DataFrame): DataFrame = {

    events
      .filter(col("eventType") === "Completion")
      .groupBy(
        window(col("eventTime"), "1 hour"),
        col("geoGridId")
      )
      .agg(
        avg("fareAmount").alias("avg_fare"),
        max("fareAmount").alias("max_fare"),
        count("*").alias("total_transactions")
      )
  }

  def geoTraffic(events: DataFrame): DataFrame = {

    events
      .groupBy(col("geoGridId"))
      .agg(
        count("*").alias("total_events"),
        approx_count_distinct("demandId").alias("unique_demand"),
        approx_count_distinct("supplyId").alias("unique_supply")
      )
  }
}