import usermanager.*;

public class Test
{
    public static void main(String[] args)
    {
        UserManager userManager = new UserManager();
        userManager.addUser("admin", "admin-pwd", "admin@example.com", Role.ADMIN);
        userManager.addUser("chef", "chef-pwd", "chef@example.com", Role.CHEF);
        userManager.addUser("waiter1", "waiter-pwd", "waiter1@example.com", Role.WAITER);
        userManager.addUser("waiter2", "waiter-pwd", "waiter2@example.com", Role.WAITER);

        for (User u : userManager.getAllUsers())
        {
            System.out.println(u.getEmail());
            System.out.println(u.getId());
        }
    }
}
