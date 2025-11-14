
import java.util.*;

//--------------------------------------------------------
// 1. BASE CLASS + SUBCLASSES (Domain: Social Media)
//--------------------------------------------------------
abstract class User {
    protected String username;
    protected String email;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }
    public abstract void displayInfo();

    public String getUsername() { return username; }
    public String getEmail() { return email; }
}

class StudentUser extends User {
    private String department;

    public StudentUser(String username, String email, String department) {
        super(username, email);
        this.department = department;
    }

    @Override
    public void displayInfo() {
        System.out.println("[STUDENT] Username: " + username + ", Email: " + email + ", Dept: " + department);
    }
}

class FacultyUser extends User {
    private String subject;

    public FacultyUser(String username, String email, String subject) {
        super(username, email);
        this.subject = subject;
    }

    @Override
    public void displayInfo() {
        System.out.println("[FACULTY] Username: " + username + ", Email: " + email + ", Subject: " + subject);
    }
}

class AdminUser extends User {
    private int level;

    public AdminUser(String username, String email, int level) {
        super(username, email);
        this.level = level;
    }

    @Override
    public void displayInfo() {
        System.out.println("[ADMIN] Username: " + username + ", Email: " + email + ", Level: " + level);
    }
}

//--------------------------------------------------------
// 2. GENERIC CLASS → manages domain objects
//--------------------------------------------------------
class CollectionManager<T> {
    private List<T> items = new ArrayList<>();

    public void addItem(T item) {
        items.add(item);
        System.out.println("Item added successfully.");
    }

    public List<T> getItems() {
        return items;
    }
}

//--------------------------------------------------------
// 3. GENERIC INTERFACE FOR FILTERING
//--------------------------------------------------------
interface FilterCriteria<T> {
    boolean test(T item);
}

//--------------------------------------------------------
// 4. GENERIC CLASS WITH BOUNDED TYPE (extends User)
//--------------------------------------------------------
class UserOperations <T extends User> {

    public void compareUsers(T u1, T u2) {
        System.out.println("\nComparing two users by username...");
        if (u1.getUsername().equalsIgnoreCase(u2.getUsername())) {
            System.out.println("Both users have SAME username!");
        } else {
            System.out.println("Usernames are DIFFERENT.");
        }
    }
}

//--------------------------------------------------------
// 5. MAIN CLASS — LAB1
//--------------------------------------------------------
public class LAB1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CollectionManager<User> userManager = new CollectionManager<>();
        UserOperations<User> operations = new UserOperations<>();

        System.out.println("===== SOCIAL MEDIA MANAGEMENT SYSTEM (SMMS) =====");

        int choice;
        do {
            System.out.println("\n1. Add User");
            System.out.println("2. Display All Users");
            System.out.println("3. Filter Student Users");
            System.out.println("4. Compare Two Users");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = safeIntInput(sc);

            switch (choice) {

                case 1:
                    System.out.println("\nChoose User Type:");
                    System.out.println("1. Student");
                    System.out.println("2. Faculty");
                    System.out.println("3. Admin");
                    int t = safeIntInput(sc);

                    // Username Validation
                    String username;
                    while (true) {
                        System.out.print("Enter username (letters only): ");
                        username = sc.next();
                        if (username.matches("[A-Za-z]+")) break;
                        System.out.println("❌ Invalid! Username must contain ONLY letters.");
                    }

                    // Email Validation
                    String email;
                    while (true) {
                        System.out.print("Enter email: ");
                        email = sc.next();
                        if (email.contains("@") && (email.endsWith(".com") || email.endsWith(".in")))
                            break;
                        System.out.println("❌ Invalid Email! Must contain '@' and end with .com or .in");
                    }

                    // ---- STUDENT ----
                    if (t == 1) {
                        String dept;
                        while (true) {
                            System.out.print("Enter Department (letters only): ");
                            dept = sc.next();
                            if (dept.matches("[A-Za-z]+")) break;
                            System.out.println("❌ Department cannot contain numbers!");
                        }
                        userManager.addItem(new StudentUser(username, email, dept));

                    }
                    // ---- FACULTY ----
                    else if (t == 2) {
                        String sub;
                        while (true) {
                            System.out.print("Enter Subject (letters only): ");
                            sub = sc.next();
                            if (sub.matches("[A-Za-z]+")) break;
                            System.out.println("❌ Subject cannot contain numbers!");
                        }
                        userManager.addItem(new FacultyUser(username, email, sub));

                    }
                    // ---- ADMIN ----
                    else if (t == 3) {
                        int level;
                        while (true) {
                            System.out.print("Enter admin level (1-5): ");
                            level = safeIntInput(sc);
                            if (level >= 1 && level <= 5) break;
                            System.out.println("❌ Invalid level! Must be between 1–5");
                        }
                        userManager.addItem(new AdminUser(username, email, level));
                    }
                    break;

                case 2:
                    System.out.println("\n==== User Details ====");
                    for (User u : userManager.getItems()) u.displayInfo();
                    break;

                case 3:
                    System.out.println("\nFiltering only STUDENT users...");
                    for (User u : userManager.getItems()) {
                        if (u instanceof StudentUser)
                            u.displayInfo();
                    }
                    break;

                case 4:
                    System.out.println("Enter index of User 1: ");
                    int i1 = safeIntInput(sc);

                    System.out.println("Enter index of User 2: ");
                    int i2 = safeIntInput(sc);

                    if (i1 < userManager.getItems().size() && i2 < userManager.getItems().size()) {
                        operations.compareUsers(
                                userManager.getItems().get(i1),
                                userManager.getItems().get(i2)
                        );
                    } else {
                        System.out.println("❌ Invalid indices!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 5);
    }


    //--------------------------------------------------------
    // SAFE INT INPUT
    //--------------------------------------------------------
    private static int safeIntInput(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("❌ Invalid Number! Try again: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
