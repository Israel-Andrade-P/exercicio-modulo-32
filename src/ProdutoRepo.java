import java.util.List;

public class ProdutoRepo {
    private List<Produto> produtos = List.of(
            new Produto("TV", 1500.0),
            new Produto("Geladeira", 2500.0),
            new Produto("Fogao", 1300.0),
            new Produto("Liquidificador", 400.0),
            new Produto("Toalha", 20.0),
            new Produto("Caderno", 15.0),
            new Produto("Carregador", 75.0),
            new Produto("Micro-ondas", 800.0)
    );

    public List<Produto> getProdutos() {
        return produtos;
    }
}
