package com.vuphan121.pricingengine.flink.model

case class DemandEvent(
                        eventId: String,
                        eventTime: Long,
                        geoGridId: Int,
                        userId: String
                      ) extends MarketplaceEvent