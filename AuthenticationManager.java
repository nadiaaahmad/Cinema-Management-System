import java.util.ArrayList;
public class AuthenticationManager {
    private ArrayList<Person> users;
    public AuthenticationManager() {
        users = new ArrayList<>();}
    public void register(Person user) {
        users.add(user);
        System.out.println("User Registered Successfully.");}
    public boolean login(String name) {
        for (Person user : users) {
            if (user.getName().equalsIgnoreCase(name)) {
                System.out.println("Login Successful.");
                return true;}}
        System.out.println("Login Failed.");
        return false;}}