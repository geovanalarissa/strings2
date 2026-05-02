public class ex8 {
    public static void main(String[] args) {
        String str = "J@va!123";

        System.out.println(str.replaceAll("[^a-zA-Z0-9]", ""));
    }
}

