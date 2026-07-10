public class recorsion {
    public static void recor(int n){   // as it is static we can call fun directly without declare obj.
        if(n==0){
            return;
        }
        else{
            System.out.println("Hello");
            recor(n-1);
        }
    }

    public static void printNumbers(int n){
        if(n==0){
            return;
        }
        else{
            printNumbers(n-1);
            System.out.println(n);
            /*printNumbers(5)
                -> printNumbers(4)
                  -> printNumbers(3)
                    -> printNumbers(2)
                      -> printNumbers(1)
                        -> printNumbers(0)

            Why Ascending?
            Because the System.out.println(n); happens after the recursive call.
            That means the function goes all the way down (to 0),
            then prints the numbers on its way back up. This is known as post-order behavior in recursion.
            */
        }
    }

    public static void main(String[] args) {
        //recor(4);
        printNumbers(5);
    }
}
