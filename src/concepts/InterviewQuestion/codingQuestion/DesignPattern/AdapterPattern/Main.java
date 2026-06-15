package concepts.InterviewQuestion.codingQuestion.DesignPattern.AdapterPattern;

public class Main {

    public static void main(String[] args) {

        XMLLogger xmlLogger = new XMLLogger();

        JSONLogger logger =
                new XMLToJSONLoggerAdapter(xmlLogger);

        logger.log("Application Started");
    }
}
