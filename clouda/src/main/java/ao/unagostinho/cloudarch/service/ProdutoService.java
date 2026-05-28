package ao.unagostinho.cloudarch.service;

import ao.unagostinho.cloudarch.model.Produto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Serviço de Produtos — lógica de negócio gerida pelo PaaS.
 * Em produção, substituir por um repositório com base de dados (ex: Cloud SQL).
 * O PaaS (Render.com) gere o runtime Java e o SO — nós só gerimos este código.
 */
@Service
public class ProdutoService {

    private final List<Produto> produtos = new ArrayList<>();
    private final AtomicLong contadorId = new AtomicLong(1);

    public ProdutoService() {
        // Dados de demonstração
        produtos.add(new Produto(contadorId.getAndIncrement(), "Laptop Dell XPS", "Informática", 480000, 12));
        produtos.add(new Produto(contadorId.getAndIncrement(), "Monitor LG 27\"", "Informática", 120000, 5));
        produtos.add(new Produto(contadorId.getAndIncrement(), "Teclado Mecânico", "Periféricos", 38000, 0));
        produtos.add(new Produto(contadorId.getAndIncrement(), "SSD Samsung 1TB", "Armazenamento", 55000, 23));
        produtos.add(new Produto(contadorId.getAndIncrement(), "Webcam 4K", "Periféricos", 42000, 2));
    }

    public List<Produto> listarTodos() {
        return new ArrayList<>(produtos);
    }

    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    public Produto criar(Produto produto) {
        produto.setId(contadorId.getAndIncrement());
        produtos.add(produto);
        return produto;
    }

    public boolean eliminar(Long id) {
        return produtos.removeIf(p -> p.getId().equals(id));
    }

    public long total() {
        return produtos.size();
    }

    public double valorTotalStock() {
        return produtos.stream().mapToDouble(p -> p.getPreco() * p.getStock()).sum();
    }
}
