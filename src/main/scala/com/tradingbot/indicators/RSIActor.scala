package com.tradingbot.indicators

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.model.{Candle}
import com.tradingbot.strategy.StrategyActor

object RSIActor {
  sealed trait Command
  final case class OnCandle(candle: Candle) extends Command
  final case class Subscribe(strategy: ActorRef[StrategyActor.Command]) extends Command

  def apply(period: Int = 14): Behavior[Command] = Behaviors.setup { ctx =>
    var closes = Vector.empty[Double]
    var subscribers = Set.empty[ActorRef[StrategyActor.Command]]

    Behaviors.receiveMessage {
      case Subscribe(s) =>
        subscribers += s; Behaviors.same
      case OnCandle(c) =>
        if (c.closed) {
          closes = (closes :+ c.close).takeRight(period * 5)
          val rsi = if (closes.size >= period) 50.0 else 50.0 // TODO: compute real RSI
          subscribers.foreach(_ => ())
          subscribers.foreach(_ ! StrategyActor.RsiUpdated(rsi))
        }
        Behaviors.same
    }
  }
}
