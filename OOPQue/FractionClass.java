package OOPQue;

public class FractionClass {

    public static int gcd(int numerator, int denomator){
        int min = Math.min(numerator, denomator);
        int temp = 0;
//        for(int i=1; i<=min;i++){
//            if(numerator%i == 0 && denomator%i == 0) {temp = i;}
//        }
//        return temp;

        //| Aspect            | Version 1                          | Version 2                             |
        //| ----------------- | ---------------------------------- | ------------------------------------- |
        //| Direction of Loop | Ascending (1 → min)                | Descending (min → 1)                  |
        //| Performance       | Less efficient (checks all values) | More efficient (exits early on match) |
        //| Return Logic      | Returns last match after loop      | Returns first match and exits early   |
        //| Output            | Same final result (correct GCD)    | Same (but faster in most cases)       |

        for(int i=min; i>=1; i--){
            if(numerator%i == 0 && denomator%i == 0) return i;
        }
        return min;
    }

    public static class Fraction {  // New Public Class Created
        int denomator;
        int numerator;

        public Fraction() {      //Default constructor

        }

        public Fraction(int numerator, int denomator) {      // Parametrised constructor
            this.denomator = denomator;
            this.numerator = numerator;
            simplify();    // When the constructor runs the simplify fun gets run.
        }

        public void simplify() {
            int hcf = gcd(numerator, denomator);
            System.out.println("The hcf is : " + hcf);
            numerator /= hcf;
            denomator /= hcf;
        }

        public Fraction add2(Fraction n1, Fraction n2) {    // As we have stored add() fun in Fraction so the type will be Fraction
            if (n1.denomator == n2.denomator) {
                int numerator = n1.numerator + n2.numerator;
                int denomator = n1.denomator;
                n1.numerator = numerator;
                n1.denomator = denomator;
            }
            int numerator = n1.numerator * n2.denomator + n2.numerator * n1.denomator;
            int denomator = n1.denomator * n2.denomator;
            n1.numerator = numerator;
            n1.denomator = denomator;

            return n1;
        }
    }

    public static Fraction add(Fraction n1, Fraction n2){    // As we have stored add() fun in Fraction so the type will be Fraction
        if(n1.denomator == n2.denomator){
            int numerator = n1.numerator + n2.numerator;
            int denomator = n1.denomator;
            Fraction fs3 = new Fraction(numerator, denomator);
            return fs3;
        }
        int numerator = n1.numerator* n2.denomator + n2.numerator*n1.denomator;
        int denomator = n1.denomator * n2.denomator;
        Fraction fs3 = new Fraction(numerator, denomator);
        return fs3;
    }

    public static void main(String[] args) {
        Fraction fs1 = new Fraction(16,24);
//        System.out.println(fs1.numerator+"/"+ fs1.denomator);
        //  fs1.simplify();
        System.out.println(fs1.numerator+"/"+ fs1.denomator);

        Fraction fs2 = new Fraction(2, 7);
        System.out.println(fs2.numerator+"/"+ fs2.denomator);

        Fraction fs3 = add(fs1, fs2);
        System.out.println(fs3.numerator+"/"+ fs3.denomator);

        // The addition must be printed in existing Fraction. Don't create new Fraction.
        fs1.add2(fs1,fs2);
        System.out.println(fs1.numerator+"/"+ fs1.denomator);
    }
}
