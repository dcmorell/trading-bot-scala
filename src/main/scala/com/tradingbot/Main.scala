package com.tradingbot

object Main extends App {
  import akka.actor.typed.ActorSystem

  implicit val system: ActorSystem[BotGuardian.Command] = ActorSystem(BotGuardian(), "TradingBotSystem")

  // Start metrics server
  MetricsServer.start()

  // Start the bot
  system ! BotGuardian.Start
}
