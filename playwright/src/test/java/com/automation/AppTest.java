package com.automation;

package com.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AppTest {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

   @BeforeEach
    void setUp() {

        // Initialize Playwright.
        playwright = Playwright.create();

        // Launch Chromium in visible mode for classroom demonstrations.
        browser = playwright.chromium().launch(
            new BrowserType.LaunchOptions().setHeadless(false)
            .setSlowMo(2000) // Make a two-second delay between Playwright operations.
        );

        // Create an isolated browser session.
        context = browser.newContext();

        // Open a new browser tab.
        page = context.newPage();

        // Navigate to SauceDemo before interacting with its elements.
        page.navigate("https://www.saucedemo.com/");
    }
    
@Order(1)
@Test
 void loginUsingCssAndXPath() {

        System.out.println("\n========== TEST 1: SUCCESSFUL LOGIN ==========");

        // 1. CSS selector: # means we are locating an element by its ID.
        System.out.println("STEP 1: Entering the username...");

        page.locator("#user-name")
            .fill("standard_user");

        // fill() enters text into an input field.
        System.out.println("Username entered successfully.");

        // 2. XPath selector: Locate the password input using its ID attribute.
        System.out.println("STEP 2: Entering the password...");

        page.locator("//input[@id='password']")
            .fill("secret_sauce");

        // Equivalent CSS selector:
        // page.locator("#password").fill("secret_sauce");

        System.out.println("Password entered successfully.");

        // 3. CSS selector: Locate and click the login button.
        System.out.println("STEP 3: Clicking the Login button...");

        page.locator("#login-button")
            .click();

        // click() simulates a user's mouse click.
        System.out.println("Login button clicked.");

        // 4. Verify the Products heading using a Playwright web-first assertion.
        // Playwright automatically retries until the assertion passes
        // or its assertion timeout is reached.
        System.out.println("STEP 4: Verifying the Products heading...");

        PlaywrightAssertions
            .assertThat(page.locator(".title"))
            .hasText("Products");

        System.out.println("Products heading verified successfully.");

        // 5. Verify that login redirected us to the inventory page.
        // assertEquals is a standard JUnit assertion, not a Playwright assertion.
        System.out.println("STEP 5: Verifying the destination URL...");

        assertEquals(
            "https://www.saucedemo.com/inventory.html",
            page.url()
        );

        System.out.println("Inventory URL verified successfully.");

        // Allow students to observe the final browser state.
        System.out.println("STEP 6: Keeping the browser open for observation...");
        page.waitForTimeout(3000);

        System.out.println("RESULT: TEST 1 PASSED!");
        System.out.println("==============================================\n");
    }

    @Order(2)
    @Test
    void addProductToShoppingCart() {

        System.out.println("\n========== TEST 2: ADD PRODUCT TO CART ==========");

        // STEP 1: Log in before accessing the inventory page.
        System.out.println("STEP 1: Logging into SauceDemo...");

        page.locator("#user-name")
            .fill("standard_user");

        page.locator("#password")
            .fill("secret_sauce");

        page.locator("#login-button")
            .click();

        System.out.println("Login completed. Inventory page opened.");

        // STEP 2: Add the Sauce Labs Backpack to the shopping cart.
        // This is a CSS ID selector.
        // click() simulates a user's mouse click.
        System.out.println("STEP 2: Adding Sauce Labs Backpack to the cart...");

        page.locator("#add-to-cart-sauce-labs-backpack")
            .click();

        System.out.println("Product added to the shopping cart.");

        // STEP 3: Verify that the shopping cart badge displays 1.
        // The badge shows the number of products added to the cart.
        System.out.println("STEP 3: Verifying the shopping cart badge...");

        PlaywrightAssertions
            .assertThat(page.locator(".shopping_cart_badge"))
            .hasText("1");

        System.out.println("Cart badge correctly displays 1.");

        // STEP 4: Open the shopping cart.
        // This CSS class selector identifies the cart link.
        System.out.println("STEP 4: Opening the shopping cart...");

        page.locator(".shopping_cart_link")
            .click();

        System.out.println("Shopping cart opened.");

        // STEP 5: Verify that exactly one product exists in the cart.
        // hasCount(1) verifies the number of matching elements.
        System.out.println("STEP 5: Verifying the number of cart items...");

        PlaywrightAssertions
            .assertThat(page.locator(".cart_item"))
            .hasCount(1);

        System.out.println("Exactly one cart item found.");

        // STEP 6: Verify that the expected product is in the cart.
        System.out.println("STEP 6: Verifying the product name...");

        PlaywrightAssertions
            .assertThat(page.locator(".inventory_item_name"))
            .hasText("Sauce Labs Backpack");

        System.out.println("Sauce Labs Backpack verified successfully.");

        // Allow students to observe the final shopping cart.
        System.out.println("STEP 7: Keeping the shopping cart open for observation...");
        page.waitForTimeout(3000);

        System.out.println("RESULT: TEST 2 PASSED!");
        System.out.println("=================================================\n");
    }


    // Executes after EVERY @Test method.
    // Its responsibility is to release browser resources.
    @AfterEach
    void tearDown() {

        // Close the browser context first.
        if (context != null) {
            context.close();
        }

        // Close the browser process.
        if (browser != null) {
            browser.close();
        }

        // Close Playwright last.
        if (playwright != null) {
            playwright.close();
        }
    }

}
