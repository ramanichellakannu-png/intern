package day6;

import java.util.*;

class Employee {

    String name;
    String dept;
    int salary;

    // Constructor
    Employee(String name, String dept, int salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    // Display employee details
    public String toString() {
        return name + " | " + dept + " | " + salary;
    }
}

public class Main {

    public static void main(String[] args) {

        // Create ArrayList
        ArrayList<Employee> employees = new ArrayList<>();

        // Add employee details
        employees.add(new Employee("Arun", "IT", 30000));
        employees.add(new Employee("Bala", "HR", 25000));
        employees.add(new Employee("Anu", "IT", 50000));
        employees.add(new Employee("David", "HR", 40000));

        // 1. Sort by name
        employees.sort(
            Comparator.comparing(e -> e.name)
        );

        System.out.println("Sort by Name:");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // 2. Sort by department
        employees.sort(
            Comparator.comparing(e -> e.dept)
        );

        System.out.println("\nSort by Department:");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // 3. Sort by salary (high to low)
        employees.sort(
            Comparator.comparingInt((Employee e) -> e.salary)
                      .reversed()
        );

        System.out.println("\nSort by Salary:");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // 4. Group employees by department
        Map<String, List<Employee>> grouped = new TreeMap<>();

        for (Employee e : employees) {

            grouped.computeIfAbsent(
                e.dept,
                k -> new ArrayList<>()
            ).add(e);
        }

        System.out.println("\nEmployees by Department:");

        for (String dept : grouped.keySet()) {

            System.out.println(dept + ":");

            for (Employee e : grouped.get(dept)) {
                System.out.println(e);
            }
        }

        // 5. Find highest-paid employee in each department
        System.out.println("\nHighest Paid Employee:");

        for (String dept : grouped.keySet()) {

            Employee highest = Collections.max(
                grouped.get(dept),
                Comparator.comparingInt(e -> e.salary)
            );

            System.out.println(dept + ": " + highest);
        }
    }
}
