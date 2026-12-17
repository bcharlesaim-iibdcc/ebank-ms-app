package org.sid.ebankbot.telegram;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.longpolling.BotSession;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Configuration
public class TelegramConfig {

    @Bean
    public BotSession telegramSession(
            TelegramBotsLongPollingApplication application,
            TelegramBot telegramBot,
            @Value("${telegram.bot.token}") String token
    ) throws TelegramApiException {

        return application.registerBot(token, telegramBot);
    }
}