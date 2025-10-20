package com.test.pages;

import org.openqa.selenium.By;

public class CarPage {

    public static By buttonOrder = By.xpath("//*[@id=\"page-wrapper\"]//button[text()='Place Order']");

    public static By inputName = By.id("name");
    public static By inputCountry = By.id("country");
    public static By inputCity = By.id("city");
    public static By inputCard = By.id("card");
    public static By inputMonth = By.id("month");
    public static By inputYear = By.id("year");

    public static By buttonPurchase = By.xpath("//*[@id=\"orderModal\"]//button[text()='Purchase']");
    public static By messagePurchase = By.xpath("//h2[text()='Thank you for your purchase!']");

}
