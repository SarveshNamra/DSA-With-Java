package OOP.StaticKeyword;

public class Stud {
    public String name;     // Attributes of Student class
    private int rno;
    double precentage;

    // Static keyword
    int noOfStudents;
    static int numberOfStudents;
    private static int stdnumber;
    //Static ka dabba banjata hai class key create hote he. Anlike other blueprints like noOfStudents, name,rno,etc
    // where you need to make its obj 1st the only it is accessible.

    public Stud(){

    }
    public Stud(String name,int rno,double percentage){
        this.name = name;
        this.rno = rno;
        this.precentage = percentage;
        noOfStudents++; // non-static and it is class dependent.
        numberOfStudents++;  // this is object dependent not the class dependent.
        stdnumber++;
    }

    public static int getStdnumber(){
        return stdnumber;
    }

    public int getRno(){
        return rno;
    }

    public void setRno(int roll){
        rno = roll;
    }
}
