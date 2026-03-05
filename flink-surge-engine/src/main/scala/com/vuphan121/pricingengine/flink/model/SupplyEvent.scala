package com.vuphan121.pricingengine.flink.model

case class SupplyEvent(
                        eventId: String,
                        eventTime: Long,
                        geoGridId: Int,
                        driverId: String
                      ) extends MarketplaceEvent