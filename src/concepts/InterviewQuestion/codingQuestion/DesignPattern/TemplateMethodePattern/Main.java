package concepts.InterviewQuestion.codingQuestion.DesignPattern.TemplateMethodePattern;

public class Main {

    public static void main(String[] args) {

        DataParser csvParser = new CSVParser();
        csvParser.parseData();

        System.out.println("----------------");

        DataParser jsonParser = new JSONParser();
        jsonParser.parseData();
    }
}
