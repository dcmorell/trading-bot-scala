package com.tradingbot.trading

import akka.actor.typed.{Behavior}
import akka.actor.typed.scaladsl.Behaviors
import com.tradingbot.core.config.BotConfig

object RiskManagerActor {
  sealed trait Command
  final case class UpdateStopLossPct(pct: Double) extends Command
  final case class UpdateTakeProfitPct(pct: Double) extends Command

  def apply(cfg: BotConfig): Behavior[Command] = Behaviors.setup { ctx =>
    var sl = cfg.stopLossPercent
    var tp = cfg.takeProfitPercent

    Behaviors.receiveMessage {
      case UpdateStopLossPct(p) =>
        sl = p; ctx.log.info(s"Updated SL% to {}", p); Behaviors.same
      case UpdateTakeProfitPct(p) =>
        tp = p; ctx.log.info(s"Updated TP% to {}", p); Behaviors.same
    }
  }
}
