package com.tradingbot.indicators

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.model.Candle
import com.tradingbot.strategy.StrategyActor

object MAActor {
  sealed trait Command
  final case class OnCandle(candle: Candle) extends Command
  final case class Subscribe(strategy: ActorRef[StrategyActor.Command]) extends Command

  def apply(short: Int = 20, long: Int = 50): Behavior[Command] = Behaviors.setup { ctx =>
    var closes = Vector.empty[Double]
    var subscribers = Set.empty[ActorRef[StrategyActor.Command]]

    def sma(values: Vector[Double], period: Int): Double = {
      if (values.isEmpty) 0.0 else values.takeRight(period).sum / math.min(values.size, period)
    }

    Behaviors.receiveMessage {
      case Subscribe(s) =>
        subscribers += s; Behaviors.same
      case OnCandle(c) =>
        if (c.closed) {
          closes = (closes :+ c.close).takeRight(math.max(long, short) * 5)
          val maFast = sma(closes, short)
          val maSlow = sma(closes, long)
          subscribers.foreach(_ ! StrategyActor.MaUpdated(maFast, maSlow))
        }
        Behaviors.same
    }
  }
}
