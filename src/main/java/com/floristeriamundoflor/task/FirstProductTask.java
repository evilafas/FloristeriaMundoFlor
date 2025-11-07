package com.floristeriamundoflor.task;

import com.floristeriamundoflor.interactions.EsperaFija;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.floristeriamundoflor.userInterfaces.AgregarProductoUI.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class FirstProductTask implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(CATEGORIA_AGRADECIMIENTOS, isVisible()).forNoMoreThan(60).seconds(),
                Click.on(CATEGORIA_AGRADECIMIENTOS),
                Click.on(TXT_PRODUCTO_UNO),
                EsperaFija.de(10),
                WaitUntil.the(TXT_CARRO, isVisible()).forNoMoreThan(10).seconds()
        );


    }

    public static FirstProductTask product() {
        return instrumented(FirstProductTask.class);
    }
}
