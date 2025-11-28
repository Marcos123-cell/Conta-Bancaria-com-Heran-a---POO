package ClasseMae;

import java.util.Random;

public class ContaBancaria {
    private int numeroConta = new Random().nextInt(900000) + 100000;
    private String nomeTitular;
    private double saldo = 1000;

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar(double valor){
        saldo += valor;
    }

    public void sacar(double valor){
        if(valor <= saldo){
            saldo = saldo - valor;
        }

        else if(valor > saldo){
            System.out.println("Saldo insulficiente!");
        }
    }

    public void consultarSaldo(){
        System.out.println(saldo);
    }

    public void exibirFicha(){
        System.out.println("        Ficha da conta: ");
        System.out.println("Titular: " + nomeTitular);
        System.out.println("Número: " + numeroConta);
        System.out.println("Saldo: " + saldo);
    }
}
