package com.vuphan121.pricingengine.kafka

import java.time.Instant
import java.util.UUID
import scala.util.Random

class EventGenerator {

  private val random = new Random()

  private val minLat = 10.70
  private val maxLat = 10.90
  private val minLon = 106.60
  private val maxLon = 106.80

  private def randomLat(): Double =
    minLat + random.nextDouble() * (maxLat - minLat)

  private def randomLon(): Double =
    minLon + random.nextDouble() * (maxLon - minLon)

  def generateEvent(): MarketplaceEvent = {
    val lat = randomLat()
    val lon = randomLon()
    val gridId = GeoGridMapper.toGridId(lat, lon)
    val now = Instant.now()
    val id = UUID.randomUUID()

    random.nextInt(100) match {
      case x if x < 40 =>
        DemandEvent(
          id, now, gridId, lat, lon,
          demandId = UUID.randomUUID().toString,
          userId = s"user-${random.nextInt(1000)}"
        )

      case x if x < 80 =>
        SupplyEvent(
          id, now, gridId, lat, lon,
          supplyId = s"supply-${random.nextInt(500)}",
          status = if (random.nextBoolean()) "available" else "busy"
        )

      case x if x < 90 =>
        MatchEvent(
          id, now, gridId, lat, lon,
          demandId = UUID.randomUUID().toString,
          supplyId = s"supply-${random.nextInt(500)}"
        )

      case _ =>
        CompletionEvent(
          id, now, gridId, lat, lon,
          demandId = UUID.randomUUID().toString,
          supplyId = s"supply-${random.nextInt(500)}",
          fareAmount = random.nextDouble() * 20,
          distanceKm = random.nextDouble() * 15,
          durationSec = random.nextInt(1800)
        )
    }
  }
}