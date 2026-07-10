package Cognizant_PYQ;

public class coding_que_2 {
    public static void finalPrice(int num, int[] p, int[] available){
        for (int i = 0; i < num; i++) {
            if (available[i] == 1){
                for (int j = 0; j < num; j++) {
                    p[j] = p[j] * 2;
                }
            }
            if (available[i] != 1){
                break;
            }
        }

        for (int i = 0; i < num; i++) {
            if (i == num-1) {
                System.out.print(p[i]);
                break;
            }
            System.out.print( p[i] + " , " );
        }
    }

    public static void main(String[] args) {
        int numOfCar = 5;
        int[] prices = {1,2,3,4,5};
        int[] isStationAvailable = {1,1,0,1,1};

        finalPrice(numOfCar, prices, isStationAvailable);
    }
}
