public class ex5 {
    public static void main(String[] args) {
        String str = "  Java   é   legal  ";

        System.out.println(str.trim().replaceAll("\\s+", " "));
    }
}

