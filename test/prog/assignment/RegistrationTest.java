/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package prog.assignment;

import java.awt.Component;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationTest {
    
    public RegistrationTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class Registration.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Registration.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of showMessage method, of class Registration.
     */
    @Test
    public void testShowMessage() {
        System.out.println("showMessage");
        Component parent = null;
        String message = "";
        Registration.showMessage(parent, message);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkUserName method, of class Registration.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String userName = "";
        boolean expResult = false;
        boolean result = Registration.checkUserName(userName);
        assertEquals(expResult, result);
        assertTrue(Registration.checkUserName("usr_1"));
        assertFalse(Registration.checkUserName("user_123"));
        assertFalse(Registration.checkUserName("user"));
        assertFalse(Registration.checkUserName(""));
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class Registration.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        boolean expResult = false;
        boolean result = Registration.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        assertTrue(Registration.checkPasswordComplexity("Password123!"));
        assertFalse(Registration.checkPasswordComplexity("Password123"));
        assertFalse(Registration.checkPasswordComplexity("password123!"));
        assertFalse(Registration.checkPasswordComplexity("Password!"));
        assertFalse(Registration.checkPasswordComplexity("Pw1!"));
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class Registration.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String phone = "";
        boolean expResult = false;
        boolean result = Registration.checkCellPhoneNumber(phone);
        assertEquals(expResult, result);
        assertTrue(Registration.checkCellPhoneNumber("+27821234567"));
        assertTrue(Registration.checkCellPhoneNumber("+1-800-123-4567"));
        assertFalse(Registration.checkCellPhoneNumber("0821234567"));
        assertFalse(Registration.checkCellPhoneNumber("+12345"));
        assertFalse(Registration.checkCellPhoneNumber("+2782ABC567"));
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class Registration.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        String enteredUsername = "";
        String enteredPassword = "";
        boolean expResult = false;
        boolean result = Registration.returnLoginStatus(enteredUsername, enteredPassword);
        assertEquals(expResult, result);
        Registration.storedUsername = "user_1";
        Registration.storedPassword = "Password123!";
        assertTrue(Registration.returnLoginStatus("user_1", "Password123!"));
        assertFalse(Registration.returnLoginStatus("user_1", "WrongPass123!"));
        assertFalse(Registration.returnLoginStatus("wrong_user", "Password123!"));
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
        
        
    }
    
}
