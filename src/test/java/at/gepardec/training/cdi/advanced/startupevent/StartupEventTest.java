package at.gepardec.training.cdi.advanced.startupevent;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates firing a synchronous {@link StartupEvent} to notify decoupled observers such as {@link StartupObserver}.
 */
@EnableAutoWeld
@AddBeanClasses({
        StartupWebListener.class,
        StartupObserver.class,
        LoggerProducer.class
})
class StartupEventTest {

    @Inject
    Event<StartupEvent> startupEvent;

    @Inject
    StartupWebListener startupWebListener;

    @Test
    void startupEvent_shouldNotifyStartupObserver() {
        // 1. Direkter Test des StartupEvent-Payloads
        StartupEvent event = new StartupEvent();
        startupEvent.fire(event);
        assertThat(event.observerIds()).containsExactly("StartupObserver");

        // 2. Aufruf des ServletContextListener wie beim Container-Start
        startupWebListener.contextInitialized(null);
    }
}
