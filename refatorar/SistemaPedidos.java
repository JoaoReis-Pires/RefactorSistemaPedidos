package refatorar;

import refatorar.categorias.Categoria;
import refatorar.categorias.CategoriaEletronico;
import refatorar.categorias.CategoriaLivro;
import refatorar.categorias.CategoriaRoupa;
import refatorar.entregas.Entrega;
import refatorar.entregas.Expressa;
import refatorar.entregas.Normal;
import refatorar.entregas.Retirada;
import refatorar.pagamentos.Boleto;
import refatorar.pagamentos.Cartao;
import refatorar.pagamentos.Pagamento;
import refatorar.pagamentos.Pix;

import java.util.ArrayList;
import java.util.List;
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
}

public class SistemaPedidos {
    private final List<Pedido> pedidos = new ArrayList<>();
    private double ultimoTotal;
    private String ultimoCliente;

    public void cadastrarPedido(Cliente cliente, Endereco endereco, Categoria categoria, int quantidade,
                                double precoUnitario, Entrega entrega, Pagamento pagamento) {
        Pedido p = new Pedido(cliente, endereco, categoria,
                              quantidade, precoUnitario, entrega, pagamento);
        pedidos.add(p);
        System.out.println("Pedido cadastrado: " + cliente.getNome());
    }

    public void processarPedido(Pedido pedido) {
        if(!validaPedido(pedido)){
            return;
        }

        double subtotal = pedido.quantidade * pedido.precoUnitario;
        double desconto = pedido.categoria.calculaDesconto(subtotal);
        double frete = pedido.entrega.calculaFrete();
        double taxa = pedido.pagamento.calcularTaxa(subtotal);

        ultimoTotal = subtotal - desconto + frete + taxa;;
        ultimoCliente = pedido.cliente.getNome();
        System.out.println("Processando pedido de " + ultimoCliente);
        System.out.printf(Locale.US, "Subtotal: %.2f%n", subtotal);
        System.out.printf(Locale.US, "Desconto: %.2f%n", desconto);
        System.out.printf(Locale.US, "Frete: %.2f%n", frete);
        System.out.printf(Locale.US, "Taxa: %.2f%n", taxa);
        System.out.printf(Locale.US, "Total: %.2f%n", ultimoTotal);
    }

    public boolean validaPedido(Pedido pedido){
        if (pedido.quantidade <= 0) {
            System.out.println("Quantidade invalida");
            return false;
        }
        if (pedido.precoUnitario < 0) {
            System.out.println("Preco invalido");
            return false;
        }
        if (pedido.cliente.getNome() == null || pedido.cliente.getNome().isEmpty()) {
            System.out.println("Cliente invalido");
            return false;
        }
        return true;
    }

    public void imprimirResumo(Pedido pedido) {
        double subtotal = pedido.quantidade * pedido.precoUnitario;
        double desconto = pedido.categoria.calculaDesconto(subtotal);
        double frete = pedido.entrega.calculaFrete();
        double taxa = pedido.pagamento.calcularTaxa(subtotal);

        double total = subtotal - desconto + frete + taxa;
        System.out.printf(Locale.US, "RESUMO de %s: %.2f%n", pedido.cliente.getNome(), total);
    }

    public void enviarConfirmacao(Pedido pedido) {
        pedido.cliente.imprimeDados();
        pedido.endereco.imprimeEndereco();
        System.out.println("Confirmacao enviada para " + pedido.cliente.getEmail());
    }

    public void gerarEtiqueta(Pedido pedido) {
        pedido.cliente.imprimeDados();
        pedido.endereco.imprimeEndereco();
        System.out.println("Etiqueta gerada");
    }

    public void simularPedido(Cliente cliente, Endereco endereco, Categoria categoria, int quantidade,
                              double precoUnitario, Entrega entrega, Pagamento pagamento) {
        Pedido p = new Pedido(cliente, endereco, categoria,
                              quantidade, precoUnitario, entrega, pagamento);
        processarPedido(p);
    }

    public void metodoAntigo() {
        System.out.println("Versao antiga do cadastro, nao utilizada");
    }

    public static void main(String[] args) {
        SistemaPedidos sistema = new SistemaPedidos();

        Categoria Livro = new CategoriaLivro();
        Categoria Eletronico = new CategoriaEletronico();
        Categoria Roupa = new CategoriaRoupa();

        Entrega expressa = new Expressa();
        Entrega normal = new Normal();
        Entrega retirada = new Retirada();

        Pagamento PIX = new Pix();
        Pagamento Cartao = new Cartao();
        Pagamento Boleto = new Boleto();

        Cliente Ana = new Cliente("Ana", "ana@example.com", "123");
        Endereco enderecoAna = new Endereco("Rua das Flores",
                "Sao Carlos", "13560-000");

        Cliente Bruno = new Cliente("Bruno", "bruno@example.com", "456");
        Endereco enderecoBruno = new Endereco("Rua Central",
                "Araraquara", "14800-000");

        sistema.cadastrarPedido(Ana, enderecoAna, Livro, 2, 100.0, expressa, Cartao);
        sistema.cadastrarPedido(Bruno, enderecoBruno, Eletronico, 1, 1200.0, normal, PIX);
        for (Pedido pedido : sistema.pedidos) {
            sistema.processarPedido(pedido);
            sistema.imprimirResumo(pedido);
            sistema.enviarConfirmacao(pedido);
            sistema.gerarEtiqueta(pedido);
            System.out.println("---");
        }
    }
}
