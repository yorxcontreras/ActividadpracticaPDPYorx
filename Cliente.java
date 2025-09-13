public class Cliente {
    private String clienteId;
    private String nome;

    public Cliente(String clienteId, String nome) {
        this.clienteId = clienteId;
        this.nome = nome;
    }

    public void criarConta(double saldoInicial) {
        
        AccountManager.getInstance().criarConta(this.clienteId, saldoInicial);
    }

    public void depositar(double valor) {
        AccountManager.getInstance().depositar(this.clienteId, valor);
    }

    public void sacar(double valor) {
        AccountManager.getInstance().sacar(this.clienteId, valor);
    }

    public void verSaldo() {
        AccountManager.getInstance().verSaldo(this.clienteId);
    }
}