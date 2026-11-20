package at.gepardec.training.cdi.basic.interceptors;

import org.slf4j.Logger;

import jakarta.inject.Inject;
import jakarta.interceptor.InvocationContext;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public abstract class BaseInterceptor {

    public static final List<String> INVOCATIONS = new CopyOnWriteArrayList<>();

    @Inject
    protected Logger logger;

    protected Object logAndProceed(final InvocationContext ic) throws Exception {
        INVOCATIONS.add(getClass().getSuperclass().getSimpleName().equals("BaseInterceptor")
                ? getClass().getSimpleName()
                : getClass().getSuperclass().getSimpleName());
        String interceptedMethodInfo = ic.getTarget().getClass().getSuperclass().getSimpleName() + "." + ic.getMethod().getName() + "(...)";
        logger.info("start  -> " + interceptedMethodInfo);
        final Object result = ic.proceed();
        logger.info("end  -> " + interceptedMethodInfo);
        return result;
    }
}
