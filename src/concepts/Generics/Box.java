package concepts.Generics;

public class Box <T>{
    private T value;
    public void setValue(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public static void main(String[] args) {
        Box<String> box1 = new Box<>();
        box1.setValue("Hello");

        Box<Integer> box2 = new Box<>();
        box2.setValue(100);

        System.out.println(box1.getValue());
        System.out.println(box2.getValue());
    }
}
