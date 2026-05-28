package ao.unagostinho.cloudarch.controller;

import ao.unagostinho.cloudarch.service.ProdutoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller para páginas HTML (Thymeleaf).
 */
@Controller
public class PaginaController {

    private final ProdutoService service;

    public PaginaController(ProdutoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("produtos", service.listarTodos());
        model.addAttribute("total", service.total());
        model.addAttribute("valorStock", service.valorTotalStock());
        model.addAttribute("javaVersion", System.getProperty("java.version"));
        model.addAttribute("plataforma", System.getenv().getOrDefault("RENDER", "local"));
        return "index";
    }
}
