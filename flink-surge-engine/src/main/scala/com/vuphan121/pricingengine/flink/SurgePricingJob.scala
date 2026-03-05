package com.vuphan121.pricingengine.flink

import org.apache.flink.streaming.api.scala._
import org.apache.flink.connector.kafka.source.KafkaSource
import org.apache.flink.connector.kafka.source.enumerator.initializer.OffsetsInitializer
import org.apache.flink.api.common.serialization.SimpleStringSchema
import org.apache.flink.api.common.eventtime.WatermarkStrategy
import org.apache.flink.streaming.api.windowing.time.Time
import org.apache.flink.streaming.api.windowing.assigners.TumblingProcessingTimeWindows

import com.vuphan121.pricingengine.flink.parser.EventParser
import com.vuphan121.pricingengine.flink.model._

object SurgePricingJob {

  def main(args: Array[String]): Unit = {

    val env = StreamExecutionEnvironment.getExecutionEnvironment
    env.setParallelism(1)

    val kafkaSource = KafkaSource.builder[String]()
      .setBootstrapServers("localhost:9092")
      .setTopics("marketplace-events")
      .setGroupId("flink-surge-group")
      .setStartingOffsets(OffsetsInitializer.latest())
      .setValueOnlyDeserializer(new SimpleStringSchema())
      .build()

    val rawStream: DataStream[String] =
      env.fromSource(
        kafkaSource,
        WatermarkStrategy.noWatermarks(),
        "Kafka Source"
      )

    val events: DataStream[MarketplaceEvent] =
      rawStream
        .map(line => EventParser.parse(line))
        .filter(_ != null)

    val surgeStream: DataStream[SurgeEvent] =
      events
        .keyBy(_.geoGridId)
        .window(TumblingProcessingTimeWindows.of(Time.seconds(30)))
        .process(new SurgeWindowFunction())

    surgeStream.print()

    env.execute("Flink Surge Pricing Engine")
  }
}