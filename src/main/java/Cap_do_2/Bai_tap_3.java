package cap_do_2;

public class Bai_tap_3 {
    public static void main(String[] args) {
        System.out.println(removeDuplicate("programming"));
    }

    public static String removeDuplicate(String str) {
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (result.indexOf(c) == -1) {
                result += c;
            }
        }
        return result;
    }
}