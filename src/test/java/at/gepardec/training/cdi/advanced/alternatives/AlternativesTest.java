package at.gepardec.training.cdi.advanced.alternatives;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAlternatives;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates {@code @Alternative}: {@link ServiceDev} is activated as an alternative for {@link Service},
 * while {@link ServiceProd} remains directly injectable by its concrete type.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@EnableAlternatives(ServiceDev.class)
@AddBeanClasses({
        AlternativesController.class,
        ServiceProd.class,
        ServiceDev.class
})
class AlternativesTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    AlternativesController controller;

    @Inject
    Models models;

    @Test
    void alternative_shouldReplaceInterfaceInjectionWhileKeepingOriginalBeanAvailable() {
        controller.get();

        // @Inject Service -> liefert die aktivierte @Alternative-Implementierung (ServiceDev)
        assertThat(models.get("result", String.class)).startsWith("ServiceDev@");
        // @Inject ServiceProd -> liefert weiterhin die Original-Implementierung
        assertThat(models.get("resultOriginal", String.class)).startsWith("ServiceProd@");
    }
}
