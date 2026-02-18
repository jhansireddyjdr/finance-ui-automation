package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    By addBackpackButton = By.id("add-to-cart-sauce-labs-backpack");
    By cartLink = By.className("shopping_cart_link");

    public void addBackpackToCart() {
        org.openqa.selenium.support.ui.WebDriverWait wait =
                new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10));

        org.openqa.selenium.WebElement addBtn =
                wait.until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(addBackpackButton));

        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", addBtn);


        wait.until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(
                org.openqa.selenium.By.id("remove-sauce-labs-backpack")
        ));
    }


    public void openCart() {
        driver.findElement(cartLink).click();
    }
}
