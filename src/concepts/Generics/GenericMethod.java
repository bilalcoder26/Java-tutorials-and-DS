package concepts.Generics;

public class GenericMethod {
    public <T> void print(T data) {
        System.out.println(data);
    }

    public static void main(String[] args) {
        GenericMethod gm = new GenericMethod();
        gm.print("generic with string");
        gm.print(1001);
    }
}
