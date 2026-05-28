package ao.unagostinho.cloudarch.controller;

import ao.unagostinho.cloudarch.model.Produto;
import ao.unagostinho.cloudarch.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST API Controller — expõe os endpoints JSON da aplicação.
 * Este código corre no PaaS (Render.com): sem nos preocupar com o SO,
 * patches de segurança ou configurações de servidor.
 */
@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoApiController {

    private final ProdutoService service;

    public ProdutoApiController(ProdutoService service) {
        this.service = service;
    }

    /** GET /api/produtos — lista todos */
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    /** GET /api/produtos/{id} — buscar por ID */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /** POST /api/produtos — criar novo produto */
    @PostMapping
    public ResponseEntity<Produto> criar(@RequestBody Produto produto) {
        Produto criado = service.criar(produto);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    /** DELETE /api/produtos/{id} — eliminar produto */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> eliminar(@PathVariable Long id) {
        boolean ok = service.eliminar(id);
        if (ok) {
            return ResponseEntity.ok(Map.of("eliminado", true, "id", id));
        }
        return ResponseEntity.notFound().build();
    }

    /** GET /api/produtos/estatisticas — resumo */
    @GetMapping("/estatisticas")
    public ResponseEntity<Map<String, Object>> estatisticas() {
        return ResponseEntity.ok(Map.of(
                "total_produtos", service.total(),
                "valor_total_stock_kz", service.valorTotalStock(),
                "plataforma", "PaaS — Render.com",
                "runtime", "Java " + System.getProperty("java.version"),
                "framework", "Spring Boot 3.2"
        ));
    }
}
