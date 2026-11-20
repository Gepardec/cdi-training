package at.gepardec.training.cdi.basic.decorators;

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
 * Exercise: Enable {@link ServiceDecorator} using {@code @Decorator} and {@code @Priority(1)}.
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        DecoratorsController.class,
        ServiceImpl.class,
        ServiceDecorator.class,
        LoggerProducer.class
})
class DecoratorsTest {

    @Inject
    DecoratorsController controller;

    @BeforeEach
    void clearLog() {
        ServiceDecorator.CALL_LOG.clear();
    }

    @Test
    void serviceDecorator_shouldWrapDecoratedMethodOnly() {
        // DecoratorsController ruft service.decorated() und anschließend service.nonDecorated() auf.
        // Nur decorated() ist in ServiceDecorator überschrieben und wird dekoriert.
        controller.get();

        assertThat(ServiceDecorator.CALL_LOG)
                .as("ServiceDecorator muss mit @Decorator und @Priority(1) aktiviert werden und decorated() umschließen")
                .containsExactly(
                        "decorator-before",
                        "impl-decorated",
                        "decorator-after",
                        "impl-nonDecorated"
                );
    }
}
