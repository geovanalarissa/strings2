public class ex6 {
    public static void main(String[] args) {
        String str = "banana";

        int count = str.length() - str.replace("a", "").length();

        System.out.println(count);
    }
}

