package usermanager;

import java.util.List;

public interface UserManagerInterface
{
    public User authenticate(String email, String pass);
    public void addUser(String name, String pass, String email, Role role);
    public void deleteUser(User u);
    public User getUserById(int id);
    public List<User> getAllUsers();

}