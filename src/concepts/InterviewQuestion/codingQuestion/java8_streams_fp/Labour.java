package concepts.InterviewQuestion.codingQuestion.java8_streams_fp;

import java.util.Arrays;
import java.util.List;

// //**Summing:** Calculate the total sum of ages of all employees whose salary is > 50,000.
public class Labour {
    int age;
    double salary;
    Labour(int age, double salary){
        this.age = age;
        this.salary = salary;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public static void main(String[] args) {
        List<Labour> labours = Arrays.asList(
                new Labour(25,40000),
                new Labour(30,60000),
                new Labour(35,80000),
                new Labour(28,45000)
        );
        int totalAge = labours.stream().filter(lab -> lab.getSalary() >50000)
                .mapToInt(Labour::getAge)
                .sum();
        System.out.println("Total age : " + totalAge);
        System.out.println("without stream Traditional loop");
        int sumOfAges =0;
        for(Labour lab: labours){
            if(lab.getSalary() >50000){
                sumOfAges += lab.getAge();
            }
        }
        System.out.println("traditional loop  " +sumOfAges);
    }
}
