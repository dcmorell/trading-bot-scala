package com.tradingbot

object Main extends App {
  import akka.actor.typed.ActorSystem

  val cfg = com.tradingbot.core.config.BotConfig.load() // adjust to your config

  implicit val system: ActorSystem[BotGuardian.Command] =
    ActorSystem(BotGuardian(cfg), "TradingBotSystem")

  // Start metrics server
  MetricsServer.start()

  // Start the bot
  system ! BotGuardian.Start
}
