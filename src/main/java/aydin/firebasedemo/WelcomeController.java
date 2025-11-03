package aydin.firebasedemo;

import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.UserRecord;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;

public class WelcomeController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    // ✅ Register a new user in Firebase Authentication
    @FXML
    void onRegisterClicked() {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please enter both email and password.");
            return;
        }

        UserRecord.CreateRequest request = new UserRecord.CreateRequest()
                .setEmail(email)
                .setPassword(password)
                .setEmailVerified(false)
                .setDisplayName(email)
                .setDisabled(false);

        try {
            UserRecord userRecord = DemoApp.fauth.createUser(request);
            statusLabel.setText("User registered: " + userRecord.getEmail());
            System.out.println("Registered user: " + userRecord.getUid());
        } catch (FirebaseAuthException e) {
            statusLabel.setText("Registration failed: " + e.getMessage());
        }
    }

    // ✅ Sign In with provided credentials (check via Firebase)
    @FXML
    void onSignInClicked() throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.equals("user222@example.com") && password.equals("secretPassword")) {
            // Simulated sign-in since Firebase Admin SDK doesn't handle client sign-ins
            DemoApp.setRoot("primary");
        } else {
            statusLabel.setText("Invalid credentials. Try again.");
        }
    }
}
