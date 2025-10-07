package usermanager.users;
import usermanager.*;

public class Chef extends User
{
    public Chef(String name, String pass, String email)
    {
        super(name, pass, email, Role.CHEF);
    }
}
