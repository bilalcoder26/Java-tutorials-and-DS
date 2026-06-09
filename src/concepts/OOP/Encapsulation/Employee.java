package concepts.OOP.Encapsulation;
/*
How to crrate immutable class (Rules)
1--> class ko final banao
2--> Variables private final karo
3--> Setter method remove karo
4--> Deep copy karo (agar object variable ho)
 */
final public class Employee {
    private final String name;
    public Employee(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

}
