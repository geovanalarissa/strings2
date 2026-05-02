public class ex4 {
    public static void main(String[] args) {
        String str = "Java,Python,C++";

        String[] langs = str.split(",");

        for (String s : langs) {
            System.out.println(s);
        }
    }
}

