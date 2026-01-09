# Telegram Bot Update Handler Demo

A simple demo to reproduce a bug in the `LongPollingSingleThreadUpdateConsumer` class from the `telegrambots-longpolling` library.

## Requirements

- Java 17
- Two Telegram bots (you can create them using [BotFather](https://telegram.me/BotFather))

## Quick Start

1. Clone this repository.

   ```shell
   git clone https://github.com/yvasyliev/telegram-bot-update-handler-demo.git
   cd telegram-bot-update-handler-demo
   ```
   
2. Run the application.

   ```shell
   ./gradlew run --args="$BOT_TOKEN_1 $BOT_TOKEN_2"
   ```
   
   - Replace `$BOT_TOKEN_1` and `$BOT_TOKEN_2` with the actual tokens of your Telegram bots.
