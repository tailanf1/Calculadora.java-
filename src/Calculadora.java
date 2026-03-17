import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String resposta;

        do {
            double num1, num2, result;

            System.out.println("Digite o primeiro número:");
            num1 = input.nextDouble();

            System.out.println("Digite a operação (+, -, *, /):");
            char operacao = input.next().charAt(0);

            System.out.println("Digite o segundo número:");
            num2 = input.nextDouble();

            switch (operacao) {
                case '+':
                    result = num1 + num2;
                    System.out.println("Resultado: " + result);
                    break;
                case '-':
                    result = num1 - num2;
                    System.out.println("Resultado: " + result);
                    break;
                case '*':
                    result = num1 * num2;
                    System.out.println("Resultado: " + result);
                    break;
                case '/':
                    if (num2 != 0) {
                        result = num1 / num2;
                        System.out.println("Resultado: " + result);
                    } else {
                        System.out.println("Erro: divisão por zero.");
                    }
                    break;
                default:
                    System.out.println("Operação inválida.");
            }

            System.out.println("Deseja continuar? (s/n):");
            resposta = input.next();

        } while (resposta.equalsIgnoreCase("s"));

        input.close();
    }
}