public class NotificationSignee extends DecorateurNotification {
    public NotificationSignee(Notification notification) {
        super(notification);
    }

    @Override
    public String contenu() {
        return super.contenu() + System.lineSeparator() + "La médiathèque";
    }
}
