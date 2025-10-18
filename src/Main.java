public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Filipe Durand", "123.456.789-00");

        ContaCorrente cc = new ContaCorrente("0001", 12345, 1000.0);
        ContaPoupanca cp = new ContaPoupanca("0001", 54321, 500.0);

        cliente1.adicionarConta(cc);
        cliente1.adicionarConta(cp);

        cc.depositar(500);
        cp.sacar(100);
        cc.transferir(cp, 200);

        cliente1.listarContas();

        CalculadorDeImpostos calc = new CalculadorDeImpostos();
        calc.calcular(cc);
    }
}
