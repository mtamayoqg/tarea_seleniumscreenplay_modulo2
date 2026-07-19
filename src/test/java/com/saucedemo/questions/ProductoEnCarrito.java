package com.saucedemo.questions;

import com.saucedemo.ui.CartPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class ProductoEnCarrito {

    public static Question<String> es() {

        return actor ->
                Text.of(CartPage.PRODUCT_NAME)
                        .answeredBy(actor);

    }

}