package com.example.myapplication_test;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;

import com.example.myapplication_test.backend.database.DBHandler;
import com.example.myapplication_test.backend.usermanager.Role;
import com.example.myapplication_test.backend.usermanager.User;
import com.example.myapplication_test.backend.usermanager.UserManager;
import com.example.myapplication_test.backend.usermanager.users.Waiter;

import org.junit.Before;
import org.junit.Test;
import org.mockito.MockedStatic;

import java.util.List;
import org.robolectric.RobolectricTestRunner;
import org.junit.runner.RunWith;

@RunWith(RobolectricTestRunner.class)
public class VendeurUnitTest {
    private Context mockContext;
    private DBHandler mockDb;

    @Before
    public void setUp() {
        mockContext = mock(Context.class);
        mockDb = mock(DBHandler.class);

        DBHandler.setMockInstance(mockDb);

        SQLiteDatabase mockDbInstance = mock(SQLiteDatabase.class);
        when(mockDb.getWritableDatabase()).thenReturn(mockDbInstance);

        UserManager.users.clear();
    }

    @Test
    public void testManageWaiters() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // test addUser
            UserManager.addUser(mockContext, "Alice", "1234", "alice@mail.com", Role.WAITER);
            List<User> users = UserManager.getAllUsers();
            assertEquals(1, users.size());
            assertTrue(users.get(0) instanceof Waiter);
            assertEquals("Alice", users.get(0).getName());
            assertEquals("alice@mail.com", users.get(0).getEmail());
            assertEquals(Role.WAITER, users.get(0).getRole());
            assertEquals(1, users.get(0).getId());
            assertEquals(users.get(0), UserManager.authenticate("alice@mail.com", "1234"));
            verify(mockDb, times(1)).insert(eq(DBHandler.USERS), eq("Alice"), eq("1234"), eq("alice@mail.com"), any(), any(), eq(Role.WAITER.name()));

            // test modifyUser
            User testUser = users.get(0);
            testUser.changeName(mockContext, "Bob");
            testUser.changePass(mockContext, "4321");
            testUser.changeEmail(mockContext, "Bob@mail.com");
            users = UserManager.getAllUsers();
            assertEquals(1, users.size());
            assertTrue(users.get(0) instanceof Waiter);
            assertEquals("Bob", users.get(0).getName());
            assertEquals("Bob@mail.com", users.get(0).getEmail());
            assertEquals(Role.WAITER, users.get(0).getRole());
            assertEquals(1, users.get(0).getId());
            assertEquals(users.get(0), UserManager.authenticate("Bob@mail.com", "4321"));
            verify(mockDb.getWritableDatabase(), times(6)).update(eq(DBHandler.USERS), any(), eq("id = ?"), any());

