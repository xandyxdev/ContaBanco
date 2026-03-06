import java.util.Scanner;
public class ContaTerminal {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Por favor, informe seu nome.");
        String nomeCliente = input.nextLine();

        System.out.println("Por favor, informe o número da sua agencia.");
        String agencia = input.nextLine();

        System.out.println("Por favor, informe o número de usuário.");
        int numero = input.nextInt();

        System.out.println("Por favor, informe o saldo disponivel.");
        double saldo = input.nextDouble();

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo R$%.2f já está disponível para saque", nomeCliente, agencia, numero, saldo);

    }
}
