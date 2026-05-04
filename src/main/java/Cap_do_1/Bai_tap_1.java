package Cap_do_1;

public class Bai_tap_1 {
    public static void main(String[] args) {
        System.out.println(removeVowels("hello"));
    }

    public static String removeVowels(String str) {
        String result = "";
        for (char c : str.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) == -1) {
                result += c;
            }
        }
        return result;
    }
}