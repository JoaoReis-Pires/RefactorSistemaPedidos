package refatorar.categorias;

public class CategoriaLivro implements Categoria {
    @Override
    public Double calculaDesconto(double subtotal) {
        return subtotal * 0.10;
    }
}
