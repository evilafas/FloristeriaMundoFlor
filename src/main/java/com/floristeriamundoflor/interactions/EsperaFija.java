package com.floristeriamundoflor.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

public class EsperaFija implements Task {

    private final int segundos;

    public EsperaFija(int segundos) {
        this.segundos = segundos;
    }

    public static EsperaFija de(int segundos) {
        return new EsperaFija(segundos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        try {
            Thread.sleep(segundos * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
