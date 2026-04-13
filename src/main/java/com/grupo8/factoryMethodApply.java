package com.grupo8;

interface Notification {
    void send(String message);
}


// IMPLEMENTAÇÕES CONCRETAS
class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("EmailFactory enviando: \"" + message + "\"");
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("SMSFactory enviando: \"" + message + "\"");
    }
}

class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("PushFactory enviando: \"" + message + "\"");
    }
}


// FACTORY METHOD
abstract class NotificationFactory {
    public abstract Notification createNotification();
}


// FACTORIES CONCRETAS
class EmailNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SMSNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new SMSNotification();
    }
}

class PushNotificationFactory extends NotificationFactory {
    @Override
    public Notification createNotification() {
        return new PushNotification();
    }
}


// SERVIÇO QUE USA A FACTORY
class NotificationService {
    private NotificationFactory factory;

    public NotificationService(NotificationFactory factory) {
        this.factory = factory;
    }

    public void enviarNotificacao(String message) {
        Notification notification = factory.createNotification();
        notification.send(message);
    }
}


public class factoryMethodApply {
    public static void main(String[] args) {
        NotificationFactory emailFactory = new EmailNotificationFactory();
        NotificationFactory smsFactory = new SMSNotificationFactory();
        NotificationFactory pushFactory = new PushNotificationFactory();

        NotificationService emailService = new NotificationService(emailFactory);
        NotificationService smsService = new NotificationService(smsFactory);
        NotificationService pushService = new NotificationService(pushFactory);

        emailService.enviarNotificacao("Bem-vindo ao sistema!");
        smsService.enviarNotificacao("Bem-vindo ao sistema!");
        pushService.enviarNotificacao("Bem-vindo ao sistema!");
    }
}