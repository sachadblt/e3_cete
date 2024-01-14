package ext_5;

import java.util.Timer;
import java.util.TimerTask;

public class MonMinuteur {

    public static void main(String[] args) {
        // Créez une instance de Timer
        Timer timer = new Timer();

        // Définissez la tâche à effectuer
        TimerTask tache = new TimerTask() {
            @Override
            public void run() {
                // Mettez le code que vous souhaitez exécuter après le délai ici
                System.out.println("Temps écoulé ! La tâche est exécutée.");
            }
        };

        // Planifiez la tâche pour s'exécuter après un délai de 5000 millisecondes (5 secondes)
        timer.schedule(tache, 5000);

        // Vous pouvez également annuler la tâche avant qu'elle ne s'exécute avec timer.cancel()

        // Attendez un certain temps avant de fermer l'application (pour voir la sortie)
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Fermez le minuteur
        timer.cancel();
    }
}
