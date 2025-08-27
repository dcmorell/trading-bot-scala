package com.tradingbot.core.model

sealed trait Side
case object LongSide extends Side
case object ShortSide extends Side

final case class Order(
  clientId: String,
  side: Side,
  qty: Double,
  price: Option[Double] = None,
  reduceOnly: Boolean = false
)
