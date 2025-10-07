package usermanager.users;
import usermanager.*;

public class Waiter extends User
{
    public Waiter(String name, String pass, String email)
    {
        super(name, pass, email, Role.WAITER);
    }
}
