package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Step;

public class AbrirPagina implements Task{
    @Override
    @Step("{0} abre la página de SauceDemo")
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Open.url("https://www.saucedemo.com/")
        );

    }

    public static AbrirPagina saucedemo() {
        return new AbrirPagina();
    }

}
