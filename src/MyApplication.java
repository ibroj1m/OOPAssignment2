import models.Employee;
import models.Person;
import models.Student;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MyApplication{
    public static void main(String[] args) throws FileNotFoundException {

        ArrayList<Person> people = new ArrayList<>();

        File empFile = new File("Employees.txt");
        if (empFile.exists()) {
            Scanner empScanner = new Scanner(empFile);
            while (empScanner.hasNext()) {
                String name = empScanner.next();
                String surname = empScanner.next();
                String position = empScanner.next();
                double salary = empScanner.nextDouble();
                people.add(new Employee(name, surname, position, salary));
            }
            empScanner.close();
        }


        File studFile = new File("Students.txt");
        if (studFile.exists()) {
            Scanner studScanner = new Scanner(studFile);
            while (studScanner.hasNext()) {
                String name = studScanner.next();
                String surname = studScanner.next();
                double gpa = studScanner.nextDouble();
                people.add(new Student(name, surname, gpa));
            }
            studScanner.close();
        }


        Collections.sort(people);


        printData(people);
    }


    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}