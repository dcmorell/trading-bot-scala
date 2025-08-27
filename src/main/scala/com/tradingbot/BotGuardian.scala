package com.tradingbot

import akka.actor.typed.{ActorRef, Behavior}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.market.MarketDataActor
import com.tradingbot.strategy.StrategyActor
import com.tradingbot.trading.OrderManagerActor

object BotGuardian {
  sealed trait Command
  case object Start extends Command

  def apply(): Behavior[Command] = Behaviors.setup { ctx =>
    val marketDataActor = ctx.spawn(MarketDataActor(), "MarketDataActor")
    val strategyActor = ctx.spawn(StrategyActor(marketDataActor), "StrategyActor")
    val orderManagerActor = ctx.spawn(OrderManagerActor(strategyActor), "OrderManagerActor")

    Behaviors.receiveMessage {
      case Start =>
        ctx.log.info("BotGuardian started all actors")
        Behaviors.same
    }
  }
}
