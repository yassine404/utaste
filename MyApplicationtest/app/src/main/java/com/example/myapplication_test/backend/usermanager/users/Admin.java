package usermanager.users;
import usermanager.*;

public class Admin extends User
{
    public Admin(String name, String pass, String email)
    {
        super(name, pass, email, Role.ADMIN);
    }
}
