package ci553.happyshop.client.LoginRegistration;

/**
 *  The dedicated controller handling new user registration requests.
 *   * This acts as the Controller in the MVC. Its the Controller for users who are registering.
 */
public class EnrollmentHandler {

    // Links to the core components
    public AccountCreator theRegisterModel;
    public AccessControlGate theLoginController;
    public NewUserPanel theRegisterView;

    // User input cache
    private String tempNewIdentifier = ""; //
    private String tempNewKey = "";

    /** *: Stores the new account details provided by the View. */
    public void setInput(String identifier, String secret) {
        this.tempNewIdentifier = identifier;
        this.tempNewKey = secret;
    }


    /**
     *  Executes the registration process.
     *
     */
    public void doRegisterAction() {

        String user = tempNewIdentifier;
        String pass = tempNewKey;

        if (theRegisterModel.tryToRegister(user, pass)) {

            // Success: session creation and window closing to the Login Controller
            theLoginController.registrationSuccess(theRegisterModel.getRegistrationRole());
        } else {
            // Failure: Display error on the Registration Process
            theRegisterView.showErrorMessage("Please try again.");
        }
    }
}