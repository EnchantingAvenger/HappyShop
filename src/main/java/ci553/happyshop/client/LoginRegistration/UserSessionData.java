package ci553.happyshop.client.LoginRegistration;

/**
 * Manages the active user session and validates login credentials.
 * This acts as the Model in the MVC for logging in
 */
public class UserSessionData {

    private String activeUserID = null;

    /** Retrieve  current authenticated roles for the person who has logged in. */
    public String getTheID() {
        return activeUserID;
    }

    /** Attempts to authenticate a user. */
    public boolean tryToLogin(String userIdentifier, String secretKey) {


        if (userIdentifier.equals("customer") && secretKey.equals("pass")) {
            activeUserID = "customer";
            return true;
        } else if (userIdentifier.equals("picker") && secretKey.equals("pass")) {
            activeUserID = "picker";
            return true;
        } else if (userIdentifier.equals("warehouse") && secretKey.equals("pass")) {
            activeUserID = "warehouse";
            return true;
        }

        activeUserID = null;
        return false;
    }

    /** Sets the user , typically upon successful registration handover. */
    public void setTheID(String id) {
        this.activeUserID = id;
    }
}