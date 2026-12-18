package at.gepardec.training.cdi.basic.events;

import at.gepardec.training.cdi.LoggerProducer;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.event.Event;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Fix {@link EventObserver} (remove {@code Reception.IF_EXISTS} so the observer is notified even when not
 * yet instantiated) and fire events in {@link EventsController}.
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        EventsController.class,
        EventObserver.class,
        LoggerProducer.class
})
class EventsTest {

    @Inject
    EventsController controller;

    @Inject
    Event<String> textEvent;

    @Inject
    EventObserver eventObserver;

    @Test
    void controller_shouldFireSyncStringEvent() {
        controller.get();

        assertThat(eventObserver.getReceivedMessages())
                .as("EventsController.get() muss ein synchrones String-Event feuern und EventObserver muss es per @Observes String empfangen")
                .isNotEmpty();
    }

    @Test
    void asyncEvent_shouldBeDeliveredWithoutExistingObserverInstance() throws Exception {
        // fireAsync() startet die Event-Verarbeitung asynchron in einem separaten Thread und liefert eine CompletionStage.
        // Mit .toCompletableFuture().get(5, TimeUnit.SECONDS) wartet der Test maximal 5 Sekunden, bis alle
        // asynchronen Observer (inkl. Thread.sleep(3000) in EventObserver) fertig abgearbeitet wurden.
        // Wichtig: eventObserver wird vorher bewusst nicht aufgerufen, damit die CDI-Bean zu diesem Zeitpunkt noch nicht
        // existiert -> bei Reception.IF_EXISTS wird das Event daher NICHT zugestellt.
        textEvent.fireAsync("Hello CDI")
                .toCompletableFuture()
                .get(5, TimeUnit.SECONDS);

        assertThat(eventObserver.getReceivedMessages())
                .as("EventObserver sollte 'Hello CDI' empfangen haben (entferne notifyObserver = Reception.IF_EXISTS in EventObserver)")
                .containsExactly("Hello CDI");
    }
}
