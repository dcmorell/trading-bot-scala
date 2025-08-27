package com.tradingbot

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.market.{MarketDataActor, CandleStoreActor}
import com.tradingbot.strategy.StrategyActor
import com.tradingbot.trading.{OrderManagerActor, RiskManagerActor}
import com.tradingbot.core.config.BotConfig

object BotGuardian {
  sealed trait Command
  case object Start extends Command

  def apply(cfg: BotConfig): Behavior[Command] = Behaviors.setup { ctx =>
    // low-level dependencies
    val candleStore = ctx.spawn(CandleStoreActor(), "CandleStore")
    val riskManager = ctx.spawn(RiskManagerActor(cfg), "RiskManager")

    // main actors
    val marketDataActor = ctx.spawn(MarketDataActor(cfg, candleStore), "MarketDataActor")
    val orderManager    = ctx.spawn(OrderManagerActor(cfg, riskManager), "OrderManagerActor")
    val strategyActor   = ctx.spawn(StrategyActor(cfg, candleStore, orderManager), "StrategyActor")

    Behaviors.receiveMessage {
      case Start =>
        ctx.log.info("BotGuardian started all actors")
        Behaviors.same
    }
  }
}
