import java.util.Scanner;

public class exer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double media = 0;

        System.out.println("Digite o nome do aluno: ");
        String nome = sc.nextLine();

        for (int i = 1; i <=3; i++) {

            System.out.println("Informe a " + i + "° nota do aluno: ");
            double nota = sc.nextDouble();
            media += nota;


        }
        System.out.println(new String(new char[50]).replace("\0", "\n"));
        media = media / 3;
        System.out.println("Aluno: " + nome.toUpperCase());
        System.out.println("Média: " + media);
    }
}
