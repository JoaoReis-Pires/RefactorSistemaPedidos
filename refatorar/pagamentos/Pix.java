package refatorar.pagamentos;

public class Pix implements Pagamento{
    @Override
    public Double calcularTaxa(double subtotal) {
        return subtotal * 0;
    }
}
