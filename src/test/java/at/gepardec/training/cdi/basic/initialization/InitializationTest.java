package at.gepardec.training.cdi.basic.initialization;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Add {@code @PostConstruct} to {@code logInit()} and {@code @PreDestroy} to {@code logDestroy()} in
 * {@link NormalScopedBean} and {@link DependentBean} (or {@link BaseBean}), and trigger lazy initialization of
 * {@code requestBean} inside {@link InitializationController#get()}.
 */
@Tag("exercise")
@EnableAutoWeld
@AddBeanClasses({
        InitializationController.class,
        NormalScopedBean.class,
        DependentBean.class,
        LoggerProducer.class
})
class InitializationTest {

    @Inject
    RequestContextController requestContextController;

    @Inject
    InitializationController controller;

    @BeforeEach
    void reset() {
        BaseBean.resetCounters();
    }

    @Test
    void lifecycleCallbacks_shouldBeInvokedOnInitAndDestroy() {
        // Request-Kontext aktivieren und Controller aufrufen:
        // Da NormalScopedBean @RequestScoped (also lazy) ist, wird @PostConstruct erst aufgerufen,
        // wenn im InitializationController tatsächlich eine Methode auf requestBean aufgerufen wird!
        requestContextController.activate();
        try {
            controller.get();

            assertThat(BaseBean.getInitCount())
                    .as("Mindestens NormalScopedBean und DependentBean müssen beim Request via @PostConstruct initialisiert werden (und requestBean im Controller angesprochen werden)")
                    .isGreaterThanOrEqualTo(2);
        } finally {
            // Beim Beenden des Request-Kontexts muss CDI die @PreDestroy-Callbacks ausführen.
            requestContextController.deactivate();
        }

        assertThat(BaseBean.getDestroyCount())
                .as("Beim Beenden des Request-Kontexts muss @PreDestroy auf den zerstörten Beans aufgerufen werden")
                .isGreaterThanOrEqualTo(1);
    }
}
