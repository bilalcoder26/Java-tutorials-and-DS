package concepts.InterviewQuestion.codingQuestion.DesignPattern.AdapterPattern;
//existing legacy class

public class XMLLogger {

    public void logXML(String message) {
        System.out.println("<log>" + message + "</log>");
    }
}
