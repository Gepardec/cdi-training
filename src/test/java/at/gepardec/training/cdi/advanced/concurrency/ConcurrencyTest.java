package at.gepardec.training.cdi.advanced.concurrency;

import jakarta.enterprise.context.Dependent;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.servlet.http.HttpServletRequest;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates how {@link ContextProducer} captures request-scoped data into an immutable {@link Context} object
 * so that {@link Service} can safely execute on a separate worker thread without a {@code ContextNotActiveException}.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        ContextProducer.class,
        Service.class
})
class ConcurrencyTest {

    // Stellt im reinen Unit-Test einen minimalen HttpServletRequest-Stub für ContextProducer bereit.
    // Muss @Dependent sein, da ein JDK-Proxy (final) nicht mit einem Normal-Scope-Proxy umhüllt werden kann.
    @Produces
    @Dependent
    HttpServletRequest produceHttpServletRequest() {
        return (HttpServletRequest) Proxy.newProxyInstance(
                HttpServletRequest.class.getClassLoader(),
                new Class<?>[]{HttpServletRequest.class},
                (proxy, method, args) -> "getRequestURI".equals(method.getName())
                        ? "/cditraining/api/advanced/concurrency"
                        : null
        );
    }

    @Inject
    Service service;

    @Test
    void service_shouldAccessRequestContextDataOnWorkerThread() throws Exception {
        // service.execute() läuft auf einem separaten Executor-Thread, in dem kein @RequestScoped aktiv ist.
        // Da ContextProducer das unveränderliche Context-Objekt im Request erzeugt und per @Dependent bereitstellt,
        // tritt keine ContextNotActiveException auf.
        try (ExecutorService executor = Executors.newSingleThreadExecutor()) {
            String result = executor.submit(() -> service.execute()).get();
            assertThat(result).contains("/cditraining/api/advanced/concurrency");
        }
    }
}
