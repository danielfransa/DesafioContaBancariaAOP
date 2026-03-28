package org.example;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

@Aspect
public class VerificacaoSaldoAspect {

    // O Pointcut define ONDE o aspecto será aplicado.
    // Aqui dizemos: Intercepte qualquer método chamado "sacar" na classe "Conta" (ou suas filhas),
    // pegue o objeto alvo (target) e o valor passado como argumento (args).
    @Around("execution(void Conta+.sacar(double)) && target(conta) && args(valor)")
    public void verificarSaldoAntesDoSaque(ProceedingJoinPoint joinPoint, Conta conta, double valor) throws Throwable {

        System.out.println(">> [Aspecto em ação] Verificando saldo para saque de R$" + valor + "...");

        if (conta.getSaldo() >= valor) {
            // Se o saldo for suficiente, o "proceed()" libera a execução do método sacar() original
            joinPoint.proceed();
        } else {
            // Se não for suficiente, NÃO chamamos o proceed(). O saque é bloqueado e geramos o log de erro.
            System.err.println("[LOG DE ERRO - AOP] Saldo Insuficiente na " + conta.getClass().getSimpleName() +
                    "! Saldo atual: R$" + conta.getSaldo() + " | Tentativa: R$" + valor);
        }
    }
}