            // test deleteUser
            testUser = users.get(0);
            UserManager.deleteUser(mockContext, testUser);
            users = UserManager.getAllUsers();
            assertEquals(0, users.size());
            verify(mockDb.getWritableDatabase(), times(1)).delete(eq(DBHandler.USERS), eq("id = ?"), any());
        }
    }

    @Test
    public void testAddMultipleWaiters() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // Add multiple waiters
            UserManager.addUser(mockContext, "Charlie", "pass1", "charlie@mail.com", Role.WAITER);
            UserManager.addUser(mockContext, "Diana", "pass2", "diana@mail.com", Role.WAITER);
            UserManager.addUser(mockContext, "Eve", "pass3", "eve@mail.com", Role.WAITER);

            List<User> users = UserManager.getAllUsers();
            assertEquals(3, users.size());

            // Verify all are waiters
            for (User user : users) {
                assertTrue(user instanceof Waiter);
                assertEquals(Role.WAITER, user.getRole());
            }

            // Verify names
            assertEquals("Charlie", users.get(0).getName());
            assertEquals("Diana", users.get(1).getName());
            assertEquals("Eve", users.get(2).getName());

            verify(mockDb, times(3)).insert(eq(DBHandler.USERS), any(), any(), any(), any(), any(), eq(Role.WAITER.name()));
        }
    }

    @Test
    public void testAuthenticateWaiterWithCorrectCredentials() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Frank", "secure123", "frank@mail.com", Role.WAITER);

            User authenticated = UserManager.authenticate("frank@mail.com", "secure123");

            assertNotNull(authenticated);
            assertEquals("Frank", authenticated.getName());
            assertEquals("frank@mail.com", authenticated.getEmail());
            assertTrue(authenticated instanceof Waiter);
        }
    }

    @Test
    public void testAuthenticateWaiterWithIncorrectPassword() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Grace", "password456", "grace@mail.com", Role.WAITER);

            User authenticated = UserManager.authenticate("grace@mail.com", "wrongpassword");

            assertNull(authenticated);
        }
    }

    @Test
    public void testAuthenticateWaiterWithIncorrectEmail() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Henry", "mypass789", "henry@mail.com", Role.WAITER);

            User authenticated = UserManager.authenticate("wrong@mail.com", "mypass789");

            assertNull(authenticated);
        }
    }

    @Test
    public void testModifyWaiterName() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Ivy", "pass111", "ivy@mail.com", Role.WAITER);
            List<User> users = UserManager.getAllUsers();
            User waiter = users.get(0);

            waiter.changeName(mockContext, "Isabella");

            users = UserManager.getAllUsers();
            assertEquals("Isabella", users.get(0).getName());
            assertEquals("ivy@mail.com", users.get(0).getEmail());
            verify(mockDb.getWritableDatabase(), times(2)).update(eq(DBHandler.USERS), any(), eq("id = ?"), any());
        }
    }

    @Test
    public void testModifyWaiterEmail() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Jack", "pass222", "jack@mail.com", Role.WAITER);
            List<User> users = UserManager.getAllUsers();
            User waiter = users.get(0);

            waiter.changeEmail(mockContext, "jackson@mail.com");

            users = UserManager.getAllUsers();
            assertEquals("Jack", users.get(0).getName());
            assertEquals("jackson@mail.com", users.get(0).getEmail());
            verify(mockDb.getWritableDatabase(), times(2)).update(eq(DBHandler.USERS), any(), eq("id = ?"), any());
        }
    }

    @Test
    public void testModifyWaiterPassword() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Kate", "oldpass", "kate@mail.com", Role.WAITER);
            List<User> users = UserManager.getAllUsers();
            User waiter = users.get(0);

            waiter.changePass(mockContext, "newpass");

            // Old password should not work
            assertNull(UserManager.authenticate("kate@mail.com", "oldpass"));

            // New password should work
            User authenticated = UserManager.authenticate("kate@mail.com", "newpass");
            assertNotNull(authenticated);
            assertEquals("Kate", authenticated.getName());

            verify(mockDb.getWritableDatabase(), times(2)).update(eq(DBHandler.USERS), any(), eq("id = ?"), any());
        }
    }

    @Test
    public void testGetUserById() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            UserManager.addUser(mockContext, "Leo", "pass333", "leo@mail.com", Role.WAITER);
            UserManager.addUser(mockContext, "Mia", "pass444", "mia@mail.com", Role.WAITER);

            User user1 = UserManager.getUserById(1);
            User user2 = UserManager.getUserById(2);

            assertNotNull(user1);
            assertNotNull(user2);
            assertEquals("Leo", user1.getName());
            assertEquals("Mia", user2.getName());
            assertEquals(1, user1.getId());
            assertEquals(2, user2.getId());
        }
    }

    @Test
    public void testDeleteMultipleWaiters() {
        try (MockedStatic<Log> mockedLog = mockStatic(Log.class)) {
            // Add three waiters
            UserManager.addUser(mockContext, "Noah", "pass555", "noah@mail.com", Role.WAITER);
            UserManager.addUser(mockContext, "Olivia", "pass666", "olivia@mail.com", Role.WAITER);
            UserManager.addUser(mockContext, "Paul", "pass777", "paul@mail.com", Role.WAITER);

            List<User> users = UserManager.getAllUsers();
            assertEquals(3, users.size());

            // Delete first waiter
            UserManager.deleteUser(mockContext, users.get(0));
            users = UserManager.getAllUsers();
            assertEquals(2, users.size());
            assertEquals("Olivia", users.get(0).getName());

            // Delete second waiter
            UserManager.deleteUser(mockContext, users.get(1));
            users = UserManager.getAllUsers();
            assertEquals(1, users.size());
            assertEquals("Olivia", users.get(0).getName());

            // Delete last waiter
            UserManager.deleteUser(mockContext, users.get(0));
            users = UserManager.getAllUsers();
            assertEquals(0, users.size());

            verify(mockDb.getWritableDatabase(), times(3)).delete(eq(DBHandler.USERS), eq("id = ?"), any());
        }
    }
}