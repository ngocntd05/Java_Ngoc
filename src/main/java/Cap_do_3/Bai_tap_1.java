package cap_do_3;

public class Bai_tap_1 {
    public static void main(String[] args) {
        int[] arr = {2,7,11,15};
        int target = 9;

        int[] result = twoSum(arr, target);
        System.out.println(result[0] + ", " + result[1]);
    }

    public static int[] twoSum(int[] arr, int target) {
        int l = 0, r = arr.length - 1;

        while (l < r) {
            int sum = arr[l] + arr[r];
            if (sum == target) return new int[]{l+1, r+1};
            else if (sum < target) l++;
            else r--;
        }
        return new int[]{-1, -1};
    }
}