package cap_do_1;

public class Bai_tap_2 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 4, 5, 0, 2};
        System.out.println(findSecondMax(arr));
    }

    public static int findSecondMax(int[] arr) {
        if (arr.length < 2) return Integer.MIN_VALUE;

        int max = Integer.MIN_VALUE, second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > max) {
                second = max;
                max = num;
            } else if (num > second && num != max) {
                second = num;
            }
        }
        return second;
    }
}