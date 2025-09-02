package task3;

import java.util.ArrayList;
import java.util.LinkedList;

public class StudentsMain {


    public static void main(String[] args) {
        ArrayList<Lesson> lessons = new ArrayList<>();
        lessons.add(new Lesson("Riyaziyyat", "Hedef", 45));
        lessons.add(new Lesson("Java Backend", "Ltc lab", 120));
        lessons.add(new Lesson("Ingilis dili", "Zefer", 45));
        lessons.add(new Lesson("Tarix", "Dahi", 60));
        lessons.add(new Lesson("Fizika", "Dahi", 90));


        System.out.println(lessons.getFirst());
        System.out.println(lessons.getLast());
        System.out.println("_____________________");
        while (!lessons.isEmpty()) {
            Lesson lesson = lessons.removeFirst();
            System.out.println("Ilk ders : " + lesson);
            System.out.println("Qalan dersler : " + lessons.size());
            System.out.println(lessons);


        }

        LinkedList<Student> students = new LinkedList<>();


        students.add(new Student("Ayan","2","Riyaziyyat"));
        students.add(new Student("Aylin","3","Tarix"));
        students.add(new Student("Aynur","9","ingilis dili"));
        students.add(new Student("Nigar","45","Fizika"));
        students.add(new Student("Fazil","7","Java Backend"));
        students.add(new Student("Ferid","89","Java Backend"));
        students.add(new Student("Solmaz","32","Riyaziyyat"));
        students.add(new Student("Aide","67","Fizika"));


        System.out.println("_____________________");
        while (!students.isEmpty()) {
            Student student = students.removeFirst();
            System.out.println("Tələbə " + student.getStudentName() + " (" + student.getStudentID() + ") "
                    + "dərsə daxil oldu: " + student.getEnrolledLesson());
            System.out.println("Növbədə qalan tələbələrin sayı: " + students.size());
        }

        System.out.println("\nBütün tələbələr dərsə daxil oldu. Dərs başladı!");
    }







}


