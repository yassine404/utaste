//package com.example.myapplication_test.backend;
//
//
//import com.example.myapplication_test.backend.usermanager.Role;
//import com.example.myapplication_test.backend.usermanager.User;
//import com.example.myapplication_test.backend.usermanager.UserManager;
//
//public class Test
//{
//    public static void main(String[] args)
//    {
//        UserManager.addUser("admin", "admin-pwd", "admin@example.com", Role.ADMIN);
//        UserManager.addUser("chef", "chef-pwd", "chef@example.com", Role.CHEF);
//        UserManager.addUser("waiter1", "waiter-pwd", "waiter1@example.com", Role.WAITER);
//        UserManager.addUser("waiter2", "waiter-pwd", "waiter2@example.com", Role.WAITER);
//
//        for (User u : UserManager.getAllUsers())
//        {
//            System.out.println(u.getEmail());
//            System.out.println(u.getId());
//        }
//    }
//}
