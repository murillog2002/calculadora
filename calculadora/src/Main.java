import operacoes.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("CALCULADORA");
        System.out.println("Digite uma opção de operação de calculo:");
        System.out.println("1- Soma");
        System.out.println("2- Subtração");
        System.out.println("3- Divisão");
        System.out.println("4- Multipicação");

        int opcao = scanner.nextInt();

        System.out.println("Digite um número: ");
        double a = scanner.nextDouble();
        System.out.println("Digite outro número: ");
        double b = scanner.nextDouble();
        double resultado = 0;

        switch (opcao) {
            case 1:
                Soma soma = new Soma();
                resultado = soma.calcular(a, b);
                break;

            case 2:
                Subtracao subtracao = new Subtracao();
                resultado = subtracao.calcular(a, b);
                break;

            case 3:
                Divisao divisao = new Divisao();
                resultado = divisao.calcular(a, b);
                break;

            case 4:
                Multiplicacao multiplicacao = new Multiplicacao();
                resultado = multiplicacao.calcular(a, b);
                break;

            default:
                System.out.println("Opção inválida!");
                break;
        }
        System.out.println("O resultado da sua operação é: " + resultado);
        scanner.close();
    }
}