package com.vuphan121.pricingengine.kafka

import org.apache.kafka.clients.producer.{KafkaProducer, ProducerRecord}
import com.fasterxml.jackson.module.scala.DefaultScalaModule
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule


object EventProducer {

  private val topic = "marketplace-events"

  def main(args: Array[String]): Unit = {

    val producer = new KafkaProducer[String, String](ProducerConfig.kafkaProps)
    val generator = new EventGenerator()

    val mapper = new ObjectMapper()
    mapper.registerModule(DefaultScalaModule)
    mapper.registerModule(new JavaTimeModule())

    sys.addShutdownHook {
      println("Shutting down producer...")
      producer.close()
    }

    while (true) {
      val event = generator.generateEvent()
      val key = event.geoGridId.toString
      val value = mapper.writeValueAsString(event)

      val record = new ProducerRecord[String, String](topic, key, value)

      producer.send(record)

      Thread.sleep(200)
    }
  }
}