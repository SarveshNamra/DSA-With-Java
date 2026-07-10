package OOP;

import OOP.Class_student.Students;    // we are importing Students class from Students.java

public class access_modifiers {
    public static void fun(Students x,int y){
        //System.out.println(x.name +" "+ y.rno);  // As rno is private access in Student Class.
        return;
    }

    public static void main(String[] args) {
        Students s1 = new Students();
        s1.name = "Ajay";
        //s1.rno = 23;   // This can be accessible when rno will become public
        //s1.precentage = 55.7;

        s1.setRno(55);  // iven private rno can be accessible by geter-seter's.
        System.out.println(s1.getRno());

        //fun(s1);
    }
}
