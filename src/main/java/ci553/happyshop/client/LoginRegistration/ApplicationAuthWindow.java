package ci553.happyshop.client.LoginRegistration;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Modality;
import javafx.stage.Stage;


/**
 * The main application  window, managing the display of login and registration.
 * This acts as the View in the MVC. Its the View for users who have Logged in.
 */
public class ApplicationAuthWindow {

    public AccessControlGate theController;
    public NewUserPanel theRegisterView;

    private final Stage mainWindow = new Stage();
    private final Scene mainScene;
    // Login User Interface

    private final TextField identifierInput = new TextField();
    private final PasswordField secretInput = new PasswordField();
    private final Label statusDisplay = new Label(" Please provide your credentials to proceed");
    private final VBox loginLayout;

    private String successfulRole = null;


    public ApplicationAuthWindow() {
        // Login User Interface
        identifierInput.setPromptText("Enter Username");
        secretInput.setPromptText("Enter Password");

        Button accessButton = new Button(" Login");
        Hyperlink newUserLink = new Hyperlink("No Account? Sign Up Here");


        accessButton.setOnAction(this::accessButtonClicked);
        newUserLink.setOnAction(this::enrollmentLinkClicked);


        accessButton.setStyle("-fx-font-size: 14pt; -fx-background-color: #64b5f6;");
        newUserLink.setStyle("-fx-font-size: 10pt; -fx-text-fill: #1976D2; -fx-underline: true;");

        // Layout for the Username and Password
        loginLayout = new VBox(23);
        loginLayout.setPadding(new Insets(30));
        loginLayout.setAlignment(Pos.CENTER);
        loginLayout.getChildren().addAll(
                statusDisplay,
                new Label("Username:"),
                identifierInput,
                new Label("Password:"),
                secretInput,
                accessButton,
                newUserLink
        );


        mainScene = new Scene(loginLayout, 400, 400);
        mainWindow.setScene(mainScene);
        mainWindow.setTitle("Register");
    }

    /**  Shows the window  and returns the result upon closure. */
    public String showAndWaitAndGetRole() {
        mainWindow.initModality(Modality.APPLICATION_MODAL);
        mainWindow.showAndWait();

        return successfulRole;
    }

    /** Handler for the login button */
    private void accessButtonClicked(ActionEvent event) {
        if (theController == null) {
            System.err.println("Controller link missing!");
            return;
        }

        // 1. Tell the controller the input values
        theController.setInput(identifierInput.getText(), secretInput.getText());

        // 2. Tell the controller to login
        theController.doLoginAction();
    }

    //  Handler for the registration link
    private void enrollmentLinkClicked(ActionEvent event) {
        showRegisterScreen();
    }


    /**  Switches the scene back to the login interface. */
    public void showLoginScreen() {
        mainScene.setRoot(loginLayout);
        mainWindow.setTitle("Login");

        identifierInput.clear();
        secretInput.clear();
        statusDisplay.setText(" Please type in your details");
        statusDisplay.setTextFill(Color.BLACK);
    }

    /** Switches the scene to the registration interface. */
    public void showRegisterScreen() {
        if (theRegisterView == null) {
            System.err.println("Registration Panel not linked!");
            return;
        }
        mainScene.setRoot(theRegisterView.getRootLayout());
        mainWindow.setTitle("Registration");
    }




    /** Displays an error message. */
    public void showErrorMessage(String message) {
        statusDisplay.setText(message);
        statusDisplay.setTextFill(Color.DARKRED);
        statusDisplay.setStyle("-fx-font-size: 14pt; -fx-font-weight: bold;");
    }

    /** Closes the window on success. */
    public void loginSuccessAndClose(String role) {
        this.successfulRole = role;
        mainWindow.close();        // Closes the stage
    }
}