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
}