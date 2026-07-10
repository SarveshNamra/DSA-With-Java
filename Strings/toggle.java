package Strings;

public class toggle {
    public static void main(String[] args) {

//        ---- This is for StringBuilder Toggle ----

//        Scanner sc = new Scanner(System.in);
//        StringBuilder sb = new StringBuilder(sc.nextLine());
//        System.out.println(sb);
//
//        for(int i=0; i<sb.length(); i++){
//            char ch = sb.charAt(i);
//
//            if(ch==' ') continue;
//
//            int asci_value = (int)ch;
//
////            --- Proceed only if it's a letter (A-Z or a-z) ---
//            if((asci_value >= 65 && asci_value <= 90) || (asci_value >= 97 && asci_value <= 122)){
//                if(asci_value >= 65 && asci_value <= 90){
//                    asci_value += 32;
//                    char dh = (char)asci_value;
//                    sb.setCharAt(i,dh);
//                }
//                else{
//                    asci_value -= 32;
//                    char dh = (char)asci_value;
//                    sb.setCharAt(i,dh);
//                }
//            }
////            --- Skip non-alphabet characters ---
//            else{
//                continue;
//            }
//
//        }
//        System.out.println(sb);


//                ---- This is for String Toggle ----

        String str = "PHysiCs";
        System.out.println(str);

        for(int i=0; i<str.length(); i++){
            boolean flag = true;  // true -> capital
            char ch = str.charAt(i);
            if(ch == ' ') continue;
            int asci_value = (int)ch;
            if(asci_value >= 97) flag = false;  // false -> small
            if(flag == true){
                asci_value += 32;
                char dh = (char)asci_value;
                str = str.substring(0,i) + dh + str.substring(i+1);
            }
            else{
                asci_value -= 32;
                char dh = (char)asci_value;
                str = str.substring(0,i) + dh + str.substring(i+1);
            }
        }
        System.out.println(str);
    }

}



