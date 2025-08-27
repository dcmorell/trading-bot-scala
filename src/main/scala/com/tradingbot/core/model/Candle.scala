package com.tradingbot.core.model

final case class Candle(
  ts: Long,
  open: Double,
  high: Double,
  low: Double,
  close: Double,
  volume: Double,
  closed: Boolean
)
