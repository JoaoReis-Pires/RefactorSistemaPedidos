package refatorar;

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
    public String categoria;
    public int quantidade;
    public double precoUnitario;
    public String entrega;
    public String pagamento;

    public Pedido(String nome, String email, String cpf, String rua, String cidade,
                  String cep, String categoria, int quantidade, double precoUnitario,
                  String entrega, String pagamento) {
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
                                String cidade, String cep, String categoria, int quantidade,
                                double precoUnitario, String entrega, String pagamento) {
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
        double desconto = 0;
        if (pedido.categoria.equals("LIVRO")) {
            desconto = subtotal * 0.10;
        } else if (pedido.categoria.equals("ELETRONICO")) {
            desconto = subtotal * 0.05;
        } else if (pedido.categoria.equals("ROUPA")) {
            desconto = subtotal * 0.02;
        }

        double frete = 0;
        if (pedido.entrega.equals("EXPRESSA")) {
            frete = 30;
        } else if (pedido.entrega.equals("NORMAL")) {
            frete = 15;
        } else if (pedido.entrega.equals("RETIRADA")) {
            frete = 0;
        }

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
        double desconto = 0;
        if (pedido.categoria.equals("LIVRO")) {
            desconto = subtotal * 0.10;
        } else if (pedido.categoria.equals("ELETRONICO")) {
            desconto = subtotal * 0.05;
        } else if (pedido.categoria.equals("ROUPA")) {
            desconto = subtotal * 0.02;
        }
        double frete = 0;
        if (pedido.entrega.equals("EXPRESSA")) {
            frete = 30;
        } else if (pedido.entrega.equals("NORMAL")) {
            frete = 15;
        } else if (pedido.entrega.equals("RETIRADA")) {
            frete = 0;
        }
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
                              String cidade, String cep, String categoria, int quantidade,
                              double precoUnitario, String entrega, String pagamento) {
        Pedido p = new Pedido(nome, email, cpf, rua, cidade, cep, categoria,
                              quantidade, precoUnitario, entrega, pagamento);
        processarPedido(p);
    }

    public void metodoAntigo() {
        System.out.println("Versao antiga do cadastro, nao utilizada");
    }

    public static void main(String[] args) {
        SistemaPedidos sistema = new SistemaPedidos();
        sistema.cadastrarPedido("Ana", "ana@example.com", "123", "Rua das Flores",
                "Sao Carlos", "13560-000", "LIVRO", 2, 100.0, "EXPRESSA", "CARTAO");
        sistema.cadastrarPedido("Bruno", "bruno@example.com", "456", "Rua Central",
                "Araraquara", "14800-000", "ELETRONICO", 1, 1200.0, "NORMAL", "PIX");
        for (Pedido pedido : sistema.pedidos) {
            sistema.processarPedido(pedido);
            sistema.imprimirResumo(pedido);
            sistema.enviarConfirmacao(pedido);
            sistema.gerarEtiqueta(pedido);
            System.out.println("---");
        }
    }
}
