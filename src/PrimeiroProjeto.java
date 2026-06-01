

import java.util.Scanner;

public class PrimeiroProjeto {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Bem-vindo ao programa!");

        System.out.print("Digite seu nome completo: ");
        String nomeCompleto = entrada.nextLine();

        System.out.print("Digite seu CPF: ");
        String cpf = entrada.nextLine();

        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();

        System.out.print("Digite seu peso: ");
        double peso = entrada.nextDouble();

        System.out.print("Digite sua altura: ");
        double altura = entrada.nextDouble();
        entrada.nextLine();

        System.out.print("Digite seu estado civil: ");
        String estadoCivil = entrada.nextLine();

        System.out.println();
        System.out.println("Dados informados:");
        System.out.println("Nome completo: " + nomeCompleto);
        System.out.println("CPF: " + cpf);
        System.out.println("Idade: " + idade);
        System.out.println("Peso: " + peso);
        System.out.println("Altura: " + altura);
        System.out.println("Estado civil: " + estadoCivil);

        entrada.close();
    }
}
