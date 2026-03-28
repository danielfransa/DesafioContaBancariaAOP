package org.example;

public class Main {
    public static void main(String[] args) {
        Conta poupanca = new ContaPoupanca("Pessoa Física", 100.0);
        Conta investimento = new ContaInvestimento("Pessoa Jurídica", 500.0);

        System.out.println("--- Tentativa 1: Saque Válido na Poupança ---");
        poupanca.sacar(50.0);
        // Esperado: O aspecto permite e o saldo cai para 50.0

        System.out.println("\n--- Tentativa 2: Saque Inválido na Poupança ---");
        poupanca.sacar(100.0);
        // Esperado: O aspecto bloqueia e gera LOG DE ERRO (saldo atual é 50.0)

        System.out.println("\n--- Tentativa 3: Saque Inválido no Investimento ---");
        investimento.sacar(600.0);
        // Esperado: O aspecto bloqueia e gera LOG DE ERRO (saldo é 500.0)
    }
}