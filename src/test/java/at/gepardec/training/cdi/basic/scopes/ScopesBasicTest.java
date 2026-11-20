package at.gepardec.training.cdi.basic.scopes;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.context.SessionScoped;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Fix the CDI scopes of {@link RequestBean}, {@link SessionBean}, and {@link ApplicationBean}
 * in package {@code at.gepardec.training.cdi.basic.scopes}.
 */
@Tag("exercise")
@EnableAutoWeld
@AddBeanClasses({
        RequestBean.class,
        SessionBean.class,
        ApplicationBean.class,
        DependentBean.class
})
class ScopesBasicTest {

    @Inject
    RequestContextController requestContextController;

    @Inject
    RequestBean requestBean;

    @Inject
    SessionBean sessionBean;

    @Inject
    ApplicationBean applicationBean;

    @Test
    void requestBean_shouldCreateFreshInstancePerRequest() {
        requestContextController.activate();
        try {
            assertThat(requestBean.incrementAndGet())
                    .as("First request should start at 1")
                    .isEqualTo(1);
            assertThat(requestBean.incrementAndGet())
                    .as("Same request should increment to 2")
                    .isEqualTo(2);
        } finally {
            requestContextController.deactivate();
        }

        requestContextController.activate();
        try {
            assertThat(requestBean.incrementAndGet())
                    .as("New request must get a fresh RequestBean starting at 1 (check @RequestScoped on RequestBean)")
                    .isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }
    }

    @Test
    void sessionBean_shouldBeAnnotatedWithSessionScoped() {
        assertThat(SessionBean.class.isAnnotationPresent(SessionScoped.class))
                .as("SessionBean must be annotated with @SessionScoped")
                .isTrue();
    }

    @Test
    void applicationBean_shouldBeAnnotatedWithApplicationScoped() {
        assertThat(ApplicationBean.class.isAnnotationPresent(ApplicationScoped.class))
                .as("ApplicationBean must be annotated with @ApplicationScoped")
                .isTrue();
    }
}
