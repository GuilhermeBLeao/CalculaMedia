import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class media {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        double nota1 = 5.50, nota2 = 8.00, media;

        media = (nota1 + nota2) / 2;
        
        System.out.println("A nota1 é = " + nota1);
        System.out.println("A nota2 é = " + nota2);
        System.out.println("A média é = " + media);
    }
}