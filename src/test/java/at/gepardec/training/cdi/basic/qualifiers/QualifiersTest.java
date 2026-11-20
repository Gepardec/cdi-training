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
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        QualifiersController.class,
        Circle.class,
        Rectangle.class
})
class QualifiersTest {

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
        controller.get();

        assertThat(models.get("circle"))
                .as("Field 'circle' in QualifiersController should receive a Circle instance")
                .isEqualTo("Circle");
        assertThat(models.get("rectangle"))
                .as("Field 'rectangle' in QualifiersController should receive a Rectangle instance (add a @Qualifier and remove @Alternative)")
                .isEqualTo("Rectangle");
    }
}
