package com.tradingbot.trading

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig

object OrderManagerActor {
  sealed trait Command
  final case class GoLong(price: Double) extends Command
  final case class GoShort(price: Double) extends Command
  case object ListOpenOrders extends Command
  final case class ClosePosition(id: String) extends Command

  def apply(cfg: BotConfig, risk: ActorRef[RiskManagerActor.Command]): Behavior[Command] = Behaviors.setup { ctx =>
    Behaviors.receiveMessage {
      case GoLong(price) =>
        ctx.log.info(s"Enter LONG at {}", price)
        Behaviors.same
      case GoShort(price) =>
        ctx.log.info(s"Enter SHORT at {}", price)
        Behaviors.same
      case ListOpenOrders =>
        ctx.log.info("List open orders (stub)")
        Behaviors.same
      case ClosePosition(id) =>
        ctx.log.info(s"Close position {}", id)
        Behaviors.same
    }
  }
}
