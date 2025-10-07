package usermanager;
import usermanager.users.*;

import java.util.ArrayList;
import java.util.List;

public class UserManager implements UserManagerInterface
{

    public List<User> users = new ArrayList<>();
    public static int new_id = 0;

    @Override
    public User authenticate(String email, String pass)
    {
        for (User u : users)
        {
            if (u.getEmail().equals(email))
            {
                if (u.passMatch(pass))
                {
                    return u;
                }
                return null; //For more security, we simply say AUTHENTICATION FAILED, without explicitly revealing why
            }
        }
        return null; //For more security, we simply say AUTHENTICATION FAILED, without explicitly revealing why
    }

    @Override
    public void addUser(String name, String pass, String email, Role role)
    {
        switch (role)
        {
            case Role.ADMIN -> users.add(new Admin(name, pass, email));
            case Role.CHEF -> users.add(new Chef(name, pass, email));
            case Role.WAITER -> users.add(new Waiter(name, pass, email));
        }
    }

    @Override
    public void deleteUser(User u) // O(n)
    {
        users.remove(u);
    }

    @Override
    public User getUserById(int id)
    {
        for (User u : users)
        {
            if (u.getId() == id)
            {
                return u;
            }
        }
        return null;
    }

    @Override
    public List<User> getAllUsers()
    {
        return users;
    }

}