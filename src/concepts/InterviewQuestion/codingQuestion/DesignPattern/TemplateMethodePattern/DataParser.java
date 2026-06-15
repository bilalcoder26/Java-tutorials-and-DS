package concepts.InterviewQuestion.codingQuestion.DesignPattern.TemplateMethodePattern;

public abstract class DataParser {

    // Template Method
    public final void parseData() {
        openFile();
        parse();
        closeFile();
    }

    private void openFile() {
        System.out.println("Opening File...");
    }

    protected abstract void parse();

    private void closeFile() {
        System.out.println("Closing File...");
    }
}
