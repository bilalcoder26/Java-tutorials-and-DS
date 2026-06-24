package concepts.Generics;

public class GenericConstructor {
    <T>GenericConstructor(T data){
        System.out.println(data);
    }

    public static void main(String[] args) {
        new GenericConstructor("Bilal");
        new GenericConstructor(100);
    }
}
