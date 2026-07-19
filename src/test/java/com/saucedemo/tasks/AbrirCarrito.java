package com.saucedemo.tasks;

import com.saucedemo.ui.ProductsPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.thucydides.core.annotations.Step;

public class AbrirCarrito implements Task{
    @Override
    @Step("{0} abre el carrito de compras de SauceDemo")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
               Click.on(ProductsPage.SHOPPING_CART)
        );

    }

    public static AbrirCarrito ahora() {
        return new AbrirCarrito();
    }

}