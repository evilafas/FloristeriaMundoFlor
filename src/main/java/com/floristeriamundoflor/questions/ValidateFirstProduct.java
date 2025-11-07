package com.floristeriamundoflor.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidateFirstProduct implements Question<String> {

    private final Target product_one;

    public ValidateFirstProduct(Target product_one) {
        this.product_one = product_one;
    }

    public static ValidateFirstProduct validateProduct(Target product_one) {
        return new ValidateFirstProduct(product_one);
    }

    @Override
    public String answeredBy(Actor actor) {
        actor.attemptsTo(
                WaitUntil.the(product_one, isVisible()).forNoMoreThan(20).seconds()
        );

        return product_one.resolveFor(actor).getText().trim();
    }
}
