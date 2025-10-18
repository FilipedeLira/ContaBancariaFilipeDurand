public class ContaCorrente extends Conta implements Tributavel {

    public ContaCorrente(String agencia, int numero, double saldo) {
        super(agencia, numero, saldo);
    }

    @Override
    public void sacar(double valor) {
        double taxa = 0.50;
        if (valor + taxa <= getSaldo()) {
            diminuirSaldo(valor + taxa);
            System.out.println("Saque de R$" + valor + " com taxa de R$0,50 realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente para saque.");
        }
    }

    @Override
    public double getValorImposto() {
        return getSaldo() * 0.01; // 1% do saldo
    }
}
