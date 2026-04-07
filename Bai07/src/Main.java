interface Notifier{
    String send(String msg);
}

class EmailNotifier implements Notifier{
    @Override
    public String send(String msg) {
        return "Email: " + msg;
    }
}

abstract class NotifierDecorator implements Notifier{
    private Notifier notifier;
    public NotifierDecorator(Notifier notifier){
        this.notifier = notifier;
    }
    
    @Override
    public String send(String msg) {
        return notifier.send(msg);
    }
}

class SMSNotifier extends NotifierDecorator{
    public SMSNotifier(Notifier notifier){
        super(notifier);
    }

    @Override
    public String send(String msg) {
        return "SMS + " + super.send(msg);
    }
}

class FacebookNotifier extends NotifierDecorator{
    public FacebookNotifier (Notifier notifier){
        super(notifier);
    }

    @Override
    public String send(String msg){
        return "Facebook + " + super.send(msg);
    }
}
public class Main {
    public static void main(String[] args) {
        Notifier notifier = new EmailNotifier();

        notifier = new FacebookNotifier(notifier);
        notifier = new SMSNotifier(notifier);

        System.out.println(notifier.send("Đây là thông báo từ app"));
    }
}
