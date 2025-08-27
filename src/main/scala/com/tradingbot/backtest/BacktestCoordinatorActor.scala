package com.tradingbot.backtest

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig
import com.tradingbot.core.model.Candle
import com.tradingbot.market.{CandleStoreActor, MarketDataActor}
import com.tradingbot.strategy.StrategyActor

object BacktestCoordinatorActor {
  sealed trait Command
  case object Start extends Command

  def apply(cfg: BotConfig,
            store: ActorRef[CandleStoreActor.Command],
            strategy: ActorRef[StrategyActor.Command]): Behavior[Command] = Behaviors.setup { ctx =>

    Behaviors.receiveMessage {
      case Start =>
        ctx.log.info("Backtest started (stub)")
        Behaviors.same
    }
  }
}
