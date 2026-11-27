package at.gepardec.training.cdi.advanced.startupevent;

import org.slf4j.Logger;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import jakarta.enterprise.event.Startup;
import jakarta.inject.Inject;

@ApplicationScoped
public class StartupObserver {

    @Inject
    private Logger log;

    private boolean started;

    void observeStartup(@Observes Startup event) {
        started = true;
        log.info("Startup observed by " + getClass().getSimpleName());
    }

    public boolean isStarted() {
        return started;
    }
}
