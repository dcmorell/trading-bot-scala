package com.tradingbot.market

import com.tradingbot.core.model._

trait BinanceClient {
  def accountBalance(): Double
  def position(symbol: String): Position
  def place(order: Order): Unit
  def cancel(clientOrderId: String): Unit
  def openOrders(symbol: String): List[Order]
}
