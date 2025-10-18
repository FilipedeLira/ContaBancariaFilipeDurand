import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String nome;
    private String cpf;
    private List<Conta> contas;

    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
        this.contas = new ArrayList<>();
    }

    public void adicionarConta(Conta conta) {
        contas.add(conta);
    }

    public void listarContas() {
        System.out.println("Contas de " + nome + ":");
        for (Conta c : contas) {
            System.out.println("Agência: " + c.getAgencia() + " | Número: " + c.getNumero() + " | Saldo: R$" + c.getSaldo());
        }
    }
}
