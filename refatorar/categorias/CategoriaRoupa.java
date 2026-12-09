package refatorar.categorias;

public class CategoriaRoupa implements Categoria {
    @Override
    public Double calculaDesconto(double subtotal) {
        return subtotal * 0.05;
    }
}
