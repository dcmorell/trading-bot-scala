package com.tradingbot.core.model

import com.tradingbot.core.model.Side

final case class Position(
  side: Option[Side],
  qty: Double,
  entryPrice: Double,
  unrealizedPnl: Double,
  leverage: Double
)
