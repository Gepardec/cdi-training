package at.gepardec.training.cdi.basic.decorators;

import org.slf4j.Logger;

import jakarta.decorator.Delegate;
import jakarta.inject.Inject;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class ServiceDecorator implements ServiceApi {

    public static final List<String> CALL_LOG = new CopyOnWriteArrayList<>();

    @Inject
    private Logger log;

    @Inject
    @Delegate
    private ServiceApi delegate;

    @Override
    public void decorated() {
        CALL_LOG.add("decorator-before");
        log.info("decorated before. id=" + this.hashCode());
        delegate.decorated();
        log.info("decorated after. id=" + this.hashCode());
        CALL_LOG.add("decorator-after");
    }
}
