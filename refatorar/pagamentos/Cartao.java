package refatorar.pagamentos;

public class Cartao implements Pagamento{
    @Override
    public Double calcularTaxa(double subtotal) {
        return subtotal * 0.03;
    }
}
