package amin;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class ownbot extends TelegramLongPollingBot {
    service service = new service();

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String sms = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();
            if (sms.equals("/start")){
                try {
                    execute(service.getnumber(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }

            }
            if (sms.equals("⬅\uFE0F Asosiy menu")){
                try {
                    execute(service.zakasadd(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }

            }
            if (sms.equals("⬅️ Ortga")){
                try {
                    execute(service.firstinline(chatId));
                } catch (TelegramApiException e) {
                    throw new RuntimeException(e);
                }
            }

        }
        if (update.hasMessage() && update.getMessage().hasContact()) {
            String sms = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();

            try {
                execute(service.intro(chatId,update));
                execute(service.retbtn(chatId));
                execute(service.firstinline(chatId));

            } catch (TelegramApiException e) {
                throw new RuntimeException(e);
            }

        }

        if (update.hasCallbackQuery()) {
            CallbackQuery cbq = update.getCallbackQuery();
            String data = cbq.getData();
            Long chatId = cbq.getMessage().getChatId();
            Integer messageId = cbq.getMessage().getMessageId();

            System.out.println(data);

            if (data.equals("buyurtmaID")) {
                try {

                    execute(new DeleteMessage(chatId.toString(), messageId));

                    execute(service.zakasadd(chatId));

                } catch (TelegramApiException e) {
                    e.printStackTrace();
                }
            }
        }


    }

    @Override
    public String getBotUsername() {
        return "@oqtepaaminbot";
    }

    @Override
    public String getBotToken() {
        return "8149500625:AAG6BE-uPImPySaLJQb6aFJaeXK4QF9os5g";
    }
}
