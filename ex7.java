public class ex7 {
    public static void main(String[] args) {
        String str = "radar";

        String rev = new StringBuilder(str).reverse().toString();

        System.out.println(str.equals(rev));
    }
}

