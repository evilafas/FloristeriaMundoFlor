package com.floristeriamundoflor.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class AbrirNavegador implements Interaction {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.url("https://www.floristeriamundoflor.com/")
        );
    }

    public static AbrirNavegador openWeb() {
        return instrumented(AbrirNavegador.class);
    
    }

    public static AbrirNavegador abrir() {
        return Tasks.instrumented(AbrirNavegador.class);
    }
}
