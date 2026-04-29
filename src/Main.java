import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Nome do titular: ");
        String titular = sc.nextLine();

        System.out.println("Depósito inicial: ");
        System.out.print("R$"); double depositoInicial = sc.nextDouble();

        ContaBanco conta = new ContaBanco(titular, depositoInicial);

        int opcao = -1;

        while (opcao != 6) {
            System.out.println("|=====================================|");
            System.out.println("|=================MENU================|");
            System.out.println("|=====================================|");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Consultar cheque especial");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sacar");
            System.out.println("5 - Pagar um boleto");
            System.out.println("6 - Sair");
            System.out.println("|=====================================|");
            System.out.println("Escolha uma opção: ");

            opcao = sc.nextInt();

            switch (opcao){
                case 1 -> conta.consultarSaldo();
                case 2 -> conta.consultarChequeEspecial();
                case 3 -> {
                    System.out.println("Valor a depositar: R$");
                    double valorDep = sc.nextDouble();
                    conta.depositar(valorDep);
                }
                case 4 -> {
                    System.out.println("Valor a sacar: R$");
                    double valorSac = sc.nextDouble();
                    conta.sacar(valorSac);
                }
                case 5 -> {
                    System.out.println("Valor do boleto: R$");
                    double valorBol = sc.nextDouble();
                    conta.pagarBoleto(valorBol);
                }
                case 6 -> {
                    System.out.println("Obrigado por usar o Banco Bruh");
                    break;
                }
                default -> System.out.println("Opção inválida");
            }
        }
    }
}
