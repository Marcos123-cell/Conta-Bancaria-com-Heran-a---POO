package Principal;

import ClasseFilha.ContaCorrente;

import java.util.Scanner;

public class programa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaCorrente contaCorrente = new ContaCorrente();

        System.out.println("""
                                   Bem vindo a sua conta corrente 
                
                - Vamos primeiramente criar uma conta para você!
                
                Digite seu nome completo:
                """);
        contaCorrente.setNomeTitular(sc.nextLine());

        System.out.println("""
                Conta Criada com sucesso!
                
                
                *obs: sua conta ja começa com um saldo de R$ 1000,00 reais.
                """);

        contaCorrente.exibirFicha();

        boolean rodando = true;

        while(rodando){
            System.out.println("""
                
                | 1 - Depositar | 2 - sacar | 3 - consultar saldo | 4 - Pagar tarifa Mensal | 0 - Sair |
                """);
            int opcao = sc.nextInt();

            switch(opcao){
                case 1:
                    System.out.println("Digite o valor do depósito:");
                    int valorDeposito = sc.nextInt();

                    contaCorrente.depositar(valorDeposito);
                    break;

                case 2:
                    System.out.println("Digite o valor do saque:");
                    int valorSaque = sc.nextInt();

                    contaCorrente.sacar(valorSaque);
                    break;

                case 3:
                    contaCorrente.consultarSaldo();
                    break;

                case 4:
                    System.out.println("O pagamento sera referente a este mês, caso você decidir pagar novamente sera descontado da sua conta e \nserá pago o do próximo mês e assim por diante.");

                    contaCorrente.cobrartarifaMensal();
                    break;

                case 0:
                    rodando = false;
            }
        }

    }
}
