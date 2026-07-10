package OOP;

class Diff{
    String address;
    int pin;

    public Diff(String address, int pin){
        this.address = address;
        this.pin = pin;
    }
}
public class Constructor {
    String name;
    int phno;
    String email;

    public Constructor(){   // Default constructor
        name = "unknown";
        phno = 00000;
    }

    public Constructor(String name, int phno){    // parametrised constructor
        this.name = name;
        this.phno = phno;
    }

    public static void main(String[] args) {
        System.out.println("Default Constructor");
        Constructor cs1 = new Constructor();  // default constructor obj is made
        System.out.println(cs1.name);
        System.out.println(cs1.phno);

        System.out.println("\nParameterised Constructor");
        Constructor cs2 = new Constructor("San",12345);     // parametrised constructor obj is made
        System.out.println(cs2.name);
        System.out.println(cs2.phno);
        cs2.name = "Ban";
        cs2.email = "ban@gmail.com";

        // If done like this i.e. we try to use propeties of parametrised constructor like Diff
        /*Diff df = new Diff();  // without passing any arguments in parametrised constructor like done in Constructor(param_1, parame_2)
        df.address = "Pune";
        df.pin = 410001;
        System.out.println(df.address);
        System.out.println(df.pin);*/
    }
}
