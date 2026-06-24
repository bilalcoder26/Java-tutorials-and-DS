package concepts.Generics;

class Store implements Container<String> {

    public void add(String item) {
        System.out.println(item);
    }
}
