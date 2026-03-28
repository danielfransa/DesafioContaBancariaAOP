package org.example;
import java.util.Date;

public abstract class Conta {
    protected String tipoConta;
    protected String tipoCliente;
    protected Date dataAbertura;
    protected double saldo;

    public Conta(String tipoConta, String tipoCliente, double saldoInicial) {
        this.tipoConta = tipoConta;
        this.tipoCliente = tipoCliente;
        this.dataAbertura = new Date();
        this.saldo = saldoInicial;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado. Novo saldo: R$" + this.saldo);
        }
    }

    // Note que o método sacar NÃO possui a verificação de saldo (if saldo < valor).
    // Essa responsabilidade foi delegada para o Aspecto!
    public void sacar(double valor) {
        this.saldo -= valor;
        System.out.println("Saque de R$" + valor + " realizado com sucesso. Novo saldo: R$" + this.saldo);
    }

    public double getSaldo() {
        return saldo;
    }

    public abstract void calculaValorTarifaManutencao();
}
