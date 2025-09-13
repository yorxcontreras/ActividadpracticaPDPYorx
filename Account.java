public class Account {
    private String contaId;
    private double saldo;

    public Account(String contaId, double saldoInicial) {
        this.contaId = contaId;
        this.saldo = saldoInicial;
    }

    public String getContaId() {
        return contaId;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Deposito de R$" + valor + " na conta " + this.contaId + " realizado com sucesso.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de R$" + valor + " na conta " + this.contaId + " realizado com sucesso.");
            return true;
        } else {
            System.out.println("Saldo insuficiente ou valor invalido na conta " + this.contaId + ". Saque de R$" + valor + " negado.");
            return false;
        }
    }
}