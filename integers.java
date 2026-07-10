public class integers {
    public static boolean main(String[] args) {
        int x = 1234;

        //boolean flag = true;
        int a;
        int i = 1;
        int reversed = 0;
        while (x != 0) {
            a = x % 10;
            reversed = reversed * 10 + a;
            x = x / 10;
        }
        if (reversed == x) return true;
        return false;
    }
}
