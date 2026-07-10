public class spiral_matrix {

//    public static int printSpiral(int arr[][]){
//        int startRow = 0;
//        int startColom = 0;
//        int endRow = arr.length-1;
//        int endColom = arr[0].length-1;
//        while(startColom <= endColom && startRow <= endRow){
////            Top
//            for(int i=startColom; i<=endColom; i++){
//                System.out.print(arr[startRow][i]);
//            }
////              Right
//            for(int j=startRow+1; j<=endRow; j++){
//                System.out.print(arr[j][endColom]);
//            }
////            Bottom
//            for(int k=endColom-1; k>=startColom; k--){
//                System.out.print(arr[endRow][k]);
//            }
////            Left
//            for(int l=endRow-1; l>=startRow; l--){
//                System.out.print(arr[l][startColom]);
//            }
//            startColom++;
//            endColom--;
//            startRow++;
//            endRow++;
//        }
//        return  1;

    public static int printSpiral(int arr[][]) {
        int startRow = 0;
        int startCol = 0;
        int endRow = arr.length - 1;
        int endCol = arr[0].length - 1;

        while (startCol <= endCol && startRow <= endRow) {
            // Top row
            for (int i = startCol; i <= endCol; i++) {
                System.out.print(arr[startRow][i] + " ");
            }


            // Right column
            for (int j = startRow + 1; j <= endRow; j++) {
                System.out.print(arr[j][endCol] + " ");
            }

            // Bottom row (only if still valid)
//            if (startRow < endRow) {
//                for (int k = endCol - 1; k >= startCol; k--) {
//                    System.out.print(arr[endRow][k] + " ");
//                }
//            }

            for(int j=endCol-1; j>=startCol; j--){
                if(startRow==endRow){
                    break;
                }
                System.out.print(arr[endRow][j]+" ");
            }

            // Left column (only if still valid)
//            if (startCol < endCol) {
//                for (int l = endRow - 1; l > startRow; l--) {
//                    System.out.print(arr[l][startCol] + " ");
//                }
//            }
            for(int i=endRow-1; i>=startRow+1; i--){
                if(startCol==endCol){
                    break;
                }
                System.out.print(arr[i][startCol]+" ");
            }

            startCol++;
            endCol--;
            startRow++;
            endRow--;
        }
        return 1;
    }


    public static void main(String[] args) {
        int arr[][] = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}
        };
        System.out.println(printSpiral(arr));
    }
}
