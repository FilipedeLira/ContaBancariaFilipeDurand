public class ContaPoupanca extends Conta {

    public ContaPoupanca(String agencia, int numero, double saldo) {
        super(agencia, numero, saldo);
    }

    @Override
    public void sacar(double valor) {
        if (valor <= getSaldo()) {
            diminuirSaldo(valor);
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }
}
