package at.gepardec.training.cdi.basic.initialization;

import org.slf4j.Logger;

import jakarta.inject.Inject;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Don't do anything here!
 */
public abstract class BaseBean implements Serializable {

    private static final AtomicInteger INIT_COUNT = new AtomicInteger();
    private static final AtomicInteger DESTROY_COUNT = new AtomicInteger();

    @Inject
    private Logger log;

    public void logInit() {
        INIT_COUNT.incrementAndGet();
        log.info(this.getClass().getSimpleName() + " got initialized");
    }

    public void logDestroy() {
        DESTROY_COUNT.incrementAndGet();
        log.info(this.getClass().getSimpleName() + " got destroyed");
    }

    public static void resetCounters() {
        INIT_COUNT.set(0);
        DESTROY_COUNT.set(0);
    }

    public static int getInitCount() {
        return INIT_COUNT.get();
    }

    public static int getDestroyCount() {
        return DESTROY_COUNT.get();
    }
}
