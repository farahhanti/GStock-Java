import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class StockApp extends Application {

    @Override
    public void start(Stage stage) {

        // 1) Afficher login
        LoginView login = new LoginView((username, role) -> {
            // 2) Après succès -> afficher StockUI selon le rôle
            StockUI ui = new StockUI(role);

            Scene stockScene = new Scene(ui.getRoot(), 1050, 600);
            stage.setTitle("Gestion de Stock - " + role + " (" + username + ")");
            stage.setScene(stockScene);
        });

        Scene loginScene = new Scene(login.getRoot(), 420, 420);
        stage.setTitle("Login - Gestion de Stock");
        stage.setScene(loginScene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
