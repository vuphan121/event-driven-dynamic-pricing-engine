package com.vuphan121.pricingengine.flink.model

case class SurgeEvent(
                       geoGridId: Int,
                       windowStart: Long,
                       windowEnd: Long,
                       demandCount: Long,
                       supplyCount: Long,
                       surgeMultiplier: Double
                     )