package ClasseFilha;

import ClasseMae.ContaBancaria;

public class ContaCorrente extends ContaBancaria {

    public void cobrartarifaMensal(){
      double novoSaldo = getSaldo() - 20;
      setSaldo(novoSaldo);
    }
}
