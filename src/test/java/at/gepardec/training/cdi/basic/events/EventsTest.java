package at.gepardec.training.cdi.basic.events;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.event.Event;
import jakarta.enterprise.event.ObservesAsync;
import jakarta.enterprise.event.Reception;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Fix {@link EventObserver} (remove {@code Reception.IF_EXISTS} so the observer is notified even when not
 * yet instantiated) and fire events in {@link EventsController}.
 */
@Tag("exercise")
@EnableAutoWeld
@AddBeanClasses({
        EventObserver.class,
        LoggerProducer.class
})
class EventsTest {

    @Inject
    Event<String> textEvent;

    @Test
    void asyncEvent_shouldBeDeliveredWithoutExistingObserverInstance() throws Exception {
        Method observeMethod = EventObserver.class.getDeclaredMethod("observe", String.class);
        ObservesAsync annotation = observeMethod.getParameters()[0].getAnnotation(ObservesAsync.class);

        assertThat(annotation)
                .as("EventObserver.observe(String) must be annotated with @ObservesAsync")
                .isNotNull();
        assertThat(annotation.notifyObserver())
                .as("Remove notifyObserver = Reception.IF_EXISTS from @ObservesAsync so Weld creates the observer on demand")
                .isEqualTo(Reception.ALWAYS);

        String payload = textEvent.fireAsync("Hello CDI").toCompletableFuture().get(5, TimeUnit.SECONDS);
        assertThat(payload).isEqualTo("Hello CDI");
    }
}
