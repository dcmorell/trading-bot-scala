package com.tradingbot.market

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig
import com.tradingbot.core.model.Candle
import com.tradingbot.market.CandleStoreActor.Append

object MarketDataActor {
  sealed trait Command
  private case object Tick extends Command // placeholder heartbeat
  final case class InjectCandle(candle: Candle) extends Command // for tests/backtest

  def apply(cfg: BotConfig, store: ActorRef[CandleStoreActor.Command]): Behavior[Command] = Behaviors.setup { ctx =>
    import scala.concurrent.duration._
    implicit val ec = ctx.executionContext
    ctx.system.scheduler.scheduleAtFixedRate(2.seconds, 2.seconds) { () =>
      ctx.self ! Tick
    }

    Behaviors.receiveMessage {
      case Tick =>
        // placeholder: in real impl, nothing here
        Behaviors.same
      case InjectCandle(c) =>
        store ! Append(c)
        Behaviors.same
    }
  }
}
