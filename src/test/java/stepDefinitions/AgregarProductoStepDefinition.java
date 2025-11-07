package stepDefinitions;

import com.floristeriamundoflor.interactions.AbrirNavegador;
import com.floristeriamundoflor.questions.ValidateFirstProduct;
import com.floristeriamundoflor.task.FirstProductTask;
import com.floristeriamundoflor.task.ValidateFirstProductTask;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import static com.floristeriamundoflor.userInterfaces.ValidateFirstProductUI.INPUT_VALIDATE_FIRST;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;
import static org.hamcrest.Matchers.equalTo;

public class AgregarProductoStepDefinition {


    @Before
    public void configuracion() {
        setTheStage(new OnlineCast());

    }

    @Dado("que el usuario se encuentre en la pagina web")
    public void que_el_usuario_se_encuentre_en_la_pagina_web() {
        theActorCalled("aleja").wasAbleTo(AbrirNavegador.abrir());

    }

    @Cuando("agregue un producto de la categoria agradecimientos")
    public void agregue_un_producto_de_la_categoria_agradecimientos() {
        theActorInTheSpotlight().attemptsTo(
                FirstProductTask.product()
        );

    }

    @Entonces("deberia ser visible la validacion {string}")
    public void deberia_ser_visible_la_validacion(String PrimerValor) {

        theActorInTheSpotlight().attemptsTo(
                ValidateFirstProductTask.ValidateFirst()
        );

        OnStage.theActorInTheSpotlight().should(

                seeThat(ValidateFirstProduct.validateProduct(INPUT_VALIDATE_FIRST), equalTo(PrimerValor))

        );

    }
}