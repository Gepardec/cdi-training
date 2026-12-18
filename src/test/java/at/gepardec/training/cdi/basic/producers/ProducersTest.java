package at.gepardec.training.cdi.basic.producers;

import at.gepardec.training.cdi.LoggerProducer;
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

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Implement {@code createCircles()} and {@code createRectangles()} with {@code @Produces} in {@link Producer}
 * and inject both lists into {@link ProducersController}.
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        ProducersController.class,
        Producer.class,
        LoggerProducer.class
})
class ProducersTest {

    // Stellt Jakarta-MVC Models im Unit-Test ohne Web-Server bereit.
    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    ProducersController controller;

    @Inject
    Models models;

    @Test
    @SuppressWarnings("unchecked")
    void controller_shouldReceiveProducedCircleAndRectangleLists() {
        controller.get();

        List<String> circleList = models.get("circleList", List.class);
        List<String> rectangleList = models.get("rectangleList", List.class);

        assertThat(circleList)
                .as("ProducersController sollte eine produzierte Liste mit mindestens einem Circle ins Model legen")
                .isNotEmpty()
                .allSatisfy(entry -> assertThat(entry).startsWith("Circle"));
        assertThat(rectangleList)
                .as("ProducersController sollte eine produzierte Liste mit mindestens einem Rectangle ins Model legen")
                .isNotEmpty()
                .allSatisfy(entry -> assertThat(entry).startsWith("Rectangle"));
    }
}
