package at.gepardec.training.cdi.basic.scopes;

import jakarta.enterprise.context.SessionScoped;
import jakarta.enterprise.context.control.RequestContextController;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;
import org.jboss.weld.junit5.auto.ActivateScopes;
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
// Aktiviert den @SessionScoped-Kontext für die Dauer der Testmethode (analog zu einer aktiven HTTP-Session).
@ActivateScopes(SessionScoped.class)
@AddBeanClasses({
        RequestBean.class,
        SessionBean.class,
        ApplicationBean.class,
        DependentBean.class
})
class ScopesBasicTest {

    // Mit dem RequestContextController können wir im Unit-Test explizit einzelne HTTP-Requests simulieren:
    // activate() startet einen neuen @RequestScoped-Kontext, deactivate() beendet ihn wieder.
    @Inject
    RequestContextController requestContextController;

    @Inject
    RequestBean requestBean;

    // Über Instance<T> holen wir die Beans pro Zugriff neu vom CDI-Container:
    // - Mit @SessionScoped / @ApplicationScoped liefert .get() immer dieselbe kontextuelle Instanz (Zähler steigt: 1 -> 2).
    // - Ohne Scope (@Dependent) erzeugt jedes .get() eine neue Instanz (Zähler bleibt bei 1).
    @Inject
    Instance<SessionBean> sessionBeanInstance;

    @Inject
    Instance<ApplicationBean> applicationBeanInstance;

    @Test
    void requestBean_shouldCreateFreshInstancePerRequest() {
        // 1. simulierter Request: Zähler steigt von 1 auf 2
        requestContextController.activate();
        try {
            assertThat(requestBean.incrementAndGet())
                    .as("Erster Request sollte bei 1 starten")
                    .isEqualTo(1);
            assertThat(requestBean.incrementAndGet())
                    .as("Innerhalb desselben Requests sollte der Zähler auf 2 steigen")
                    .isEqualTo(2);
        } finally {
            requestContextController.deactivate();
        }

        // 2. simulierter Request: Eine @RequestScoped-Bean muss neu erzeugt werden und wieder bei 1 starten
        requestContextController.activate();
        try {
            assertThat(requestBean.incrementAndGet())
                    .as("Ein neuer Request muss eine neue RequestBean-Instanz mit Zähler 1 erhalten (prüfe @RequestScoped an RequestBean)")
                    .isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }
    }

    @Test
    void sessionAndApplicationBeans_shouldKeepStateAcrossRequests() {
        requestContextController.activate();
        try {
            assertThat(sessionBeanInstance.get().incrementAndGet()).isEqualTo(1);
            assertThat(applicationBeanInstance.get().incrementAndGet()).isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }

        requestContextController.activate();
        try {
            assertThat(sessionBeanInstance.get().incrementAndGet())
                    .as("SessionBean muss ihren Zähler über Requests hinweg behalten (prüfe @SessionScoped an SessionBean)")
                    .isEqualTo(2);
            assertThat(applicationBeanInstance.get().incrementAndGet())
                    .as("ApplicationBean muss ihren Zähler über Requests hinweg behalten (prüfe @ApplicationScoped an ApplicationBean)")
                    .isEqualTo(2);
        } finally {
            requestContextController.deactivate();
        }
    }
}
