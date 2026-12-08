public class NotificationPrioritaire extends DecorateurNotification {
    public NotificationPrioritaire(Notification notification) {
        super(notification);
    }

    @Override
    public String contenu() {
        return "[PRIORITAIRE] " + super.contenu();
    }

    @Override
    public double cout() {
        return super.cout() + 0.50;
    }
}
