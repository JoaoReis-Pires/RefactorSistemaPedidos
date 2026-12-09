package refatorar.pagamentos;

public class Boleto implements Pagamento{
    @Override
    public Double calcularTaxa(double subtotal) {
        return subtotal * 4;
    }
}
