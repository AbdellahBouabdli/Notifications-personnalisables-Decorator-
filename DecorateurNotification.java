public abstract class DecorateurNotification implements Notification {
    private final Notification notification;

    protected DecorateurNotification(Notification notification) {
        this.notification = notification;
    }

    @Override
    public String contenu() {
        return notification.contenu();
    }

    @Override
    public double cout() {
        return notification.cout();
    }
}
