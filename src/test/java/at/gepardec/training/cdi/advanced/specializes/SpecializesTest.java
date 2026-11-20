package at.gepardec.training.cdi.advanced.specializes;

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
 * Demonstrates {@code @Specializes}: {@link ServiceSpecialized} completely replaces {@link ServiceOriginal},
 * so even injecting {@link ServiceOriginal} directly resolves to {@link ServiceSpecialized}.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        SpecializesController.class,
        ServiceOriginal.class,
        ServiceSpecialized.class
})
class SpecializesTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    SpecializesController controller;

    @Inject
    Models models;

    @Test
    void specializes_shouldCompletelyOverrideOriginalBean() {
        controller.get();

        // Sowohl @Inject Service als auch @Inject ServiceOriginal liefern ServiceSpecialized
        assertThat(models.get("result", String.class)).startsWith("ServiceSpecialized@");
        assertThat(models.get("resultOriginal", String.class)).startsWith("ServiceSpecialized@");
    }
}
