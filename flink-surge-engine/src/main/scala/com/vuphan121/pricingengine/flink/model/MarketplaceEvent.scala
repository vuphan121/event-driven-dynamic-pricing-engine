package com.vuphan121.pricingengine.flink.model

trait MarketplaceEvent {
  def eventId: String
  def eventTime: Long
  def geoGridId: Int
}