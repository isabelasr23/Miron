package br.com.isabela.miron.controller;

import br.com.isabela.miron.domain.Treino;
import br.com.isabela.miron.domain.Usuario;
import br.com.isabela.miron.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.Optional;
import org.springframework.ui.Model;

@Controller
public class WebController {

    @Autowired
    private UsuarioService usuarioService;
    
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
            session.setAttribute("usuarioLogado", usuario.get());
            return "redirect:/home";
        }
        return "redirect:/login?error";
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", usuario);

        if (!usuario.getTreinos().isEmpty()) {
            model.addAttribute("ultimoTreino", usuario.getTreinos().get(usuario.getTreinos().size() - 2));
        }
        
        return "home";
    }

    @GetMapping("/cadastrar")
    public String cadastrar() {
        return "cadastrar";
    }

    @PostMapping("/cadastrar")
    public String realizarCadastro(@ModelAttribute Usuario usuario) {
        usuarioService.salvar(usuario);
        // Após cadastrar, manda para o login
        return "redirect:/login";
    }

    @GetMapping("/treino/{id}")
    public String treino(@PathVariable Long id, HttpSession session, Model model) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login";
        }

        Optional<Treino> treino = usuario.getTreinos().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();

        if (treino.isPresent()) {
            model.addAttribute("treino", treino.get());
        } else {
            return "redirect:/home";
        }

        return "treino";
    }

    @PostMapping("/treino/{id}/editar")
    public String salvarEdicaoTreino(@PathVariable Long id, @ModelAttribute Treino treinoForm, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login";
        }

        usuario.getTreinos().stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .ifPresent(treinoOriginal -> {
                    if (treinoForm.getExercicios() != null) {
                        treinoForm.getExercicios().forEach(exe -> {
                            if (exe.getId() == null) {
                                exe.setId(System.currentTimeMillis() + (int)(Math.random() * 1000));
                            }
                        });
                        treinoOriginal.setExercicios(new ArrayList<>(treinoForm.getExercicios()));
                    } else {
                        treinoOriginal.setExercicios(new ArrayList<>());
                    }
                });

        return "redirect:/treino/" + id;
    }

    @PostMapping("/treino/{id}/deletar")
    public String deletarTreino(@PathVariable Long id, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login";
        }
        
        usuario.getTreinos().removeIf(t -> t.getId().equals(id));

        return "redirect:/home";
    }
    
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
