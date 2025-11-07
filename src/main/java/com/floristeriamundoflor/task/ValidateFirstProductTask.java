package com.floristeriamundoflor.task;

import com.floristeriamundoflor.interactions.EsperaFija;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.floristeriamundoflor.userInterfaces.ValidateFirstProductUI.INPUT_VER_CARRITO;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class ValidateFirstProductTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(INPUT_VER_CARRITO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(INPUT_VER_CARRITO),
                EsperaFija.de(10)
        );
    }

    public static ValidateFirstProductTask ValidateFirst() {
        return instrumented(ValidateFirstProductTask.class);
    }
}