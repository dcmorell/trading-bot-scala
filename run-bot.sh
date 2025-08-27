#!/bin/bash

# Usage: ./run-bot.sh test   or ./run-bot.sh live  or ./run-bot.sh backtest

MODE="$1"

if [ -z "$MODE" ]; then
  echo "Usage: $0 <mode: test|live|backtest>"
  exit 1
fi

# Load .env variables
export $(grep -v '^#' .env | xargs)

# Set KEY_BINANCE depending on mode
if [ "$MODE" = "test" ]; then
  export API_KEY="$KEY_TESTNET"
  export API_SECRET="$SECRET_TESTNET"
elif [ "$MODE" = "backtest" ]; then
  export API_KEY="$KEY_TESTNET"
  export API_SECRET="$SECRET_TESTNET"
elif [ "$MODE" = "live" ]; then
  export API_KEY="$KEY_LIVE"
  export API_SECRET="$SECRET_LIVE"
else
  echo "Unknown mode: $MODE"
  exit 1
fi

echo "Running bot in $MODE mode with API_KEY=$API_KEY"

# Run your bot
java -jar target/trading-bot-scala-1.0-SNAPSHOT.jar
