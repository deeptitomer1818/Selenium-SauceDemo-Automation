package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

public class SauceDemoTest extends BaseTest {

    @Test
    public void verifyLoginAndAddToCart() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        Thread.sleep(2000);

        ProductsPage productsPage = new ProductsPage(driver);
        Assert.assertEquals(productsPage.getPageTitle(), "Products");

        productsPage.addBackpackToCart();
        Thread.sleep(2000);
        Assert.assertEquals(productsPage.getCartCount(), "1");
    }
}
