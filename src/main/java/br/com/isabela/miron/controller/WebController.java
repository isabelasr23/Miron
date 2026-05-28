package br.com.isabela.miron.controller;

import br.com.isabela.miron.domain.Treino;
import br.com.isabela.miron.domain.Usuario;
import br.com.isabela.miron.service.UsuarioService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
public class WebController {

    private final UsuarioService usuarioService;

    public WebController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/")
    public String index() {
        return "splash";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "index";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, HttpSession session) {
        Optional<Usuario> usuario = usuarioService.validarLogin(email, password);
        if (usuario.isPresent()) {
            session.setAttribute("usuarioId", usuario.get().getId());
            return "redirect:/home";
        }
        return "redirect:/login?error";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        Usuario usuarioAtual = usuarioLogado(session).orElseThrow();
        model.addAttribute("usuario", usuarioAtual);
        if (!usuarioAtual.getTreinos().isEmpty()) {
            model.addAttribute("ultimoTreino", usuarioAtual.getTreinos().get(usuarioAtual.getTreinos().size() - 1));
        }

        return "home";
    }

    @GetMapping("/cadastrar")
    public String cadastrar() {
        return "cadastrar";
    }

    @GetMapping("/treino/novo")
    public String novoTreino(HttpSession session, Model model) {
        model.addAttribute("usuario", usuarioLogado(session).orElseThrow());
        model.addAttribute("treino", new Treino());
        model.addAttribute("catalogo", usuarioService.listarCatalogo());
        return "add-treino";
    }

    @PostMapping("/cadastrar")
    public String realizarCadastro(@ModelAttribute Usuario usuario, RedirectAttributes redirectAttributes) {
        try {
            usuarioService.salvar(usuario);
            return "redirect:/login?cadastro=ok";
        } catch (IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("erroCadastro", ex.getMessage());
            return "redirect:/cadastrar";
        }
    }

    @PostMapping("/treino")
    public String adicionarTreino(@ModelAttribute Treino treino, HttpSession session) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        Treino treinoSalvo = usuarioService.adicionarTreino(usuarioId, treino);
        return "redirect:/treino/" + treinoSalvo.getId();
    }

    @GetMapping("/treino/{id}")
    public String treino(@PathVariable Long id, HttpSession session, Model model) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        Optional<Treino> treino = usuarioService.buscarTreinoDoUsuario(id, usuarioId);
        if (treino.isEmpty()) {
            return "redirect:/home";
        }

        model.addAttribute("treino", treino.get());
        model.addAttribute("catalogo", usuarioService.listarCatalogo());
        return "treino";
    }

    @GetMapping("/treino/{id}/executar")
    public String executarTreino(@PathVariable Long id, HttpSession session, Model model) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        Optional<Treino> treino = usuarioService.buscarTreinoDoUsuario(id, usuarioId);
        if (treino.isEmpty()) {
            return "redirect:/home";
        }

        model.addAttribute("treino", treino.get());
        return "executar-treino";
    }

    @PostMapping("/treino/{id}/editar")
    public String salvarEdicaoTreino(@PathVariable Long id, @ModelAttribute Treino treinoForm, HttpSession session) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        usuarioService.atualizarTreino(id, usuarioId, treinoForm);
        return "redirect:/treino/" + id;
    }

    @PostMapping("/treino/{id}/deletar")
    public String deletarTreino(@PathVariable Long id, HttpSession session) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        usuarioService.deletarTreino(id, usuarioId);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    private Optional<Usuario> usuarioLogado(HttpSession session) {
        Long usuarioId = (Long) session.getAttribute("usuarioId");
        if (usuarioId == null) {
            return Optional.empty();
        }
        return usuarioService.buscarUsuario(usuarioId);
    }
}
