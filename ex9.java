public class ex9 {
    public static void main(String[] args) {
        String cpf = "123.456.789-00";

        System.out.println(cpf.matches("\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}"));
    }
}

