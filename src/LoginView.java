import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.util.function.BiConsumer;

public class LoginView {

    private final VBox root = new VBox(12);

    public LoginView(BiConsumer<String, Role> onSuccess) {
        Label title = new Label("Connexion");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField username = new TextField();
        username.setPromptText("Nom d'utilisateur");

        PasswordField password = new PasswordField();
        password.setPromptText("Mot de passe");

        ComboBox<Role> roleBox = new ComboBox<>();
        roleBox.getItems().addAll(Role.ADMIN, Role.USER);
        roleBox.setValue(Role.USER);

        Label status = new Label();

        Button loginBtn = new Button("Se connecter");
        loginBtn.setDefaultButton(true);

        loginBtn.setOnAction(e -> {
            String u = username.getText().trim();
            String p = password.getText().trim();
            Role role = roleBox.getValue();

            // ✅ identifiants simples (à adapter)
            boolean ok =
                    (role == Role.ADMIN && u.equals("admin") && p.equals("admin123")) ||
                            (role == Role.USER  && u.equals("user")  && p.equals("user123"));

            if (!ok) {
                status.setText("❌ Identifiants incorrects");
                return;
            }

            status.setText("✅ Connecté");
            onSuccess.accept(u, role);
        });

        root.getChildren().addAll(title,
                new Label("Utilisateur"), username,
                new Label("Mot de passe"), password,
                new Label("Rôle"), roleBox,
                loginBtn,
                status
        );

        root.setPadding(new Insets(25));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(360);
    }

    public Parent getRoot() {
        return root;
    }
}
