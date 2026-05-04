package cap_do_1;

public class Bai_tap_4 {
    public static void main(String[] args) {
        System.out.println(countWords("Xin chào các bạn"));
    }

    public static int countWords(String str) {
        if (str.trim().isEmpty()) return 0;
        return str.trim().split("\\s+").length;
    }
}