package Arrays;

import java.util.Scanner;

public class basics {
    public static void main(String[] args) {
        int[] arr;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of array to be printed : ");
        int x = sc.nextInt();
        arr = new int[x];   // Assings size given by user
        for(int i=0; i<x; i++){
            System.out.println("For index "+i+" enter element : ");
            int y = sc.nextInt();
            arr[i] = y;
        }
        for (int j=0; j<arr.length ;j++){
            System.out.print(arr[j]+" ");
        }
        System.out.println();

        System.out.println("Adding the elements of an array");
        int sum = 0;
        for(int j = 0; j<arr.length; j++){
            sum += arr[j];
        }
        System.out.println(sum);

        System.out.println("To Search number in array given by user");
        int a = sc.nextInt();
//        boolean flag = false;
//        for(int i=0; i<arr.length; i++){
//            if(a == arr[i]) {
//                flag = true;
//                break;
//            }
//        }
//        if (flag == true) System.out.println("Found");
//        else {
//            System.out.println("Not found");
//        }

        for (int i=0; i<arr.length; i++){
            if(arr[i] == a){
                System.out.println("Found");
                break;
            }
        }

        System.out.println("To print last matchig index");
        int index = -1;
        for (int i=0; i<arr.length; i++){
            if(arr[i] == a){
                index = i;
            }
        }
        System.out.println(index);
    }
}
