public class SMSDecorator extends NotifierDecorator {

    public SMSDecorator(Notifier wrappee) {
        super(wrappee);
    }

    @Override
    public void send(String message) {
        wrappee.send(message);
        System.out.println("Enviando SMS: " + message);
    }
}