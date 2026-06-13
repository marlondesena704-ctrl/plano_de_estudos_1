import java.util.Scanner;

public class exer4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome do produto comprado: ");
        String nome = sc.nextLine();

        System.out.println("Informe a quantidade comprada: ");
        int quantidade = sc.nextInt();

        System.out.println("Informe o valor do produto: ");
        double valor = sc.nextDouble();

        double total = valor * quantidade;

        System.out.println(new String(new char[25]).replace("\0", "\n"));

        System.out.println("Produto: " + nome.toUpperCase());
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total: R$" + total);

    }
}
