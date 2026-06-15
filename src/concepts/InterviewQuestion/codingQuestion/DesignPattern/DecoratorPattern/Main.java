package concepts.InterviewQuestion.codingQuestion.DesignPattern.DecoratorPattern;

public class Main {
    public static void main(String[] args) {

        DataSource dataSource = new FileDataSource();

        // Add logging functionality dynamically
        DataSource loggedDataSource =
                new LoggingDecorator(dataSource);

        loggedDataSource.writeData("Hello Decorator Pattern");

        String data = loggedDataSource.readData();

        System.out.println("Final Data: " + data);
    }
}
