package at.gepardec.training.cdi.advanced.lookupfactory;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates {@link ServiceFactory} encapsulating programmatic {@code Instance<Service>} lookup and proper
 * cleanup of {@code @Dependent} beans.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        LookupFactoryController.class,
        ServiceFactory.class,
        ServiceA.class,
        ServiceB.class
})
class LookupFactoryTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    LookupFactoryController controller;

    @Inject
    Models models;

    @Test
    void lookupFactory_shouldResolveServiceByTypeParameter() {
        controller.get("A");
        assertThat(models.get("result", String.class)).startsWith("ServiceA@");

        controller.get("B");
        assertThat(models.get("result", String.class)).startsWith("ServiceB@");
    }
}
