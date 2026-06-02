import java.util.Scanner;

public class exercicio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=======================================");
        System.out.println("    Olá, Professor! Seja Bem-vindo!     ");
        System.out.println("=======================================");
        System.out.println("Por favor, digite suas informações:");

        System.out.println("Nome completo:");
        String nome = scanner.nextLine();

        System.out.println("CPF:");
        String cpf = scanner.nextLine();

        System.out.println("Idade:");
        int idade = scanner.nextInt();

        System.out.println("Peso:");
        double peso = scanner.nextDouble();

        System.out.println("Altura:");
        double altura = scanner.nextDouble();

        scanner.nextLine();

        System.out.println("Estado Civil:");
        String estadoCivil = scanner.nextLine();

        scanner.close();

        System.out.println("Nome completo: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Altura: " + altura);
        System.out.println("Estado Civil: " + estadoCivil);

    }
}
