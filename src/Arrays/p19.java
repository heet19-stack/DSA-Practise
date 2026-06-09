package Arrays;

import java.util.ArrayList;

class Employee{
    int id;
    String name;
    int salary;

    public Employee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
}

public class p19
{
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(1,"Heet",60000));
        employees.add(new Employee(2,"Rahul",30000));
        employees.add(new Employee(3,"Aman",50000));
        employees.add(new Employee(4,"Raj",65000));
        employees.add(new Employee(5,"Pranav",55000));

        //Printing all employee names
        employees.forEach(employee -> System.out.println(employee.name));

        //Printing all employees with salary > 50000

        employees.stream()
                .filter(employee -> employee.salary > 50000)
                .forEach(employee -> System.out.println(employee.id + " " + employee.name + " " + employee.salary));

        // Printing only salaries
        employees.stream()
                .map(employee -> employee.salary)
                .forEach(salary -> System.out.println(salary));

        //Using map anf filter
        employees.stream()
                .filter(employee -> employee.salary > 50000)
                .map(employee -> employee.name)
                .forEach(name -> System.out.println(name));
    }
}
