package com.tradingbot

import akka.actor.typed.ActorSystem
import akka.http.scaladsl.Http
import akka.http.scaladsl.server.Directives._

object MetricsServer {
  def start()(implicit system: ActorSystem[_]): Unit = {
    val route =
      path("metrics") {
        get {
          complete {
            // Return metrics in Prometheus format
            "trading_bot_active_orders 5\ntrading_bot_open_positions 2"
          }
        }
      }

    val host = "0.0.0.0"  // listen on all network interfaces
    val port = 8080        // pick any free port

    Http().newServerAt(host, port).bind(route)
    println(s"Metrics server running at http://$host:$port/metrics")
  }
}
