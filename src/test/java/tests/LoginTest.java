package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;
import utils.ConfigReader;

public class LoginTest extends BaseTest {

    @Test(groups = "smoke")
    public void validUserLandsOnProducts() {
        new LoginPage(driver).login(ConfigReader.get("user"), ConfigReader.get("pass"));

        Assert.assertEquals(new InventoryPage(driver).getTitle(), "Products");
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test
    public void wrongPasswordShowsError() {
        LoginPage login = new LoginPage(driver);
        login.login(ConfigReader.get("user"), "wrong");

        Assert.assertTrue(login.getErrorText().contains("do not match"));
    }

    @DataProvider(name = "badLogins")
    public Object[][] badLogins() {
        return new Object[][] {
                {"standard_user", "wrong", "do not match"},
                {"locked_out_user", "secret_sauce", "locked out"},
                {"", "secret_sauce", "Username is required"},
        };
    }

    @Test(dataProvider = "badLogins")
    public void badLoginShowsError(String user, String pass, String expected) {
        LoginPage login = new LoginPage(driver);
        login.login(user, pass);
        Assert.assertTrue(login.getErrorText().contains(expected));
    }
}

