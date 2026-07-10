package OOP.StaticKeyword;

public class static_keyword {
    public static void chande(Stud s){
        s.name = "Yoo";
    }

    public static void main(String[] args) {
        // 1)
        Stud sc1 = new Stud();
        sc1.name = "San";
        System.out.println(sc1.name);

        // 2)
        Stud sc2 = new Stud("Raghav",76,92.8);
        System.out.println("This is non-static one : " + sc2.noOfStudents);
        System.out.println("This is static Keyword : " + sc2.numberOfStudents);
        Stud sc3 = new Stud("Rahul", 67, 98.3);
        System.out.println("This is non-static one : " + sc3.noOfStudents);
        System.out.println("This is static Keyword : " + sc3.numberOfStudents);
        System.out.println(sc3.numberOfStudents);
        System.out.println(sc3.numberOfStudents);

        // 3)
        // Modefied like this
        Stud.numberOfStudents = 100; // Can be called directly by class
        Stud sc4 = new Stud();
        System.out.println(sc3.numberOfStudents);
        System.out.println(sc4.numberOfStudents);

        //4)
        // To avoid above problem of not letting anyone alow use of static keyword the make it private the use geter-seter to access.
        Stud sc5 = new Stud();
        //System.out.println(Stud.stdnumber);  // I cant access stdnumber unless geter is also static
        System.out.println(Stud.getStdnumber());
        // This concludes that is we made function static then we can access it by using className.fun geter-seter
        System.out.println(sc5.getStdnumber());
    }
}
