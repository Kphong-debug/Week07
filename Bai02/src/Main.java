interface Notification{
    public void send(String msg);
} 

class EmailNotification implements Notification{

    @Override
    public void send(String msg) {
        System.out.println(msg);
    }
}

class SmsNotification implements Notification{

    @Override
    public void send(String msg) {
        System.out.println(msg);
    }
}

abstract class NotificationApp{
    public abstract Notification createNotification();
    
    public void notifyUser(String msg){
        Notification notification = createNotification();
        notification.send(msg);
    }
}

class EmailApp extends NotificationApp{
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}

class SmsApp extends NotificationApp{
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}
public class Main {
    public static void main(String[] args) {
        NotificationApp email = new EmailApp();
        NotificationApp sms = new SmsApp();
        email.notifyUser("Ngày mai bắt đầu học lập trình nâng cao");
        sms.notifyUser("Gia hạn gói cước thành công");
    }
}
