package concepts.InterviewQuestion.codingQuestion.DesignPattern.AdapterPattern;

//step3
public class XMLToJSONLoggerAdapter implements JSONLogger {

    private XMLLogger xmlLogger;

    public XMLToJSONLoggerAdapter(XMLLogger xmlLogger) {
        this.xmlLogger = xmlLogger;
    }

    @Override
    public void log(String message) {

        String jsonMessage =
                "{\"message\":\"" + message + "\"}";

        xmlLogger.logXML(jsonMessage);
    }
}