package com.automation.managers;

import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import com.automation.pages.CartPage;
import com.automation.pages.CheckoutPage;
import com.automation.pages.CheckoutOverviewPage;
import com.automation.pages.CheckoutCompletePage;
import com.automation.pages.AdvancedInteractionsPage;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {

    private final WebDriver driver;

    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;
    private CheckoutOverviewPage checkoutOverviewPage;
    private CheckoutCompletePage checkoutCompletePage;
    private AdvancedInteractionsPage advancedInteractionsPage;

    public PageObjectManager(WebDriver driver) {

        this.driver = driver;
    }

    public LoginPage getLoginPage() {

        if (loginPage == null) {

            loginPage = new LoginPage(driver);
        }

        return loginPage;
    }

    public ProductsPage getProductsPage() {

        if (productsPage == null) {

            productsPage = new ProductsPage(driver);
        }

        return productsPage;
    }

    public CartPage getCartPage() {

        if (cartPage == null) {

            cartPage = new CartPage(driver);
        }

        return cartPage;
    }

    public CheckoutPage getCheckoutPage() {

        if (checkoutPage == null) {

            checkoutPage = new CheckoutPage(driver);
        }

        return checkoutPage;
    }

    public CheckoutOverviewPage getCheckoutOverviewPage() {

        if (checkoutOverviewPage == null) {

            checkoutOverviewPage =
                    new CheckoutOverviewPage(driver);
        }

        return checkoutOverviewPage;
    }

    public CheckoutCompletePage getCheckoutCompletePage() {

        if (checkoutCompletePage == null) {

            checkoutCompletePage =
                    new CheckoutCompletePage(driver);
        }

        return checkoutCompletePage;
    }

    public AdvancedInteractionsPage
    getAdvancedInteractionsPage() {

        if (advancedInteractionsPage == null) {

            advancedInteractionsPage =
                    new AdvancedInteractionsPage(driver);
        }

        return advancedInteractionsPage;
    }
}
