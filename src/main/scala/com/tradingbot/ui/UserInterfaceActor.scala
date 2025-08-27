package com.tradingbot.ui

import akka.actor.typed.{Behavior, ActorRef}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig
import com.tradingbot.trading.{OrderManagerActor, RiskManagerActor}
import com.tradingbot.strategy.StrategyActor

object UserInterfaceActor {
  sealed trait Command
  final case class Input(line: String) extends Command

  def apply(cfg: BotConfig,
            order: ActorRef[OrderManagerActor.Command],
            strategy: ActorRef[StrategyActor.Command]): Behavior[Command] = Behaviors.setup { ctx =>
    ctx.log.info("CLI ready. Commands: orders | close <id> | set sl <pct> | set tp <pct>")

    Behaviors.receiveMessage {
      case Input(line) =>
        val parts = line.trim.split("""\s+""").toList
        parts match {
          case "orders" :: Nil =>
            order ! OrderManagerActor.ListOpenOrders
          case "close" :: id :: Nil =>
            order ! OrderManagerActor.ClosePosition(id)
          case "set" :: "sl" :: pct :: Nil =>
            ctx.log.info(s"(stub) set SL% to {}", pct)
          case "set" :: "tp" :: pct :: Nil =>
            ctx.log.info(s"(stub) set TP% to {}", pct)
          case _ =>
            ctx.log.info("Unknown command: {}", line)
        }
        Behaviors.same
    }
  }
}
