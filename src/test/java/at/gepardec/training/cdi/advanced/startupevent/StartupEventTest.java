package at.gepardec.training.cdi.advanced.startupevent;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates observing the native CDI 4.0 {@link jakarta.enterprise.event.Startup} event in {@link StartupObserver}.
 */
@EnableAutoWeld
@AddBeanClasses({
        StartupObserver.class,
        LoggerProducer.class
})
class StartupEventTest {

    @Inject
    StartupObserver startupObserver;

    @Test
    void startupEvent_shouldNotifyStartupObserver() {
        assertThat(startupObserver.isStarted()).isTrue();
    }
}
