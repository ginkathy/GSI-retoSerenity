package com.test.steps;

import com.test.pages.CarPage;
import com.test.pages.ProductsPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsSteps {

    WebDriver driver;

    public ProductsSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void openPage() {
        driver.manage().window().maximize();
        driver.get("https://www.demoblaze.com/");
    }

    public void clickHome(){
        driver.findElement(ProductsPage.home).click();
    }

    public By findProduct(String product){
        return By.xpath("//a[text()='" + product + "']");
    }

    public void clickProduct(String product){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10).toMillis());
        By productLocator = findProduct(product);
        WebElement productElement = wait.until(ExpectedConditions.elementToBeClickable(productLocator));
        productElement.click();
    }

    public void clickAddCar(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5).toMillis());
        WebElement buttonElement = wait.until(ExpectedConditions.elementToBeClickable(ProductsPage.buttonAdd));
        buttonElement.click();
        wait.until(ExpectedConditions.alertIsPresent());
        Alert alert = driver.switchTo().alert();
        alert.accept();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickCart() {
        driver.findElement(ProductsPage.cart).click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickPlaceOrder(){
        driver.findElement(CarPage.buttonOrder).click();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void typeName(String name){
        driver.findElement(CarPage.inputName).sendKeys(name);
    }

    public void typeCountry(String country){
        driver.findElement(CarPage.inputCountry).sendKeys(country);
    }

    public void typeCity(String city){
        driver.findElement(CarPage.inputCity).sendKeys(city);
    }

    public void typeCreditCard(String creditCard){
        driver.findElement(CarPage.inputCard).sendKeys(creditCard);
    }

    public void typeMonth(String month){
        driver.findElement(CarPage.inputMonth).sendKeys(month);
    }

    public void typeYear(String year){
        driver.findElement(CarPage.inputYear).sendKeys(year);
    }

    public void clickPurchase() {
        driver.findElement(CarPage.buttonPurchase).click();
    }

    public String getMessagePurchase() {
        return driver.findElement(CarPage.messagePurchase).getText();
    }
}
