package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {

    public static final Target CART_TITLE =
            Target.the("título del carrito")
                    .located(By.cssSelector("span.title"));

    public static final Target PRODUCT_NAME =
            Target.the("nombre del producto del carrito")
                    .located(By.cssSelector(".inventory_item_name"));

    public static final Target CART_BADGE =
            Target.the("cantidad de productos en el carrito")
                    .located(By.cssSelector(".shopping_cart_badge"));

}