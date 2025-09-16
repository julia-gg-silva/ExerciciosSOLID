class User {
    private final String email;

    public User(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
}

interface UserRepository {
    void save(User u);
}

interface EmailService {
    void sendWelcome(String email);
}

class MySqlUserRepository implements UserRepository {
    public void save(User u) {
        // legacy: inline JDBC
        System.out.println("Saving user " + u.getEmail() + " to MySQL");
    }
}

class SmtpEmailService implements EmailService {
    public void sendWelcome(String email) {
        // legacy: inline SMTP
        System.out.println("Sending welcome to " + email);
    }
}

class UserController {
    private UserRepository repo;
    private EmailService email;

    public UserController(UserRepository repo, EmailService email) {
        this.repo = repo;
        this.email = email;
    }


    public void register(User u) {
        repo.save(u);
        email.sendWelcome(u.getEmail());
    }
}

class Main4 {
    public static void main(String[] args) {

        UserRepository repo = new MySqlUserRepository();
        EmailService email = new SmtpEmailService();
        UserController userController = new UserController(repo, email);

        User user = new User("Julia@gmail.com");

        userController.register(user);
    }
}
