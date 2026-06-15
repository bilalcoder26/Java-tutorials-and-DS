package concepts.InterviewQuestion.codingQuestion.DesignPattern.DecoratorPattern;

public class LoggingDecorator extends DataSourceDecorator {

    public LoggingDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        System.out.println("[LOG] Writing data: " + data);
        super.writeData(data);
    }

    @Override
    public String readData() {
        System.out.println("[LOG] Reading data...");
        String result = super.readData();
        System.out.println("[LOG] Data read: " + result);
        return result;
    }
}
