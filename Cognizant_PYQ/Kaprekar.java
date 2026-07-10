    package Cognizant_PYQ;

    import java.util.Scanner;

    public class Kaprekar {
        public static void fun(int p,int q){
            boolean flag = false;

            for(int i=p; i <= q; i++){
                long sq = (long) i*i;
                String st = Long.toString(sq);
                int mid = st.length() / 2;
                int d = Integer.toString(i).length();

                String left;
                if(st.length() > d){
                    left = st.substring(0,st.length()-d);
                }
                else {
                    left = "0";
                }

                String right;
                if (st.length() > d){
                    right = st.substring(st.length()-d);
                }
                else {
                    right = st;
                }

                int l = Integer.parseInt(left);
                int r = Integer.parseInt(right);

                int sum = l + r;

                if( sum == i ) {
                    System.out.print(i + " ");
                    flag = true;
                }
            }

            if(flag == false) System.out.println("INVALID RANGE");
        }

        public static void main(String[] args) {
            Scanner sc1 = new Scanner(System.in);
            int p = sc1.nextInt();

            Scanner sc2 = new Scanner(System.in);
            int q = sc2.nextInt();

            fun(p,q);
        }
    }
