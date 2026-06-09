package Arrays;

import java.util.ArrayList;

class Student {
    int id;
    String name;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class p18
{
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();


        students.add(new Student(1,"Heet"));
        students.add(new Student(2,"Rahul"));
        students.add(new Student(3,"Aman"));

//        for (Student student : students){
//            System.out.println(student.id + " " + student.name);
//        }
//
//        students.forEach(student -> System.out.println(student.id + " " + student.name));

        students.stream()
                .filter(student->student.id>1)
                .forEach(student -> System.out.println(student.name));


    }
}
