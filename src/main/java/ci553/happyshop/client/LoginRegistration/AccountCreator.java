package ci553.happyshop.client.LoginRegistration;

/**
 * Handles the logic for creating and validating new user accounts.
 *  * This acts as the Model in the MVC for registering/ new users
 */
public class AccountCreator {


    public boolean tryToRegister(String potentialUserID, String userPassword) {

        if (potentialUserID.isEmpty() || userPassword.isEmpty()) { // Checks for missing fields
            return false;
        }

        System.out.println(" Account creation simulation for: " + potentialUserID);
        // Simulation always succeeds as a 'customer' if fields are not empty, thereby keeping the Login process secure
        return true;
    }

    /** Returns the default role assigned upon successful registration. */
    public String getRegistrationRole() {
        return "customer";
    }
}