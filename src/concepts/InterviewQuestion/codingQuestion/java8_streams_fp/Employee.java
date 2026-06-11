package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;
/*
1. **Group by and Count:** Given a list of `Employee` objects, group them by `Department`
    and find the count of employees in each.
2. **Max/Min:** Find the highest-paid employee in each department using
    `Collectors.groupingBy` and `Collectors.maxBy`.
 */

import java.util.*;
import java.util.stream.Collectors;

public class Employee {
    String name;
    String Department;
    int salary;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return  name + " (" + salary + " )";
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String department) {
        Department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    Employee(String name, String Department, int salary){
        this.name = name;
        this.Department = Department;
        this.salary = salary;

    }

    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(
                new Employee("A", "HR",500),
                new Employee("B", "IT",100000),
                new Employee("C", "IT",2000),
                new Employee("D", "HR",90000),
                new Employee("E", "Finance",100)
        );

        Map<String, Integer> map = new HashMap<>();
        for(Employee emp : list){
            String dept = emp.Department;
            if(map.containsKey(dept)){
                map.put(dept, map.get(dept) +1);
            }else {
                map.put(dept,1);
            }
        }
        System.out.println(map);

        // optimized approach using java8 streams
        Map<String, Long> result = list.stream().collect(Collectors.groupingBy(
                emp -> emp.Department,
                Collectors.counting()
        ));
        System.out.println("optimized approach using java8 streams" + result);

        System.out.println("----------------------- sorting + counting with comments");

        Map<String, Long> result2 =
        // step1 : List<Employee> ko stream me convert kiya (Processing pipeline start)
                list.stream()
                        .collect(Collectors.groupingBy(
                                e -> e.Department, // step2: Har Employee ko uska department ke basis par group karo
                                Collectors.counting() // step3: Har department me kitne employee hain --> count karo
                        ))
                    // ab tak result hai : Map<Department, count>
                    // Example : {HR=2,IT=2,FINANCE=1}
                        .entrySet()  // step4: Map ko Set<Map.Entry> me convert kiya
                                        // kyuki sorting directly map pe nahi hoti
                        .stream()
                        .sorted((a,b) -> Long.compare(b.getValue(), a.getValue()))
                //step6: sorting logic
                // a.getValue() = count of department A
                // b.getValue() = count of department B
                // b-a --> descending order (highest count first)
                        .collect(Collectors.toMap(
                                Map.Entry::getKey, // step 7 : key = department
                                Map.Entry:: getValue, // step 8 : value = count
                                (a,b) -> a, //step 9 : collision handler (duplicate key aaye to
                                                        // yaha normally use nhi hota hai but mandatory syntax hai
                                LinkedHashMap:: new   // step10: LinkedHashMap use kiya
                                                        // kyuki ye insertion order perserve karta hai (sorted maintain rahega)
                        ));
        System.out.println("result2 sorting + counting --> " + result2 );
        System.out.println("highest-paid employee in each department using");
        Map<String, Optional<Employee>> result3 = list.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(
                                Comparator.comparingInt(Employee::getSalary)
                        )
                ));
        System.out.println("highest-paid employee in each department using --> " + result3);

        // Approach 3: Stream without Optional (Better)
        Map<String, Employee> highestWithoutOpt = list.stream()
                .collect(Collectors.toMap(
                        Employee::getDepartment,
                        emp -> emp,
                        (e1, e2) -> e1.getSalary() > e2.getSalary() ? e1 : e2
                ));
        System.out.println("Highest paid (without Optional): " + highestWithoutOpt);


     }


}
