package com.saucedemo.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class ProductsPage {



    public static final Target PRODUCTS_TITLE =
            Target.the("título Products")
                    .located(By.cssSelector("span.title"));

    public static final Target INVENTORY_CONTAINER =
            Target.the("contenedor de productos")
                    .located(By.id("inventory_container"));

    public static final Target SHOPPING_CART =
            Target.the("carrito de compras")
                    .located(By.id("shopping_cart_container"));

    public static final Target SHOPPING_CART_BADGE =
            Target.the("contador del carrito")
                    .located(By.cssSelector(".shopping_cart_badge"));

    public static final Target MENU_BUTTON =
            Target.the("botón menú")
                    .located(By.id("react-burger-menu-btn"));

    public static final Target LOGOUT_LINK =
            Target.the("opción Logout")
                    .located(By.id("logout_sidebar_link"));

    public static final Target RESET_APP_STATE =
            Target.the("opción Reset App State")
                    .located(By.id("reset_sidebar_link"));

    /**
     * Botón "Add to cart" para cualquier producto.
     */
    public static final Target ADD_TO_CART_BUTTON =
            Target.the("Botón Agregar producto {0}")
                    .locatedBy("//div[text()='{0}']/ancestor::div[@class='inventory_item']//button");

             
    /**
     * Nombre de cualquier producto.
     */
    public static final Target PRODUCT_NAME =
            Target.the("Nombre del producto {0}")
                    .locatedBy("//div[@class='inventory_item_name' and text()='{0}']");

    /* Metodo que construye el Target dinámico segun el nombre del producto */
    public static Target botonAgregarProducto(String nombreProducto) {

            return Target.the("Botón Agregar al carrito para " + nombreProducto)
            .located(
                    By.xpath("//div[text()='" + nombreProducto + "']/ancestor::div[@class='inventory_item']//button")
            );

    }
}
