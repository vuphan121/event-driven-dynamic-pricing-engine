package com.vuphan121.pricingengine.kafka

import java.util.Properties

object ProducerConfig {

  def kafkaProps: Properties = {
    val props = new Properties()

    props.put("bootstrap.servers", "localhost:9092")
    props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer")
    props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer")

    props.put("acks", "all")
    props.put("retries", "5")
    props.put("enable.idempotence", "true")

    props.put("linger.ms", "5")
    props.put("batch.size", "32768")

    props
  }
}