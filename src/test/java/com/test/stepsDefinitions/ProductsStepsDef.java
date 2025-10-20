package com.test.stepsDefinitions;

import com.test.steps.ProductsSteps;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.thucydides.core.annotations.Managed;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;

public class ProductsStepsDef {

    @Managed
    WebDriver driver;

    ProductsSteps productsSteps;

    @Dado("que me encuentro en la pagina de demoblaze")
    public void que_me_encuentro_en_la_pagina_de_demoblaze() {
        productsSteps = new ProductsSteps(driver);
        productsSteps.openPage();
    }

    @Cuando("busco el producto {string}")
    public void busco_el_producto(String product) {
        productsSteps.clickHome();
        productsSteps.clickProduct(product);
    }

    @Y("lo agrego al carrito de compras")
    public void lo_agrego_al_carrito_de_compras() {
        productsSteps.clickAddCar();
    }

    @Entonces("valido los articulos en el carrito")
    public void valido_los_articulos_en_el_carrito() {
        productsSteps.clickCart();
    }

    @Y("completo el formulario de compra con los datos {string} {string} {string} {string} {string} {string}")
    public void completo_el_formulario_de_compra_con_los_datos(String name, String country, String city, String creditCard, String month, String year) {
        productsSteps.clickPlaceOrder();
        productsSteps.typeName(name);
        productsSteps.typeCountry(country);
        productsSteps.typeCity(city);
        productsSteps.typeCreditCard(creditCard);
        productsSteps.typeMonth(month);
        productsSteps.typeYear(year);
        productsSteps.clickPurchase();
    }

    @Y("valido que la compra se haya realizado con el mensaje {string}")
    public void valido_que_la_compra_se_haya_realizado_con_el_mensaje(String message) {
        String messageExpected =  productsSteps.getMessagePurchase();
        Assert.assertEquals(message, messageExpected);
    }

}
