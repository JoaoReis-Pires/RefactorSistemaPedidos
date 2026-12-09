package refatorar.categorias;

public class CategoriaEletronico implements Categoria {
    @Override
    public Double calculaDesconto(double subtotal) {
        return subtotal * 0.05;
    }
}
