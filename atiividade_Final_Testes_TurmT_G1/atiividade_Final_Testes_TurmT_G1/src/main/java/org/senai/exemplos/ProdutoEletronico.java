package org.senai.exemplos;

public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantia){
        super(nome, preco);
        this.garantiaMeses = garantia;
    }
    @Override
    public double calcularDesconto(double percentual) {
        return super.calcularDesconto(percentual) - 10;
    }

    public void exibirGarantia() {
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}
