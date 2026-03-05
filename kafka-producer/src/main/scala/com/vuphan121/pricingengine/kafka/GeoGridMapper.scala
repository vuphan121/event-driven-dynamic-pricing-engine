package com.vuphan121.pricingengine.kafka

object GeoGridMapper {
  private val minLat = 10.70
  private val maxLat = 10.90
  private val minLon = 106.60
  private val maxLon = 106.80

  private val gridRows = 10
  private val gridCols = 10

  def toGridId(lat: Double, lon: Double): Int = {
    val row = (((lat - minLat) / (maxLat - minLat)) * gridRows)
      .toInt
      .max(0)
      .min(gridRows - 1)

    val col = (((lon - minLon) / (maxLon - minLon)) * gridCols)
      .toInt
      .max(0)
      .min(gridCols - 1)

    row * gridCols + col
  }
}