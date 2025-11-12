package amin;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class service {

    public static SendMessage intro(Long chatId, Update update) {
        SendMessage SM = new SendMessage();
        String name = update.getMessage().getFrom().getFirstName();
        SM.setChatId(chatId.toString());
        SM.setText("Assalomu alaykum " + name + ". Men Oqtepa Lavash yetkazib berish xizmati botiman!\n" +
                "Привет " + name + "! Я бот службы доставки Oqtepa Lavash!\n" +
                "Hi " + name + "! I am Oqtepa Lavash delivery service bot!");
        return SM;
    }

    public static SendMessage getnumber(Long chatId) {
        SendMessage SM = new SendMessage();
        SM.setChatId(chatId.toString());
        SM.setText("Iltimos Telefon Raqamingizni bering");

        ReplyKeyboardMarkup rkm = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowlist = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton btn = new KeyboardButton();

        btn.setText("share contact");
        btn.setRequestContact(true);
        row.add(btn);
        rowlist.add(row);

        rkm.setResizeKeyboard(true);
        rkm.setKeyboard(rowlist);
        SM.setReplyMarkup(rkm);
        return SM;
    }

    public static SendMessage retbtn(Long chatId) {
        SendMessage SM = new SendMessage();
        SM.setChatId(chatId.toString());
        SM.setText("\nQuyidagilardan birini tanlang");
        ReplyKeyboardMarkup rkm = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowlist = new ArrayList<>();
        KeyboardRow row = new KeyboardRow();
        KeyboardButton btn = new KeyboardButton();
        btn.setText("⬅\uFE0F Asosiy menu");
        btn.setRequestContact(true);
        row.add(btn);
        rowlist.add(row);
        rkm.setResizeKeyboard(true);
        rkm.setKeyboard(rowlist);
        SM.setReplyMarkup(rkm);
        return SM;

    }

    public static SendMessage firstinline(Long chatId) {
        SendMessage SM = new SendMessage();
        SM.setChatId(chatId.toString());
        SM.setText("Buyurtmani birga joylashtiramizmi? \uD83E\uDD17");

        InlineKeyboardMarkup imk = new InlineKeyboardMarkup();
        List<List<InlineKeyboardButton>> rowlist = new ArrayList<>();
        List<InlineKeyboardButton> row = new ArrayList<>();
        InlineKeyboardButton btn = new InlineKeyboardButton();
        btn.setText("\uD83D\uDED2 Buyurtma berish");
        btn.setCallbackData("buyurtmaID");
        row.add(btn);
        rowlist.add(row);

        List<InlineKeyboardButton> row2 = new ArrayList<>();
        InlineKeyboardButton btn2 = new InlineKeyboardButton();
        btn2.setText("ℹ\uFE0F Biz haqimizda");
        btn2.setCallbackData("bizID");
        row2.add(btn2);
        rowlist.add(row2);

        InlineKeyboardButton btn3 = new InlineKeyboardButton();
        btn3.setText("\uD83D\uDECD Buyurtmalarim");
        btn3.setCallbackData("mybuyurtmaID");
        row2.add(btn3);
//        rowlist.add(row2);


        List<InlineKeyboardButton> row3 = new ArrayList<>();
        InlineKeyboardButton btn4 = new InlineKeyboardButton();
        btn4.setText("\uD83C\uDFD8 Filiallar");
        btn4.setCallbackData("filiallarID");
        row3.add(btn4);
        rowlist.add(row3);

        List<InlineKeyboardButton> row4 = new ArrayList<>();
        InlineKeyboardButton btn5 = new InlineKeyboardButton();
        btn5.setText("✍\uFE0F Fikr bildirish");
        btn5.setCallbackData("fikrID");
        row4.add(btn5);
        rowlist.add(row4);

        InlineKeyboardButton btn6 = new InlineKeyboardButton();
        btn6.setText("⚙\uFE0F Sozlamalar");
        btn6.setCallbackData("sozlamalarID");
        row4.add(btn6);


        imk.setKeyboard(rowlist);
        SM.setReplyMarkup(imk);
        return SM;


    }


    public static SendMessage zakasadd(Long chatId) {

        SendMessage SM = new SendMessage();
        SM.setChatId(chatId.toString());
        SM.setText("Buyurtmani birga joylashtiramizmi? 🤗" + "\n" +
                "Buyurtma turini tanlang");

        ReplyKeyboardMarkup rkm = new ReplyKeyboardMarkup();
        List<KeyboardRow> rowlist = new ArrayList<>();

        KeyboardRow row = new KeyboardRow();
        KeyboardButton btn = new KeyboardButton();
        btn.setText("🛵 Eltib Berish");
        row.add(btn);

        KeyboardButton btn2 = new KeyboardButton();
        btn2.setText("🚶 Borib olish");
        row.add(btn2);
        rowlist.add(row);

        KeyboardRow back = new KeyboardRow();
        KeyboardButton backbtn = new KeyboardButton();
        backbtn.setText("⬅️ Ortga");
        back.add(backbtn);
        rowlist.add(back);

        rkm.setResizeKeyboard(true);
        rkm.setKeyboard(rowlist);
        SM.setReplyMarkup(rkm);

        return SM;
    }



}
