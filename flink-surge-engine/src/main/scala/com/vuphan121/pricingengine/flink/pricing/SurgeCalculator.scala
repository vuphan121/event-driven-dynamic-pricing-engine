package com.vuphan121.pricingengine.flink.pricing

object SurgeCalculator {

  def compute(demand: Long, supply: Long): Double = {

    if (supply == 0) return 3.0

    val ratio = demand.toDouble / supply.toDouble

    if (ratio <= 1.0) 1.0
    else if (ratio <= 1.5) 1.2
    else if (ratio <= 2.0) 1.5
    else if (ratio <= 3.0) 2.0
    else 3.0
  }

}