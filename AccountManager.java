import java.util.HashMap;
import java.util.Map;

public class AccountManager {
    
    private static AccountManager instancia;
    
    private Map<String, Account> contas;

    private AccountManager() {
        this.contas = new HashMap<>();
        System.out.println("AccountManager foi instanciado!");
    }

    public static AccountManager getInstance() {
        if (instancia == null) {
            instancia = new AccountManager();
        }
        return instancia;
    }

    public void criarConta(String contaId, double saldoInicial) {
        if (!contas.containsKey(contaId)) {
            contas.put(contaId, new Account(contaId, saldoInicial));
            System.out.println("Conta " + contaId + " criada com saldo inicial de R$" + saldoInicial + ".");
        } else {
            System.out.println("Conta " + contaId + " ja existe.");
        }
    }

    public void depositar(String contaId, double valor) {
        Account conta = contas.get(contaId);
        if (conta != null) {
            conta.depositar(valor);
        } else {
            System.out.println("Conta " + contaId + " nao encontrada.");
        }
    }

    public void sacar(String contaId, double valor) {
        Account conta = contas.get(contaId);
        if (conta != null) {
            conta.sacar(valor);
        } else {
            System.out.println("Conta " + contaId + " nao encontrada.");
        }
    }

    public void verSaldo(String contaId) {
        Account conta = contas.get(contaId);
        if (conta != null) {
            System.out.println("Saldo da conta " + contaId + ": R$" + conta.getSaldo());
        } else {
            System.out.println("Conta " + contaId + " nao encontrada.");
        }
    }

    public void listarContasAtivas() {
        System.out.println("\n--- Contas Ativas ---");
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta ativa.");
        } else {
            for (Map.Entry<String, Account> entry : contas.entrySet()) {
                System.out.println("ID: " + entry.getKey() + ", Saldo: R$" + entry.getValue().getSaldo());
            }
        }
        System.out.println("---------------------\n");
    }
}