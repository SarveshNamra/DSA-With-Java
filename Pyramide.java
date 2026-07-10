public class Pyramide {
    public static void main(String[] args) {

        for(int i=0; i<8; i++){
            for(int j=8-i; j>0; j--){
                System.out.print(" ");
            }

            for(int j=i; j>=0; j--){
                System.out.print(" "+(int)Math.pow(2,j));
            }
            for(int j=1; j<=i; j++){
                System.out.print(" "+(int)Math.pow(2,j));
            }
            System.out.println();
        }
    }
}

/*
 *                    1
 *                  2 1 2
 *                4 2 1 2 4
 *              8 4 2 1 2 4 8
 *           16 8 4 2 1 2 4 8 16
 *        32 16 8 4 2 1 2 4 8 16 32
 *     64 32 16 8 4 2 1 2 4 8 16 32 64
 * 128 64 32 16 8 4 2 1 2 4 8 16 32 64 128
 *
 * */