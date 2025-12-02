package ci553.happyshop.client.LoginRegistration;
//test commit
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * The User panel for new users to put in their details.
 *  * This acts as the View in the MVC. Its the View for users who are registering.
 */
public class NewUserPanel {

    public EnrollmentHandler theController;
    public ApplicationAuthWindow theLoginView;

    private final TextField newIdentifierField = new TextField();
    private final PasswordField newSecretField = new PasswordField();
    private final Label instructionLabel = new Label(" Register");
    private final VBox panelLayout;

    public NewUserPanel() {

        newIdentifierField.setPromptText("Please type in your username");
        newSecretField.setPromptText("Please type in a password?");


        Button completeButton = new Button("Register");
        Hyperlink backToLoginLink = new Hyperlink("Return to Login");

        // Performs an action when the buttons are clicked
        completeButton.setOnAction(this::enrollButtonClicked);
        backToLoginLink.setOnAction(this::loginLinkActivated);


        completeButton.setStyle("-fx-font-size: 12pt; -fx-background-color: #66bb6;");
        backToLoginLink.setStyle("-fx-font-size: 8pt; -fx-text-fill: #1395e6; -fx-underline: true;");
        instructionLabel.setStyle("-fx-font-size: 12pt; -fx-font-weight: bold; -fx-text-fill: darkgreen;");

        // Layout for the register fields and buttons
        panelLayout = new VBox(25); //
        panelLayout.setPadding(new Insets(40));
        panelLayout.setAlignment(Pos.CENTER);
        panelLayout.getChildren().addAll(
                instructionLabel,
                new Label("New Username:"),
                newIdentifierField,
                new Label("New Password:"),
                newSecretField,
                completeButton,
                backToLoginLink
        );
    }


    public VBox getRootLayout() {
        return panelLayout;
    }

    // This method runs when the registration button is clicked
    private void enrollButtonClicked(ActionEvent event) {
        if (theController == null) {
            System.err.println("Controller link missing!");
            return;
        }

        //Tells the controller new input values
        theController.setInput(newIdentifierField.getText(), newSecretField.getText());

        //Tells the controller to proceed with a register
        theController.doRegisterAction();
    }

    //  When the link to go back is clicked this method runs
    private void loginLinkActivated(ActionEvent event) {
        if (theLoginView == null) {
            System.err.println("Authentication Window manager not linked!");
            return;
        }

        theLoginView.showLoginScreen();
    }

    /** Displays an error message on the registration panel. */
    public void showErrorMessage(String message) {
        instructionLabel.setText(message);
        instructionLabel.setTextFill(Color.DARKORANGE);
        instructionLabel.setStyle("-fx-font-size: 13pt; -fx-font-weight: bold;");
    }
}