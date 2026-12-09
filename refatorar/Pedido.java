package refatorar;

import refatorar.categorias.Categoria;
import refatorar.entregas.Entrega;
import refatorar.pagamentos.Pagamento;

import java.util.Locale;

class Pedido {
    public Cliente cliente;
    public Endereco endereco;
    public Categoria categoria;
    public int quantidade;
    public double precoUnitario;
    public Entrega entrega;
    public Pagamento pagamento;

    public Pedido(Cliente cliente, Endereco endereco, Categoria categoria, int quantidade, double precoUnitario,
                  Entrega entrega, Pagamento pagamento) {
        this.cliente = cliente;
        this.endereco = endereco;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
        this.entrega = entrega;
        this.pagamento = pagamento;
    }

    public void imprimirResumo() {
        double subtotal = this.quantidade * this.precoUnitario;
        double desconto = this.categoria.calculaDesconto(subtotal);
        double frete = this.entrega.calculaFrete();
        double taxa = this.pagamento.calcularTaxa(subtotal);

        double total = subtotal - desconto + frete + taxa;
        System.out.printf(Locale.US, "RESUMO de %s: %.2f%n", this.cliente.getNome(), total);
    }
}
