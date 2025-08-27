package com.tradingbot.strategy

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig
import com.tradingbot.core.model.Candle
import com.tradingbot.market.CandleStoreActor
import com.tradingbot.trading.OrderManagerActor

object StrategyActor {
  sealed trait Command
  final case class RsiUpdated(value: Double) extends Command
  final case class MaUpdated(maFast: Double, maSlow: Double) extends Command
  final case class MacdUpdated(macd: Double, macdSignal: Double) extends Command
  final case class OnBarClose(candle: Candle) extends Command

  def apply(cfg: BotConfig,
            candleStore: ActorRef[CandleStoreActor.Command],
            orderManager: ActorRef[OrderManagerActor.Command]): Behavior[Command] = Behaviors.setup { ctx =>

    var lastRsi = 50.0
    var lastMaFast = 0.0
    var lastMaSlow = 0.0
    var lastMacd = 0.0
    var lastMacdSignal = 0.0

    Behaviors.receiveMessage {
      case RsiUpdated(v) => lastRsi = v; Behaviors.same
      case MaUpdated(f, s) => lastMaFast = f; lastMaSlow = s; Behaviors.same
      case MacdUpdated(m, ms) => lastMacd = m; lastMacdSignal = ms; Behaviors.same
      case OnBarClose(c) =>
        val hist = lastMacd - lastMacdSignal
        val goLong = lastRsi > 30 && c.close > lastMaFast && hist > 0
        val goShort = lastRsi < 70 && c.close < lastMaFast && hist < 0
        if (goLong) orderManager ! OrderManagerActor.GoLong(c.close)
        else if (goShort) orderManager ! OrderManagerActor.GoShort(c.close)
        Behaviors.same
    }
  }
}
