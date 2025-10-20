package com.test.pages;

import org.openqa.selenium.By;

public class ProductsPage {

    public static By home = By.xpath("//a[text()='Home ']");
    public static By buttonAdd = By.xpath("//*[@id=\"tbodyid\"]//a[text()='Add to cart']");
    public static By cart = By.xpath("//a[text()='Cart']");
}
