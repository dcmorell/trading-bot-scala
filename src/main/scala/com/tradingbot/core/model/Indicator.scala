package com.tradingbot.core.model

sealed trait IndicatorSignalType
object IndicatorSignalType {
  case object CrossUp extends IndicatorSignalType
  case object CrossDown extends IndicatorSignalType
  case object Neutral extends IndicatorSignalType
}

final case class IndicatorValues(
  rsi: Double,
  maFast: Double,
  maSlow: Double,
  macd: Double,
  macdSignal: Double
)
