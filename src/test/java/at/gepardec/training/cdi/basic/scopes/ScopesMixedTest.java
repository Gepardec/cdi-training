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
 * Exercise: Fix the scopes of {@link MixedApplicationBean} ({@code @ApplicationScoped}),
 * {@link MixedSessionBean} ({@code @SessionScoped}), and {@link MixedRequestBean} ({@code @RequestScoped}).
 */
@Tag("exercise")
@EnableAutoWeld
@ActivateScopes(SessionScoped.class)
@AddBeanClasses({
        MixedApplicationBean.class,
        MixedSessionBean.class,
        MixedRequestBean.class
})
class ScopesMixedTest {

    @Inject
    RequestContextController requestContextController;

    // Über Instance<MixedApplicationBean> holen wir die Wurzel-Bean in jedem Request neu vom CDI-Container:
    // Nur wenn MixedApplicationBean wirklich @ApplicationScoped ist, bleibt sie über Requests hinweg dieselbe Instanz.
    @Inject
    Instance<MixedApplicationBean> mixedAppInstance;

    @Test
    void mixedScopes_shouldRespectEachBeansOwnScope() {
        // 1. simulierter Request
        requestContextController.activate();
        try {
            MixedApplicationBean app = mixedAppInstance.get();
            assertThat(app.incrementAndGet()).isEqualTo(1);
            assertThat(app.scopeMixSession().incrementAndGet()).isEqualTo(1);
            assertThat(app.scopeMixSession().scopeMixRequest().incrementAndGet()).isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }

        // 2. simulierter Request in derselben Session:
        // - MixedApplicationBean: @ApplicationScoped -> steigt auf 2
        // - MixedSessionBean: @SessionScoped -> steigt auf 2
        // - MixedRequestBean: @RequestScoped -> startet im neuen Request wieder bei 1
        requestContextController.activate();
        try {
            MixedApplicationBean app = mixedAppInstance.get();
            assertThat(app.incrementAndGet())
                    .as("MixedApplicationBean muss @ApplicationScoped sein und auf 2 steigen")
                    .isEqualTo(2);
            assertThat(app.scopeMixSession().incrementAndGet())
                    .as("MixedSessionBean muss @SessionScoped sein und auf 2 steigen")
                    .isEqualTo(2);
            assertThat(app.scopeMixSession().scopeMixRequest().incrementAndGet())
                    .as("MixedRequestBean muss @RequestScoped sein und im neuen Request wieder bei 1 starten")
                    .isEqualTo(1);
        } finally {
            requestContextController.deactivate();
        }
    }
}
