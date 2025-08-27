package com.tradingbot.core.config

import com.typesafe.config.ConfigFactory

final case class BotConfig(
  mode: String,                 // testnet | binance-live | backtest
  symbol: String,
  timeframe: String,
  takeProfitPercent: Double,
  stopLossPercent: Double,
  orderSizePercent: Double
)

object BotConfig {
  def load(): BotConfig = {
    val conf = ConfigFactory.load()
    val bot = conf.getConfig("bot")
    BotConfig(
      mode = bot.getString("mode"),
      symbol = bot.getString("symbol"),
      timeframe = bot.getString("timeframe"),
      takeProfitPercent = bot.getDouble("takeProfitPercent"),
      stopLossPercent = bot.getDouble("stopLossPercent"),
      orderSizePercent = bot.getDouble("orderSizePercent")
    )
  }
}
