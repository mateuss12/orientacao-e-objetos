import dominio.Produto;

public class ProdutoComSKU {
    private String sku;
    private String nome;
    private String serial;
    private boolean ativo;
    private  int estoque;

    public ProdutoComSKU(String sku, String nome, String serial, boolean ativo, int estoque) {
        this.sku = sku;
        this.nome = nome;
        this.serial = serial;
        this.ativo = ativo;
        this.estoque = estoque;
    }

    public String getSku() {
        return sku;
    }

    public String getNome() {
        return nome;
    }

    public String getSerial() {
        return serial;
    }

    public  boolean isAtivo() { return ativo; }

    public int getEstoque() { return estoque; }

    @Override
    public int hashCode() {
        return Objects.hash(sku);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // mesma referência em memória
        if (obj == null || getClass() != obj.getClass()) return false; // tipos diferentes
        ProdutoComSKU produto = (ProdutoComSKU) obj;
        return Objects.equals(sku, produto.sku); // mesmo sku, mesmo produto
    }

    @Override
    public String toString() {
        return "ProdutoComSKU[sku="+sku+", nome="+nome+", serial=***"+serial.substring(3);
    }
}

static class ProdutoInativoException extends RuntimeException {
    public ProdutoInativoException(String sku) {
        super("Produto inativo não pode ser adicionado ao carrinho: " + sku);
    }
}

static class CarrinhoDeCompras{
    List<ProdutoComSKU> listaDoProdutos;
    public  CarrinhoDeCompras() {
        this.listaDoProdutos = new ArrayList<>();
    }
    public void adiciona(ProdutoComSKU produto) {
        if (!produto.ativo) {
            throw new ProdutoInativoException(produto.getSku());
        }
        this.listaDoProdutos.add(produto);
    }
}

class catalogoService {
    ProdutoComSKU p1 = new ProdutoComSKU("SKU-11", "Mouse", "123456", true, 3);
    ProdutoComSKU p2 = new ProdutoComSKU("SKU-20", "Teclado", "654321", true, 10);
    ProdutoComSKU p3 = new ProdutoComSKU("SKU-03", "Monitor", "333333", true, 5);
    ProdutoComSKU p4 = new ProdutoComSKU("SKU-99", "CPU", "999999", true, 1);

    private List<ProdutoComSKU> catalogo = List.of(p1, p2, p3, p4);

    public Optional<ProdutoComSKU> buscarPorNome(String nome) {
        return catalogo.stream()
                .filter(p -> p.getNome().equalsFoldCase(nome))
                .findFirst();
    }
}

void main() {
    catalogoService service = new catalogoService();
    Optional<ProdutoComSKU> produtoExistente = service.buscarPorNome("Teclado");
    produtoExistente.ifPresent(p -> IO.println("Produto encontrado: " + p.getNome()));
    Optional<ProdutoComSKU> produtoInexistente = service.buscarPorNome("Violão");
    IO.println(produtoInexistente.isEmpty() ? "Produto não encontrado!" : produtoInexistente.get());
}