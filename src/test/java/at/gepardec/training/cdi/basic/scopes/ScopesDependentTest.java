package at.gepardec.training.cdi.basic.scopes;

import jakarta.enterprise.context.SessionScoped;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Exercise: Annotate {@link DependentBean} with {@code @Dependent} and verify that each owning bean gets its own
 * {@link DependentBean} instance whose lifetime matches the owner's scope.
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(SessionScoped.class)
@AddBeanClasses({
        RequestBean.class,
        SessionBean.class,
        ApplicationBean.class,
        DependentBean.class
})
class ScopesDependentTest {

    @Inject
    RequestContextController requestContextController;

    @Inject
    RequestBean requestBean;

    @Inject
    ApplicationBean applicationBean;

    @Test
    void dependentBean_shouldShareLifetimeOfOwningBean() {
        // 1. simulierter Request: RequestBean und ApplicationBean erhalten jeweils ihre eigene DependentBean-Instanz.
        requestContextController.activate();
        try {
            assertThat(requestBean.dependentBean().incrementAndGet()).isEqualTo(1);
            assertThat(applicationBean.dependentBean().incrementAndGet()).isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }

        // 2. simulierter Request:
        // - RequestBean wird neu erzeugt -> dessen DependentBean startet wieder bei 1.
        // - ApplicationBean lebt weiter -> dessen DependentBean steigt auf 2.
        requestContextController.activate();
        try {
            assertThat(requestBean.dependentBean().incrementAndGet())
                    .as("Die DependentBean in RequestBean muss mit jedem neuen Request wieder bei 1 starten (prüfe @RequestScoped an RequestBean)")
                    .isEqualTo(1);
            assertThat(applicationBean.dependentBean().incrementAndGet())
                    .as("Die DependentBean in ApplicationBean teilt deren Lebensdauer und steigt auf 2")
                    .isEqualTo(2);
        } finally {
            requestContextController.deactivate();
        }
    }
}
