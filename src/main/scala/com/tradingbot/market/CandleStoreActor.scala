package com.tradingbot.market

import akka.actor.typed.{Behavior}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.model.Candle

object CandleStoreActor {
  sealed trait Command
  final case class Append(candle: Candle) extends Command
  final case class Latest(replyTo: akka.actor.typed.ActorRef[Option[Candle]]) extends Command
  final case class GetLastN(n: Int, replyTo: akka.actor.typed.ActorRef[Vector[Candle]]) extends Command

  def apply(capacity: Int = 5000): Behavior[Command] = Behaviors.setup { context =>
    var buf = Vector.empty[Candle]

    Behaviors.receiveMessage {
      case Append(c) =>
        val appended = (buf :+ c).takeRight(capacity)
        buf = appended
        Behaviors.same

      case Latest(replyTo) =>
        replyTo ! buf.lastOption
        Behaviors.same

      case GetLastN(n, replyTo) =>
        replyTo ! buf.takeRight(n)
        Behaviors.same
    }
  }
}
