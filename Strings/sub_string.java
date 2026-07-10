package Strings;

public class sub_string {
    public static void main(String[] args){
//        String str = "abcde";
//        System.out.println(str.substring(0,2));
//        System.out.println(str.substring(2));

        String str = "abcd";
        System.out.println(str.hashCode());
//        for(int i=0; i<str.length(); i++){
//            for(int j=i+1; j<=str.length(); j++){
//                System.out.println(str.substring(i,j));
//            }
//        }
        System.out.println(str);
//        System.out.println(str.hashCode());
        System.out.println(System.identityHashCode(str));

        str = "ds";
        System.out.println(str);
//        System.out.println(str.hashCode());
        System.out.println(System.identityHashCode(str));
    }
}
