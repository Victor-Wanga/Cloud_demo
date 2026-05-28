package ao.unagostinho.cloudarch.controller;

import ao.unagostinho.cloudarch.model.Produto;
import ao.unagostinho.cloudarch.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador Web (Thymeleaf) — interface HTML da aplicação.
 */
@Controller
public class WebController {

    private final ProdutoService service;

    public WebController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("produtos",  service.listarTodos());
        model.addAttribute("total",     service.total());
        model.addAttribute("emStock",   service.emStock());
        model.addAttribute("novoProduto", new Produto());
        return "index";
    }

    @PostMapping("/produto/novo")
    public String novo(@ModelAttribute Produto produto,
                       RedirectAttributes ra) {
        service.criar(produto);
        ra.addFlashAttribute("sucesso",
            "Produto \"" + produto.getNome() + "\" adicionado com sucesso!");
        return "redirect:/";
    }

    @GetMapping("/produto/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        boolean ok = service.eliminar(id);
        if (ok) ra.addFlashAttribute("sucesso", "Produto eliminado.");
        else    ra.addFlashAttribute("erro", "Produto não encontrado.");
        return "redirect:/";
    }

    // Página de demonstração da arquitectura PaaS
    @GetMapping("/sobre")
    public String sobre() {
        return "sobre";
    }
}
