package ci553.happyshop.client.LoginRegistration;

/**
 * The primary controller responsible for the logging in .
 */
public class AccessControlGate {
    // Links to the core components
    public UserSessionData theLoginModel; //
    public EnrollmentHandler theRegisterController;
    public ApplicationAuthWindow theLoginView;
    // User input cache
    private String tempUserIdentifier = "";
    private String tempSecretKey = "";

    /** Stores the details provided during the Login/Registration */
    public void setInput(String identifier, String secret) {
        this.tempUserIdentifier = identifier;
        this.tempSecretKey = secret;
    }


    /** Executes the login. */
    public void doLoginAction() {

        String user = tempUserIdentifier;
        String pass = tempSecretKey;

        if (theLoginModel.tryToLogin(user, pass)) {

            // If its successfull, the window is closed and main.java is notified of the role
            theLoginView.loginSuccessAndClose(theLoginModel.getTheID());
        } else {
            // If its a failure then display an error
            theLoginView.showErrorMessage(" Login failed. Please check your Username or Password.");
        }
    }


    public void registrationSuccess(String role) {
        theLoginModel.setTheID(role);
        theLoginView.loginSuccessAndClose(role); // Close the application window
    }
}