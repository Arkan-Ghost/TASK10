package TamCoUserManager;
import java.util.ArrayList;
import java.util.List;

public class UserManager {
    private List<User> users = new ArrayList<>();

    public void storeUser(User user) {
        users.add(user);
    }

    public List<User> retrieveUsers() {
        return new ArrayList<>(users);
    }

    public User getUser(int index) {
        if (index >= 0 && index < users.size()) {
            return users.get(index);
        }
        return null;
    }

    public void displayUser(int index, String mode) {
        User user = getUser(index);
        if (user == null) {
            System.out.println("User not found at index " + index);
            return;
        }
        displaySingleUser(user, mode);
    }

    private void displaySingleUser(User user, String mode) {
        switch (mode.toLowerCase()) {
            case "names":
            case "name":
                System.out.println("Name: " + user.getName());
                break;
            case "emails":
            case "email":
                System.out.println("Email: " + user.getEmail());
                break;
            case "full":
            case "all":
                System.out.println("Name: " + user.getName() + ", Email: " + user.getEmail());
                break;
            default:
                System.out.println("Unrecognized mode: " + mode);
                break;
        }
    }

    public void displayUsers(String mode) {
        if (users.isEmpty()) {
            System.out.println("No users to display.");
            return;
        }

        for (User u : users) {
            displaySingleUser(u, mode);
        }
    }
}