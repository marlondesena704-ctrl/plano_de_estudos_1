import java.util.Scanner;

public class exer5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe a base do retângulo: ");
        double base = sc.nextDouble();

        System.out.println("Informe a altura do retângulo: ");
        double altura = sc.nextDouble();

        double area = base * altura;

        System.out.println("Área do retângulo: " + area + "cm²");
    }
}
