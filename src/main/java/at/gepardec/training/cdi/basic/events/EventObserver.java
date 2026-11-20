package at.gepardec.training.cdi.basic.events;

import org.slf4j.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.ObservesAsync;
import jakarta.enterprise.event.Reception;
import jakarta.inject.Inject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@ApplicationScoped
public class EventObserver {

    @Inject
    Logger logger;

    private final List<String> receivedMessages = new CopyOnWriteArrayList<>();

    /**
     * The method which observes an event of type String
     *
     * @param messageEvent the event this method observes
     * @throws Exception If the sleep fails
     */
    public void observe(@ObservesAsync(notifyObserver = Reception.IF_EXISTS) String messageEvent) throws Exception {
        Thread.sleep(3000);
        receivedMessages.add(messageEvent);
        logger.info("Message received. Message: '{}'", messageEvent);
    }

    public List<String> getReceivedMessages() {
        return List.copyOf(receivedMessages);
    }
}
