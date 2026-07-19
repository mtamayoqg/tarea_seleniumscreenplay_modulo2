package com.saucedemo.tasks;

import com.saucedemo.ui.ProductsPage;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.thucydides.core.annotations.Step;

public class AgregarProducto implements Task {
    private final String producto;

    public AgregarProducto(String producto) {
        this.producto = producto;
    }

    @Override
    @Step("{0} agrega el producto '#producto' al carrito")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Click.on(ProductsPage.botonAgregarProducto(producto))
        );

    }

    public static AgregarProducto llamado(String producto) {
        return new AgregarProducto(producto);
    }
    
}
