package com.vuphan121.pricingengine.kafka

import java.time.Instant
import java.util.UUID

sealed trait MarketplaceEvent {
  def eventId: UUID
  def eventType: EventType
  def eventTime: Instant
  def geoGridId: Int
  def latitude: Double
  def longitude: Double
}

sealed trait EventType
object EventType {
  case object Demand extends EventType
  case object Supply extends EventType
  case object Match extends EventType
  case object Completion extends EventType
}

final case class DemandEvent(
  eventId: UUID,
  eventTime: Instant,
  geoGridId: Int,
  latitude: Double,
  longitude: Double,
  demandId: String,
  userId: String
) extends MarketplaceEvent {
  val eventType: EventType = EventType.Demand
}

final case class SupplyEvent(
  eventId: UUID,
  eventTime: Instant,
  geoGridId: Int,
  latitude: Double,
  longitude: Double,
  supplyId: String,
  status: String
) extends MarketplaceEvent {
  val eventType: EventType = EventType.Supply
}

final case class MatchEvent(
  eventId: UUID,
  eventTime: Instant,
  geoGridId: Int,
  latitude: Double,
  longitude: Double,
  demandId: String,
  supplyId: String
) extends MarketplaceEvent {
  val eventType: EventType = EventType.Match
}

final case class CompletionEvent(
  eventId: UUID,
  eventTime: Instant,
  geoGridId: Int,
  latitude: Double,
  longitude: Double,
  demandId: String,
  supplyId: String,
  fareAmount: Double,
  distanceKm: Double,
  durationSec: Int
) extends MarketplaceEvent {
  val eventType: EventType = EventType.Completion
}