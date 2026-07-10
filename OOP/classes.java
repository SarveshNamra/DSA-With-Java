package OOP;

import java.util.Arrays;

public class classes {

    public static void fun(Student s){
        System.out.println(s.name);
    }

    // Creating a new data type.
    public static class Student{
        String name;
        int rno;
        double percent;
    }

    public static void num(int i){
        i = 7;    // this i = 7 context was limited to this function only.
        return;
    }

    public static void str_arr(int[] in){
        in[0] = 1;
    }

    public static void main(String[] args) {

        //| Type      | Passed as                     | Modifications affect original? | Why?                             |
        //| --------- | ----------------------------- | ------------------------------ | -------------------------------- |
        //| `int`     | Value (copy)                  | ❌ No                           | Changes are made to a local copy |
        //| `Student` | Reference (copy of reference) | ✅ Yes                          | Reference points to same object  |
        //| `int[]`   | Reference (copy of reference) | ✅ Yes                          | Reference points to same array   |


        Student s1 = new Student();  // we have created obj named s1 of Student class by using new keyword.
        //   When you do new Student(...), you're creating a new object in memory.
        s1.name = "San";
        s1.rno = 12;
        s1.percent = 92.5;

        fun(s1);     /* s1 is a reference to a Student object.
                     When passed to fun(Student s), the reference is copied, but both s and s1 point to the same object.
                     If you had changed s.name inside fun, it would change s1.name as well,
                     since both refer to the same object in memory. */

        int i = 2;
        System.out.println(i);

        num(i);    /* i is a primitive int, and Java passes a copy of its value (2) to the method.
                    Inside num(int i), you do i = 7; — but this only changes the local copy, not the original i in main. */
        System.out.println(i);

        int[] in = {4,5,6};
        System.out.println(Arrays.toString(in));

        str_arr(in);    /* Arrays in Java are objects, and in is a reference to the array.
                         When passed to str_arr(int[] in), the reference is copied, just like with Student. */
        System.out.println(Arrays.toString(in));

    }
}
