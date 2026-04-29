public class ContaBanco{

    private String titular;
    private double saldo;
    private double limiteChequeEspecial;
    private double chequeEspecialUsado;

    public ContaBanco(String titular, double depositoInicial) {
        this.titular = titular;
        this.saldo = depositoInicial;
        this.chequeEspecialUsado = 0;

        if (depositoInicial <= 500) {
            this.limiteChequeEspecial = 50;
        } else {
            this.limiteChequeEspecial = depositoInicial * 0.5f;
        }

        System.out.printf("%n == Conta criada para %s == %n", titular);
        System.out.printf("Depósito inicial: R$ %.2f%n", saldo);
        System.out.printf("Cheque especial R$ %.2f%n", limiteChequeEspecial);
    }

    // Operações

    private double limiteDisponivel() {
        return saldo + (limiteChequeEspecial - chequeEspecialUsado);
    }

    public void consultarSaldo() {
        System.out.printf("Titular: %s%n", titular);
        System.out.printf("Saldo em conta: R$ %.2f%n", saldo);
        System.out.printf("Limite disponível: R$ %.2f%n%n", limiteDisponivel());
    }

    public void consultarChequeEspecial() {
        System.out.printf("Limite total: R$ %.2f%n", limiteChequeEspecial);
        System.out.printf("Valor usado: R$ %.2f%n", chequeEspecialUsado);
        System.out.printf("Limite restante: R$ %.2f%n%n", limiteChequeEspecial - chequeEspecialUsado);
    }

    public void depositar(double valorDeposito) {
        if (valorDeposito <= 0) {
            System.out.println(" == Valor de depósito inválido == ");
            return;
        }

        if (chequeEspecialUsado > 0) {
            double taxa = chequeEspecialUsado * 0.2;
            double totalDivida = chequeEspecialUsado + taxa;

            System.out.printf("Você possui R$ %.2f de cheque especial usado.%n", chequeEspecialUsado);
            System.out.printf("Taxa de 20%: R$ %.2f -> Total a quitar: R$ %.2f%n", taxa, totalDivida);

            if (valorDeposito >= totalDivida) {
                valorDeposito -= totalDivida;
                chequeEspecialUsado = 0;
                System.out.printf("Dívida quitada! Saldo restante do depósito: R$ %.2f%n", valorDeposito);
            } else {
                chequeEspecialUsado = totalDivida - valorDeposito;
                System.out.printf("Depósito parcial! Ainda restam R$ %.2f de dívida.%n", chequeEspecialUsado);
                valorDeposito = 0;
            }
        }
        saldo += valorDeposito;
        System.out.printf("Depósito de R$ %.2f realizado. Novo saldo: R$ %.2f%n", valorDeposito, saldo);

    }

    public void sacar(double valorSaque) {
        if (valorSaque <= 0) {
            System.out.println("Valor de saque inválido");
            return;
        }

        if (valorSaque > limiteDisponivel()) {
            System.out.printf("Saldo insuficiente! Limite disponível: R$ %.2f%n", limiteDisponivel());
            return;
        }

        if (valorSaque <= saldo) {
            saldo -= valorSaque;
        } else {
            double usandoCheque = valorSaque - saldo;
            chequeEspecialUsado += usandoCheque;
            saldo = 0;
            System.out.printf("R$ %.2f cobertos pelo cheque especial.%n", usandoCheque);
        }

        System.out.printf("Saque de R$ %.2f realizado. Novo saldo: R$ %.2f%n", valorSaque, saldo);
    }

    public void pagarBoleto(double valorBoleto){
        System.out.printf("Pagando o boleto no valor de: R$ %.2f%n", valorBoleto);
        sacar(valorBoleto);
    }

}
