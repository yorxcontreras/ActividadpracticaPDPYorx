public class SistemaBancarioTeste {
    public static void main(String[] args) {
        
        AccountManager manager1 = AccountManager.getInstance();
        System.out.println("ID do primeiro gerenciador: " + System.identityHashCode(manager1));

        AccountManager manager2 = AccountManager.getInstance();
        System.out.println("ID do segundo gerenciador: " + System.identityHashCode(manager2));

        System.out.println("Os gerenciadores sao o mesmo objeto? " + (manager1 == manager2));
        System.out.println("\n--- Operacoes de Clientes ---\n");
        
        Cliente joao = new Cliente("C-123", "Joao");
        Cliente maria = new Cliente("C-456", "Maria");

        joao.criarConta(500.0);
        maria.criarConta(1000.0);
        
     
        manager1.listarContasAtivas();

        joao.depositar(250.0);
        maria.sacar(150.0);

        manager2.listarContasAtivas();

    }
}