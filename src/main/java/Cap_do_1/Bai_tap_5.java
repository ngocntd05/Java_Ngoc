package cap_do_1;

public class Bai_tap_5 {
    public static void main(String[] args) {
        System.out.println(getFirstLetters("Xin chào các bạn"));
    }

    public static String getFirstLetters(String str) {
        String[] words = str.trim().split("\\s+");
        String result = "";
        for (String w : words) {
            result += w.charAt(0) + " ";
        }
        return result.trim();
    }
}