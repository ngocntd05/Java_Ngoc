package Cap_do_1;

public class Bai_tap_3 {
    public static void main(String[] args) {
        System.out.println(sumEven(10));
    }

    public static int sumEven(int n) {
        int sum = 0;
        for (int i = 0; i <= n; i++) {
            if (i % 2 == 0) sum += i;
        }
        return sum;
    }
}