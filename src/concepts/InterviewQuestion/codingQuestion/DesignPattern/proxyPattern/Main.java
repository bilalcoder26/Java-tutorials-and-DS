package concepts.InterviewQuestion.codingQuestion.DesignPattern.proxyPattern;

import java.lang.reflect.Proxy;

public class Main {

    public static void main(String[] args) {

        UserService realService =
                new UserServiceImpl();

        UserService proxyService =
                (UserService) Proxy.newProxyInstance(
                        realService.getClass()
                                .getClassLoader(),

                        realService.getClass()
                                .getInterfaces(),

                        new ExecutionTimeHandler(
                                realService)
                );

        proxyService.saveUser();

        proxyService.deleteUser();
    }
}
