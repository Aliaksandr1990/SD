package tests;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class SigInTest extends BaseTest{

    @Test
    void userShouldBeSignInWithValidLoginAndPassword() {
        signInPage.open();
        signInPage.inputLogin("standard_user");
        signInPage.inputPassword("secret_sauce");
        signInPage.clickLoginButton();

        assertTrue(inventoryPage.pageIsOpen(), "Страница не открыта");
    }

    @Test
    void inputsLoginShouldBeRequired() {
        signInPage.open();
        signInPage.inputPassword("secret_sauce");
        signInPage.clickLoginButton();

        assertEquals(signInPage.getErrorMessage(),
                "Epic sadface: Username is required", "Текст сообщения не соответствует ожидаемому");
    }

    @Test
    void inputsPasswordShouldBeRequired() {
       signInPage.open();
       signInPage.inputLogin("standard_user");
       signInPage.clickLoginButton();

       assertEquals(signInPage.getErrorMessage(), "Epic sadface: Password is required");
    }
}
