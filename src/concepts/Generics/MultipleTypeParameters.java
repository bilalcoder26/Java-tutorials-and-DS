package concepts.Generics;

public class MultipleTypeParameters <K,V>{
    K key;
    V value;

    MultipleTypeParameters(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println(key + " " + value);
    }

    public static void main(String[] args) {
        MultipleTypeParameters<String,Integer> multiTypeGeneric = new MultipleTypeParameters<>("Bilal",101);
        multiTypeGeneric.display();
    }
}
