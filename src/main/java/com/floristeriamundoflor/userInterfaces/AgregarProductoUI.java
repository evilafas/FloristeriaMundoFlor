package com.floristeriamundoflor.userInterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class AgregarProductoUI {

    public static final Target CATEGORIA_AGRADECIMIENTOS = Target.the("Categoría Agradecimientos")
            .located(By.xpath("//li[contains(@class,'menu-item')]/a[contains(text(),'Agradecimientos')]\n"));
    public static final Target TXT_ESTILO = Target.the("CATEGORIA").located(By.xpath("//div[@data-product-id=\"4079\"]"));
    public static final Target TXT_PRODUCTO_UNO = Target.the("AGREGAR AL CARRO").located(By.xpath("//img[contains(@src, 'ancheta_frutas')]/ancestor::*[contains(@class,'product')]//a[contains(@class, 'add_to_cart_button')]"));
    public static final Target TXT_CARRO = Target.the("CLICK EN EL CARRO").located(By.cssSelector("a.dropdown-toggle.mini-cart"));


}
