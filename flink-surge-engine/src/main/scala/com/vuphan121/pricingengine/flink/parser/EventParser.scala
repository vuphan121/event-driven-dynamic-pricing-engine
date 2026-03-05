package com.vuphan121.pricingengine.flink.parser

import com.fasterxml.jackson.databind.ObjectMapper
import com.vuphan121.pricingengine.flink.model._

object EventParser {

  val mapper = new ObjectMapper()

  def parse(json: String): MarketplaceEvent = {

    val node = mapper.readTree(json)

    val eventType = node.get("eventType").asText()
    val eventId = node.get("eventId").asText()
    val eventTime = (node.get("eventTime").asDouble() * 1000).toLong
    val geoGridId = node.get("geoGridId").asInt()

    eventType match {

      case "Demand" =>
        DemandEvent(
          eventId,
          eventTime,
          geoGridId,
          node.get("userId").asText()
        )

      case "Supply" =>
        SupplyEvent(
          eventId,
          eventTime,
          geoGridId,
          node.get("supplyId").asText()
        )

      case _ =>
        null
    }
  }
}