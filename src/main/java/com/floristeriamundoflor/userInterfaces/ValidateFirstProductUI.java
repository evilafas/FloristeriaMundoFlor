package com.floristeriamundoflor.userInterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ValidateFirstProductUI {

    public static final Target INPUT_VER_CARRITO = Target.the("INGRESAR A CARRITO").located(By.xpath("(//a[text()='Ver carrito'])[2]"));
    public static final Target INPUT_VALIDATE_FIRST = Target.the("VALIDAR PRODUCTO").located(By.xpath("(//a[@class='product-name'])[1]"));


}
