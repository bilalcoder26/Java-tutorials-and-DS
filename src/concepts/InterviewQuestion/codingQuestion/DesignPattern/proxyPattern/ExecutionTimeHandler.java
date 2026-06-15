package concepts.InterviewQuestion.codingQuestion.DesignPattern.proxyPattern;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class ExecutionTimeHandler
        implements InvocationHandler {

    private Object target;

    public ExecutionTimeHandler(Object target) {
        this.target = target;
    }

    @Override
    public Object invoke(
            Object proxy,
            Method method,
            Object[] args) throws Throwable {

        long start = System.currentTimeMillis();

        Object result =
                method.invoke(target, args);

        long end = System.currentTimeMillis();

        System.out.println(
                method.getName()
                        + " executed in "
                        + (end - start)
                        + " ms"
        );

        return result;
    }
}
