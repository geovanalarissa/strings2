public class ex17 {
    public static void main(String[] args) {
        String nome = "William Henry Gates III";

        String[] partes = nome.split(" ");

        for (String p : partes) {
            System.out.print(Character.toUpperCase(p.charAt(0)));
        }
    }
}

