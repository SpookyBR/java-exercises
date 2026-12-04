package poo;

public class DemoContaBancaria {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria();
        conta.titular = "João";
        conta.saldo = 1000.0;

        System.out.println("Titular: " + conta.titular);
        conta.consultarSaldo();

        conta.depositar(500.0);
        System.out.println("Após depósito de 500.0:");
        conta.consultarSaldo();

        conta.sacar(200.0);
        System.out.println("Após saque de 200.0:");
        conta.consultarSaldo();

        conta.sacar(1500.0); // tentativa de saque maior que o saldo
    }
}
