package at.gepardec.training.cdi.basic.interceptors;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Enable {@link FirstInterceptor} and {@link SecondInterceptor} via {@code @Priority} (or {@code beans.xml})
 * so that {@link FirstInterceptor} runs before {@link SecondInterceptor}.
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        InterceptorsController.class,
        FirstInterceptor.class,
        SecondInterceptor.class,
        LoggerProducer.class
})
class InterceptorsTest {

    @Inject
    InterceptorsController controller;

    @BeforeEach
    void clearInvocations() {
        BaseInterceptor.INVOCATIONS.clear();
    }

    @Test
    void interceptors_shouldExecuteInPriorityOrder() {
        // InterceptorsController ist mit @SecondIntercept und @FirstIntercept annotiert.
        // Ohne @Priority (oder Eintrag in beans.xml) sind die Interceptors nicht aktiviert -> INVOCATIONS bleibt leer.
        controller.basic();

        assertThat(BaseInterceptor.INVOCATIONS)
                .as("FirstInterceptor und SecondInterceptor müssen aktiviert und in der Reihenfolge First -> Second ausgeführt werden (z. B. via @Priority)")
                .containsExactly("FirstInterceptor", "SecondInterceptor");
    }
}
