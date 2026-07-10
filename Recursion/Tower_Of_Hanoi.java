package Recursion;

public class Tower_Of_Hanoi {
    public static void main(String[] args) {
        hanoi(4, 'A', 'B', 'C');
    }

    private static void hanoi(int n, char src, char helper, char dest) {
        if (n == 0) return;
        // Move n - 1 disk's from A to B via C
        hanoi(n - 1, src, dest, helper);
        System.out.println(src+ " -> " + dest);
        // Move n - 1 disk's from B to C via A
        hanoi(n - 1, helper, src, dest);
    }
}
