package com.saucedemo.tasks;

import net.serenitybdd.screenplay.Actor;

/**
 * task
 */
public interface task {

    <T extends Actor> void performAs(T actor);

}
