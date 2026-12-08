import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Notification simple = new NotificationSimple("Votre document est disponible.");
        Notification sms = new NotificationSMS(simple);
        Notification prioritaireSignee = new NotificationSignee(new NotificationPrioritaire(simple));
        Notification complete = new NotificationSignee(new NotificationPrioritaire(sms));

        afficher("Notification simple", simple);
        afficher("Notification avec SMS", sms);
        afficher("Notification prioritaire avec signature", prioritaireSignee);
        afficher("Notification avec les trois options", complete);
    }

    private static void afficher(String titre, Notification notification) {
        System.out.println(titre);
        System.out.println(notification.contenu());
        System.out.printf(Locale.FRANCE, "Coût total : %.2f DH%n%n", notification.cout());
    }
}
