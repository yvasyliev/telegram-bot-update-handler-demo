package io.github.yvasyliev.telegram.bot;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.concurrent.ExecutorService;

@Slf4j
public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            log.error("Please provide exactly two bot tokens as arguments.");
            return;
        }

        var botsApplication = new TelegramBotsLongPollingApplication();

        try {
            botsApplication.registerBot(args[0], new UpdateConsumer("Bot1"));
            botsApplication.registerBot(args[1], new UpdateConsumer("Bot2"));
        } catch (TelegramApiException e) {
            log.error("Failed to register bots", e);
        }
    }

    @RequiredArgsConstructor
    private static class UpdateConsumer implements LongPollingSingleThreadUpdateConsumer {
        private final String name;

        @Override
        public void consume(Update update) {
            var text = update.hasMessage() ? update.getMessage().getText() : null;

            if (text == null) {
                log.warn("{} got unsupported update: {}", name, update);
                return;
            }

            log.info("{} got message: '{}'", name, text);

            if ("/stop".equals(text) && updatesProcessorExecutor instanceof ExecutorService executorService) {
                log.info("{} is stopping the executor service.", name);

                executorService.shutdown();

                log.info("{} has been stopped.", name);
            }
        }
    }
}
