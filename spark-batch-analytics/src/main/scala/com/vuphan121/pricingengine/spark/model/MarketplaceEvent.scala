package com.vuphan121.pricingengine.spark.model

import java.sql.Timestamp

case class MarketplaceEvent(
  eventId: String,
  eventType: String,
  eventTime: Timestamp,
  geoGridId: Int,
  latitude: Double,
  longitude: Double,
  demandId: Option[String],
  supplyId: Option[String],
  fareAmount: Option[Double]
)