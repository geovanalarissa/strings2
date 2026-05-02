public class ex11 {
    public static void main(String[] args) {
        String str = "linguagem de programação java";

        String[] words = str.split(" ");
        String result = "";

        for (String w : words) {
            result += w.substring(0, 1).toUpperCase()
                    + w.substring(1)
                    + " ";
        }

        System.out.println(result);
    }
}

