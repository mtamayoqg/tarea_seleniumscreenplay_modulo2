package com.saucedemo.questions;

import com.saucedemo.ui.ProductsPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TituloProductos {

    public static Question<String> es() {
        return actor -> Text.of(ProductsPage.PRODUCTS_TITLE)
                            .answeredBy(actor);
    }

}