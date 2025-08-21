import javax.swing.SwingUtilities;

public class SmartVehicleServiceApp {
    public static void main(String[] args) {
        // Always start GUI on Event Dispatch Thread
       SwingUtilities.invokeLater(() -> {
            new MainMenuFrame();
        });
    }
}
 /* other way to do this without lambda
 import javax.swing.SwingUtilities;

public class SmartVehicleServiceApp {
    public static void main(String[] args) {
        // Start GUI on Event Dispatch Thread using an anonymous inner class instead of lambda
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MainMenuFrame(); // open your GUI main menu
            }
        });
    }
}

  */