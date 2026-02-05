void main() {
    ordenadaMaiorQue100.get().forEach(System.out::println);

    System.out.println("----------------------------------------------");

    pegarPorNome.apply("Caneta").ifPresentOrElse(
            p -> System.out.println("Produto encontrado: " + p),
            () -> System.out.println("Produto não encontrado.")
    );
}

public static Supplier<List<Produto>> ordenadaMaiorQue100 = () -> {
    ProdutoRepo repo = new ProdutoRepo();
    return repo.getProdutos().stream()
            .filter(p -> p.getPrice() > 100)
            .sorted(Comparator.comparing(Produto::getName))
            .toList();
};

public static Function<String, Optional<Produto>> pegarPorNome = nome -> {
    ProdutoRepo repo = new ProdutoRepo();
    return repo.getProdutos().stream()
            .filter(p -> p.getName().equals(nome))
            .findFirst();
};