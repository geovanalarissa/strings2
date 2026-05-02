public class ex10 {
    public static void main(String[] args) {
        String str = "Pedido123Valor456";

        System.out.println(str.replaceAll("\\D+", " "));
    }
}

