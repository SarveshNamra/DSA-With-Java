package Strings;

public class string_bulider {
//    public static String swapingString(String input){
//        StringBuilder sb = new StringBuilder(input);
//
//
//        int left = 0;
//        int right = sb.length()-1;
//        while(left<right){
//            char temp = sb.charAt(left);
//            sb.setCharAt(left,sb.charAt(right));
//            sb.setCharAt(right,temp);
//
//            left++;
//            right--;
//        }
//
//        return sb.toString();
//    }

    public static void main(String[] args) {
        StringBuilder str = new StringBuilder("Hello");
//        System.out.println(str);
//        str.append(10);
//        System.out.println(str);
//        str.setCharAt(0,'m');
//        System.out.println(str);
//        str.insert(2,'y');    // in .insert() O(n) no. of operations
//        System.out.println(str);
//        str.deleteCharAt(0);
//        System.out.println(str);
        str.delete(1,3);
        System.out.println(str);

        //StringBuilder sb = new StringBuilder("physics");
//        System.out.println(sb);
//        sb.reverse();
//        System.out.println(sb);

//   ---- Reversing the String ----

//        String original = "Hello";
//        String reversed = swapingString(original);

  // ---- Using for loop for reversing the string ----

//        String reversed = "";
//        for(int i=original.length()-1; i>=0; i--){
//            reversed += original.charAt(i);
//        }

//        System.out.println(original);
//        System.out.println(reversed);
    }
}
