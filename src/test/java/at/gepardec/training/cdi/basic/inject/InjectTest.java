package at.gepardec.training.cdi.basic.inject;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Fix field injection in {@link InjectFieldController} and constructor injection in
 * {@link InjectConstructorController}.
 */
@Tag("exercise")
@EnableAutoWeld
// Beide Controller und InjectModel sind @RequestScoped -> wir aktivieren den Request-Scope für jeden Test.
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        InjectFieldController.class,
        InjectConstructorController.class,
        InjectModel.class
})
class InjectTest {

    // Stellt Jakarta-MVC Models im Unit-Test ohne Web-Server über eine @Produces-Methode bereit.
    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    InjectFieldController fieldController;

    @Inject
    InjectConstructorController constructorController;

    @Inject
    Models models;

    @Test
    void fieldController_shouldUseCdiInjectedModel() {
        // Ohne @Inject am Feld 'model' wird InjectModel manuell mit new() erzeugt -> @Inject Models darin bleibt null (NullPointerException).
        fieldController.get();

        assertThat(models.get("name", String.class))
                .as("InjectFieldController muss InjectModel per @Inject beziehen, damit Models injiziert wird")
                .startsWith("Congratulations");
    }

    @Test
    void constructorController_shouldUseCdiInjectedConstructor() {
        // Ohne @Inject am Konstruktor (InjectModel) verwendet CDI den Default-Konstruktor -> model bleibt null (NullPointerException).
        constructorController.get();

        assertThat(models.get("name", String.class))
                .as("InjectConstructorController benötigt @Inject am Konstruktor mit InjectModel-Parameter")
                .startsWith("Congratulations");
    }
}
