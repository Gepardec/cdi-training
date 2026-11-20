package at.gepardec.training.cdi.advanced.instance;

import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Produces;
import jakarta.inject.Inject;
import jakarta.mvc.Models;
import org.eclipse.krazo.core.ModelsImpl;
import org.jboss.weld.junit5.auto.ActivateScopes;
import org.jboss.weld.junit5.auto.AddBeanClasses;
import org.jboss.weld.junit5.auto.EnableAutoWeld;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Demonstrates programmatic bean lookup and type/qualifier filtering via {@code Instance<T>}.
 */
@EnableAutoWeld
@ActivateScopes(RequestScoped.class)
@AddBeanClasses({
        InstanceController.class,
        BeanChild.class,
        SecondBeanChild.class,
        BeanParent.class
})
class InstanceTest {

    @Produces
    @RequestScoped
    Models produceModels() {
        return new ModelsImpl();
    }

    @Inject
    InstanceController controller;

    @Inject
    Models models;

    @Test
    @SuppressWarnings("unchecked")
    void instance_shouldFilterBeansByTypeAndQualifier() {
        controller.get();

        Map<String, List<String>> data = models.get("data", Map.class);
        assertThat(data).isNotEmpty();

        // @Inject @Any Instance<BeanInterfaceRoot> findet alle 3 Implementierungen (BeanParent, BeanChild, SecondBeanChild)
        assertThat(data.get("@Inject @Any Instance<BeanInterfaceRoot>")).hasSize(3);
        // @Inject Instance<BeanInterfaceChild> (implizit @Default) findet nur BeanChild
        assertThat(data.get("@Inject Instance<BeanInterfaceChild>")).hasSize(1);
        // @Inject @Second Instance<BeanInterfaceChild> findet nur SecondBeanChild
        assertThat(data.get("@Inject @Second Instance<BeanInterfaceChild>")).hasSize(1);
    }
}
