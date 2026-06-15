package concepts.InterviewQuestion.codingQuestion.DesignPattern.DecoratorPattern;

public class FileDataSource implements DataSource{

    private String data;

    @Override
    public void writeData(String data) {
        this.data = data;

    }

    @Override
    public String readData() {
        return data;
    }
}
