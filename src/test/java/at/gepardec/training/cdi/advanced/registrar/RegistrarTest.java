package at.gepardec.training.cdi.advanced.registrar;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates the Registrar pattern: capturing results of asynchronous {@code fireAsync()} executions in an
 * {@code @ApplicationScoped} {@link EventResultRegistrar}.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        RegistrarController.class,
        EventResultRegistrar.class,
        EventObserver.class,
        LoggerProducer.class
})
class RegistrarTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    RegistrarController controller;

    @Inject
    EventResultRegistrar registrar;

    @Inject
    Models models;

    @Test
    @SuppressWarnings("unchecked")
    void registrar_shouldCaptureSuccessAndFailedAsyncEvents() throws InterruptedException {
        controller.clear();
        controller.fire("successEvent");
        controller.fire("failedEvent");

        // Da fireAsync() asynchron läuft, warten wir kurz, bis beide Ergebnisse im Registrar eingetroffen sind.
        long deadline = System.currentTimeMillis() + 3000;
        while ((registrar.successEvents().isEmpty() || registrar.failedEvents().isEmpty())
                && System.currentTimeMillis() < deadline) {
            Thread.sleep(50);
        }

        controller.get();

        assertThat((Set<String>) models.get("successEvents")).hasSize(1);
        assertThat((Set<String>) models.get("failedEvents")).hasSize(1);
    }
}
