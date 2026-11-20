package at.gepardec.training.cdi.advanced.dynamicdefault;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates how a {@code @Produces @Default} method in {@link ServiceProducer} can dynamically switch the
 * default {@link Service} implementation at runtime.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@AddBeanClasses({
        DynamicDefaultController.class,
        ServiceProducer.class,
        ServiceOne.class,
        ServiceTwo.class,
        LoggerProducer.class
})
class DynamicDefaultTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    DynamicDefaultController controller;

    @Inject
    Models models;

    @Test
    @Order(1)
    void dynamicDefault_shouldSwitchToServiceOneInFirstRequest() {
        controller.get("ServiceOne");
        assertThat(models.get("result", String.class)).startsWith("ServiceOne@");
    }

    @Test
    @Order(2)
    void dynamicDefault_shouldSwitchToServiceTwoInNewRequest() {
        // Neuer @RequestScoped-Kontext: ServiceProducer.createService() wird erneut aufgerufen und liefert nun ServiceTwo
        controller.get("ServiceTwo");
        assertThat(models.get("result", String.class)).startsWith("ServiceTwo@");
    }
}
