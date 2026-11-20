package at.gepardec.training.cdi.advanced.customscope;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.EnableWeld;
import org.jboss.weld.junit5.WeldInitiator;
import org.jboss.weld.junit5.WeldSetup;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates a custom CDI scope ({@link ExecutionScoped}) managed via {@link ExecutionContextExtension} and
 * {@link WithExecutionScopeInterceptor}.
 */
@EnableWeld
class CustomscopeTest {

    // Mit WeldInitiator aktivieren wir explizit die Extension (ExecutionContextExtension), den Interceptor
    // (WithExecutionScopeInterceptor) und den @RequestScoped-Kontext für den Test.
    @WeldSetup
    WeldInitiator weld = WeldInitiator.from(
                    WeldInitiator.createWeld()
                            .addExtensions(new ExecutionContextExtension())
                            .enableInterceptors(WithExecutionScopeInterceptor.class)
                            .addBeanClasses(
                                    CustomscopeController.class,
                                    WithExecutionScopeService.class,
                                    WithExecutionScopeInterceptor.class,
                                    IdService.class,
                                    LoggerProducer.class,
                                    CustomscopeTest.class))
            .activate(RequestScoped.class)
            .build();

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    CustomscopeController controller;

    @Inject
    Models models;

    @Test
    @SuppressWarnings("unchecked")
    void customScope_shouldReuseInstanceWithinExecutionAndCreateNewOnePerExecution() {
        controller.get();

        Map<String, List<String>> data = models.get("data", Map.class);
        List<String> exec1 = data.get("Execution 1");
        List<String> exec2 = data.get("Execution 2");

        // Innerhalb derselben Execution liefert IdService 3x exakt dieselbe UUID
        assertThat(exec1).hasSize(3);
        assertThat(exec1.stream().distinct().count()).isEqualTo(1);

        assertThat(exec2).hasSize(3);
        assertThat(exec2.stream().distinct().count()).isEqualTo(1);

        // Zwischen Execution 1 und Execution 2 wird der Scope neu gestartet -> unterschiedliche UUIDs
        assertThat(exec1.get(0)).isNotEqualTo(exec2.get(0));
    }
}
