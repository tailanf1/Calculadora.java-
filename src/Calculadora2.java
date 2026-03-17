import java.util.Scanner;

public class Calculadora2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String resposta;

        do {
            double num1 = 0;
            double num2 = 0;
            double result;
            String op;

            System.out.println("Digite o primeiro numero:");
            while (!input.hasNextDouble()) {
                System.out.println("Entrada inválida. Por favor, digite um número:");
                input.next();
            }
            num1 = input.nextDouble();

            do {
                System.out.print("Digite a Operação(+, -, *, /): ");
                op = input.next().trim();
                if (op.length() != 1 || "+-*/".indexOf(op.charAt(0)) == -1) {
                    System.out.println("Operação inválida. Tente novamente.");
                }
            } while (op.length() != 1 || "+-*/".indexOf(op.charAt(0)) == -1);
            char operacao = op.charAt(0);


            System.out.println("Digite o segundo numero:");
            while (!input.hasNextDouble()) {
                System.out.println("Entrada inválida. Digite um número:");
                input.next();
            }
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
                        System.out.println("Erro: Divisão por zero não é possível.");
                    }
                    break;
                default:
                    System.out.println("Operação inválida.");
                    break;
            }

            System.out.print("Deseja realizar outra operação? (s/n): ");
            resposta = input.next().trim();

        } while (resposta.equalsIgnoreCase("s"));

        System.out.println("Obrigado por usar a calculadora!");
        input.close();
    }
}

