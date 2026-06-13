import java.util.Scanner;

public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a temperatura em graus Celsius: ");
        double temperatura = sc.nextDouble();

        double fahrenheit = (temperatura * 9/5) + 32;

        System.out.println(new String(new char[25]).replace("\0", "\n"));

        System.out.println("=====TEMPERATURA=======");
        System.out.println("Celsius: " + temperatura);
        System.out.println("Fahrenheit: " + fahrenheit);

    }
}
