package concepts.InterviewQuestion.codingQuestion.DesignPattern.BuilderPattern;

public class Main {

    public static void main(String[] args) {

        Computer computer =
                new Computer.Builder("i7", 16)
                        .storage(512)
                        .bluetooth(true)
                        .wifi(true)
                        .build();

        System.out.println(computer);
    }
}
