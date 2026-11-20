package at.gepardec.training.cdi.basic.decorators;

import org.slf4j.Logger;

import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;

@Dependent
public class ServiceImpl implements ServiceApi {

    @Inject
    private Logger log;

    @Override
    public void decorated() {
        ServiceDecorator.CALL_LOG.add("impl-decorated");
        log.info("decorated. id=" + this.hashCode());
    }

    @Override
    public void nonDecorated() {
        ServiceDecorator.CALL_LOG.add("impl-nonDecorated");
        log.info("nonDecorated. id=" + this.hashCode());
    }
}
