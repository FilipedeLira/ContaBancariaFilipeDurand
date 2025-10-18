public class CalculadorDeImpostos {
    public void calcular(Tributavel t) {
        double valor = t.getValorImposto();
        System.out.println("Valor do imposto a ser pago: R$" + valor);
    }
}
