package service.impl;
import service.NotificationService;

public class SmsNotification implements NotificationService {
    private static final int MIN_PHONE_LENGTH = 11;

    @Override
    public void sendNotification(String message, String recipient) {
        boolean hasValidPrefix = recipient != null
                && (recipient.startsWith("+7") || recipient.startsWith("8"));

        if (!hasValidPrefix || recipient.length() < MIN_PHONE_LENGTH) {
            System.out.println("[WARNING] Некорректный номер телефона: " + recipient
                    + ". SMS не отправлено.");
        } else {
            System.out.println("[SMS] На номер " + recipient
                    + " отправлено сообщение: " + message);
        }
    }
}
