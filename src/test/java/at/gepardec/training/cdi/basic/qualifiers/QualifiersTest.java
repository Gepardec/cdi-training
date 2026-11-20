package at.gepardec.training.cdi.basic.qualifiers;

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
 * Exercise: Create a CDI Qualifier and annotate {@link Circle}, {@link Rectangle}, and {@link QualifiersController}
 * so that {@code circle} receives a {@link Circle} and {@code rectangle} receives a {@link Rectangle}.
 */
@Tag("exercise")
@EnableAutoWeld
// QualifiersController ist @RequestScoped -> daher aktivieren wir für diesen Test einen @RequestScoped-Kontext.
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        QualifiersController.class,
        Circle.class,
        Rectangle.class
})
class QualifiersTest {

    // QualifiersController injiziert Jakarta-MVC Models. Da im reinen Unit-Test kein Web-Server läuft,
    // stellen wir Models hier über eine kleine @Produces-Methode direkt für den Test bereit.
    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    QualifiersController controller;

    @Inject
    Models models;

    @Test
    void controller_shouldInjectQualifiedCircleAndRectangle() {
        // Ruft die Controller-Methode wie beim Seitenaufruf auf; sie schreibt die injizierten Klassennamen ins Model.
        controller.get();

        assertThat(models.get("circle"))
                .as("Das Feld 'circle' im QualifiersController muss eine Circle-Instanz erhalten")
                .isEqualTo("Circle");
        assertThat(models.get("rectangle"))
                .as("Das Feld 'rectangle' im QualifiersController muss eine Rectangle-Instanz erhalten (eigenen @Qualifier anlegen und @Alternative entfernen)")
                .isEqualTo("Rectangle");
    }
}
