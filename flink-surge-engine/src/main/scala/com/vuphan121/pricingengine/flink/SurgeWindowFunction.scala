package com.vuphan121.pricingengine.flink

import org.apache.flink.streaming.api.scala.function.ProcessWindowFunction
import org.apache.flink.streaming.api.windowing.windows.TimeWindow
import org.apache.flink.util.Collector

import scala.collection.JavaConverters._

import com.vuphan121.pricingengine.flink.model._
import com.vuphan121.pricingengine.flink.pricing.SurgeCalculator

class SurgeWindowFunction
  extends ProcessWindowFunction[
    MarketplaceEvent,
    SurgeEvent,
    Int,
    TimeWindow] {

  override def process(
                        key: Int,
                        context: Context,
                        elements: Iterable[MarketplaceEvent],
                        out: Collector[SurgeEvent]
                      ): Unit = {

    var demand = 0L
    var supply = 0L

    elements.foreach {
      case _: DemandEvent => demand += 1
      case _: SupplyEvent => supply += 1
      case _ =>
    }

    val surge = SurgeCalculator.compute(demand, supply)

    val event = SurgeEvent(
      geoGridId = key,
      windowStart = context.window.getStart,
      windowEnd = context.window.getEnd,
      demandCount = demand,
      supplyCount = supply,
      surgeMultiplier = surge
    )

    out.collect(event)
  }
}