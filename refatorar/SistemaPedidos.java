package refatorar;

import refatorar.categorias.Categoria;
import refatorar.categorias.CategoriaEletronico;
import refatorar.categorias.CategoriaLivro;
import refatorar.categorias.CategoriaRoupa;
import refatorar.entregas.Entrega;
import refatorar.entregas.Expressa;
import refatorar.entregas.Normal;
import refatorar.entregas.Retirada;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

class Pedido {
    public String nome;
    public String email;
    public String cpf;
    public String rua;
    public String cidade;
    public String cep;
    public Categoria categoria;
    public int quantidade;
    public double precoUnitario;
    public Entrega entrega;
    public String pagamento;

    public Pedido(String nome, String email, String cpf, String rua, String cidade,
                  String cep, Categoria categoria, int quantidade, double precoUnitario,
                  Entrega entrega, String pagamento) {
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.rua = rua;
        this.cidade = cidade;
        this.cep = cep;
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

    public void cadastrarPedido(String nome, String email, String cpf, String rua,
                                String cidade, String cep, Categoria categoria, int quantidade,
                                double precoUnitario, Entrega entrega, String pagamento) {
        Pedido p = new Pedido(nome, email, cpf, rua, cidade, cep, categoria,
                              quantidade, precoUnitario, entrega, pagamento);
        pedidos.add(p);
        System.out.println("Pedido cadastrado: " + nome);
    }

    public void processarPedido(Pedido pedido) {
        if (pedido.quantidade <= 0) {
            System.out.println("Quantidade invalida");
            return;
        }
        if (pedido.precoUnitario < 0) {
            System.out.println("Preco invalido");
            return;
        }
        if (pedido.nome == null || pedido.nome.isEmpty()) {
            System.out.println("Cliente invalido");
            return;
        }

        double subtotal = pedido.quantidade * pedido.precoUnitario;
        double desconto = pedido.categoria.calculaDesconto(subtotal);

        double frete = pedido.entrega.calculaFrete();

        double taxa = 0;
        if (pedido.pagamento.equals("CARTAO")) {
            taxa = subtotal * 0.03;
        } else if (pedido.pagamento.equals("PIX")) {
            taxa = 0;
        } else if (pedido.pagamento.equals("BOLETO")) {
            taxa = 4;
        }

        double total = subtotal - desconto + frete + taxa;
        ultimoTotal = total;
        ultimoCliente = pedido.nome;
        System.out.println("Processando pedido de " + ultimoCliente);
        System.out.printf(Locale.US, "Subtotal: %.2f%n", subtotal);
        System.out.printf(Locale.US, "Desconto: %.2f%n", desconto);
        System.out.printf(Locale.US, "Frete: %.2f%n", frete);
        System.out.printf(Locale.US, "Taxa: %.2f%n", taxa);
        System.out.printf(Locale.US, "Total: %.2f%n", ultimoTotal);
    }

    public void imprimirResumo(Pedido pedido) {
        double subtotal = pedido.quantidade * pedido.precoUnitario;
        double desconto = pedido.categoria.calculaDesconto(subtotal);

        double frete = pedido.entrega.calculaFrete();

        double taxa = 0;
        if (pedido.pagamento.equals("CARTAO")) {
            taxa = subtotal * 0.03;
        } else if (pedido.pagamento.equals("PIX")) {
            taxa = 0;
        } else if (pedido.pagamento.equals("BOLETO")) {
            taxa = 4;
        }
        double total = subtotal - desconto + frete + taxa;
        System.out.printf(Locale.US, "RESUMO de %s: %.2f%n", pedido.nome, total);
    }

    public void enviarConfirmacao(Pedido pedido) {
        System.out.println("CLIENTE: " + pedido.nome);
        System.out.println("EMAIL: " + pedido.email);
        System.out.println("CPF: " + pedido.cpf);
        System.out.println("ENDERECO: " + pedido.rua + ", " + pedido.cidade + " - " + pedido.cep);
        System.out.println("Confirmacao enviada para " + pedido.email);
    }

    public void gerarEtiqueta(Pedido pedido) {
        System.out.println("CLIENTE: " + pedido.nome);
        System.out.println("EMAIL: " + pedido.email);
        System.out.println("CPF: " + pedido.cpf);
        System.out.println("ENDERECO: " + pedido.rua + ", " + pedido.cidade + " - " + pedido.cep);
        System.out.println("Etiqueta gerada");
    }

    public void simularPedido(String nome, String email, String cpf, String rua,
                              String cidade, String cep, Categoria categoria, int quantidade,
                              double precoUnitario, Entrega entrega, String pagamento) {
        Pedido p = new Pedido(nome, email, cpf, rua, cidade, cep, categoria,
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

        sistema.cadastrarPedido("Ana", "ana@example.com", "123", "Rua das Flores",
                "Sao Carlos", "13560-000", Livro, 2, 100.0, expressa, "CARTAO");
        sistema.cadastrarPedido("Bruno", "bruno@example.com", "456", "Rua Central",
                "Araraquara", "14800-000", Eletronico, 1, 1200.0, normal, "PIX");
        for (Pedido pedido : sistema.pedidos) {
            sistema.processarPedido(pedido);
            sistema.imprimirResumo(pedido);
            sistema.enviarConfirmacao(pedido);
            sistema.gerarEtiqueta(pedido);
            System.out.println("---");
        }
    }
}
