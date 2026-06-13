import java.util.Scanner;

public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome do funcionário: ");
        String nome = sc.nextLine();

        System.out.println("Informe a quantidade de horas trabalhadas mensal: ");
        double horasTrabalhadas = sc.nextDouble();

        System.out.println("Informe o valor da hora trabalhada: ");
        double valorHora = sc.nextDouble();

        double salario = horasTrabalhadas * valorHora;

        System.out.println(new String(new char[50]).replace("\0", "\n"));


        System.out.println("Nome do funcionário: " + nome.toUpperCase());
        System.out.println("Horas mensais trabalhadas: " + horasTrabalhadas);
        System.out.println("Salário: R$" + salario);
    }
}
