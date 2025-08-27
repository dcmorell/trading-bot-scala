package com.tradingbot.indicators

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.model.Candle
import com.tradingbot.strategy.StrategyActor

object MACDActor {
  sealed trait Command
  final case class OnCandle(candle: Candle) extends Command
  final case class Subscribe(strategy: ActorRef[StrategyActor.Command]) extends Command

  def apply(fast: Int = 12, slow: Int = 26, signal: Int = 9): Behavior[Command] = Behaviors.setup { ctx =>
    var closes = Vector.empty[Double]
    var subscribers = Set.empty[ActorRef[StrategyActor.Command]]
    Behaviors.receiveMessage {
      case Subscribe(s) =>
        subscribers += s; Behaviors.same
      case OnCandle(c) =>
        if (c.closed) {
          closes = (closes :+ c.close).takeRight(slow * 5)
          val macd = 0.0 // TODO: compute
          val macdSignal = 0.0
          subscribers.foreach(_ ! StrategyActor.MacdUpdated(macd, macdSignal))
        }
        Behaviors.same
    }
  }
}
