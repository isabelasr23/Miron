package br.com.isabela.miron.service;

import br.com.isabela.miron.domain.ExercicioCatalogo;
import br.com.isabela.miron.domain.Treino;
import br.com.isabela.miron.domain.TreinoExercicio;
import br.com.isabela.miron.domain.Usuario;
import br.com.isabela.miron.repository.ExercicioCatalogoRepository;
import br.com.isabela.miron.repository.TreinoRepository;
import br.com.isabela.miron.repository.UsuarioRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final TreinoRepository treinoRepository;
    private final ExercicioCatalogoRepository exercicioCatalogoRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public UsuarioService(UsuarioRepository usuarioRepository, TreinoRepository treinoRepository, ExercicioCatalogoRepository exercicioCatalogoRepository) {
        this.usuarioRepository = usuarioRepository;
        this.treinoRepository = treinoRepository;
        this.exercicioCatalogoRepository = exercicioCatalogoRepository;
    }

    @PostConstruct
    @Transactional
    public void criarUsuarioDemo() {
        if (usuarioRepository.existsByEmail("carlos@email.com")) {
            return;
        }

        ExercicioCatalogo supinoReto = catalogo("Supino reto", "Peito");
        ExercicioCatalogo supinoInclinado = catalogo("Supino inclinado", "Peito");
        ExercicioCatalogo crucifixoReto = catalogo("Crucifixo reto", "Peito");
        ExercicioCatalogo puxadaFrente = catalogo("Puxada alta aberta", "Costas");
        ExercicioCatalogo remadaBaixa = catalogo("Remada baixa máquina", "Costas");
        ExercicioCatalogo remadaCurvada = catalogo("Remada curvada", "Costas");
        ExercicioCatalogo elevacaoLateral = catalogo("Elevação lateral", "Ombro");
        ExercicioCatalogo roscaDireta = catalogo("Rosca direta", "Bíceps");
        ExercicioCatalogo tricepsPulley = catalogo("Tríceps pulley", "Tríceps");

        ExercicioCatalogo agachamento = catalogo("Agachamento livre", "Quadríceps");
        ExercicioCatalogo legPress = catalogo("Leg press 45", "Quadríceps");
        ExercicioCatalogo cadeiraExtensora = catalogo("Cadeira extensora", "Quadríceps");
        ExercicioCatalogo mesaFlexora = catalogo("Mesa flexora", "Posterior de Coxa");
        ExercicioCatalogo stiff = catalogo("Stiff", "Posterior de Coxa");
        ExercicioCatalogo elevacaoPelvica = catalogo("Elevação pélvica", "Glúteos");
        ExercicioCatalogo panturrilhaEmPe = catalogo("Panturrilha em pé", "Panturrilhas");

        ExercicioCatalogo prancha = catalogo("Prancha", "Abdômen");
        ExercicioCatalogo infra = catalogo("Abdominal infra", "Abdômen");

        Usuario carlos = new Usuario();
        carlos.setEmail("carlos@email.com");
        carlos.setSenha(passwordEncoder.encode("123456"));
        carlos.setNomeUsuario("carlos");
        carlos.setNome("Carlos");
        carlos.setNivelTreino("Um tempo");
        carlos.setFrequenciaSemanal("4-5");

        carlos.adicionarTreino(new Treino(null, "Treino A", "Costas e Bíceps", Arrays.asList(
                new TreinoExercicio(null, puxadaFrente, 4, 12, false),
                new TreinoExercicio(null, remadaBaixa, 4, 10, false),
                new TreinoExercicio(null, roscaDireta, 3, 12, false)
        )));
        
        carlos.adicionarTreino(new Treino(null, "Treino B", "Peito e Tríceps", Arrays.asList(
                new TreinoExercicio(null, supinoReto, 4, 10, true),
                new TreinoExercicio(null, supinoInclinado, 3, 12, false),
                new TreinoExercicio(null, tricepsPulley, 4, 12, false)
        )));

        carlos.adicionarTreino(new Treino(null, "Treino C", "Pernas Completo", Arrays.asList(
                new TreinoExercicio(null, agachamento, 4, 8, true),
                new TreinoExercicio(null, legPress, 3, 12, false),
                new TreinoExercicio(null, mesaFlexora, 3, 15, false)
        )));

        carlos.marcarDiaConcluido(LocalDate.now().minusDays(3), null);
        carlos.marcarDiaConcluido(LocalDate.now().minusDays(2), null);
        carlos.marcarDiaConcluido(LocalDate.now(), null);

        usuarioRepository.save(carlos);
    }

    @Transactional(readOnly = true)
    public List<ExercicioCatalogo> listarCatalogo() {
        return exercicioCatalogoRepository.findAll();
    }

    private ExercicioCatalogo catalogo(String nome, String grupoMuscular) {
        return exercicioCatalogoRepository.findByNomeIgnoreCase(nome)
                .orElseGet(() -> exercicioCatalogoRepository.save(new ExercicioCatalogo(null, nome, grupoMuscular)));
    }

    @Transactional
    public Usuario salvar(Usuario usuario) {
        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("Email já cadastrado.");
        }
        if (usuarioRepository.existsByNomeUsuario(usuario.getNomeUsuario())) {
            throw new IllegalArgumentException("Usuário já cadastrado.");
        }

        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        if (usuario.getNome() == null || usuario.getNome().isBlank()) {
            usuario.setNome(usuario.getNomeUsuario());
        }

        return usuarioRepository.save(usuario);
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> validarLogin(String email, String senha) {
        return usuarioRepository.findByEmail(email)
                .filter(usuario -> passwordEncoder.matches(senha, usuario.getSenha()));
    }

    @Transactional(readOnly = true)
    public Optional<Usuario> buscarUsuario(Long id) {
        return usuarioRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Treino> buscarTreinoDoUsuario(Long treinoId, Long usuarioId) {
        return treinoRepository.findByIdAndUsuarioId(treinoId, usuarioId);
    }

    @Transactional
    public Treino adicionarTreino(Long usuarioId, Treino treino) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        treino.setId(null);
        if (treino.getNome() == null || treino.getNome().isBlank()) {
            treino.setNome("Novo treino");
        }

        List<TreinoExercicio> exercicios = treino.getTreinoExercicios() == null
                ? new ArrayList<>()
                : new ArrayList<>(treino.getTreinoExercicios());

        for (int i = 0; i < exercicios.size(); i++) {
            TreinoExercicio treinoExercicio = exercicios.get(i);
            treinoExercicio.setId(null);
            treinoExercicio.setOrdem(i);
            if (treinoExercicio.getSeries() == null || treinoExercicio.getSeries() < 1) {
                treinoExercicio.setSeries(1);
            }
            if (treinoExercicio.getRepeticoes() == null || treinoExercicio.getRepeticoes() < 1) {
                treinoExercicio.setRepeticoes(12);
            }
            if (treinoExercicio.getExercicio() == null || treinoExercicio.getExercicio().getId() == null) {
                throw new IllegalArgumentException("Exercício não encontrado.");
            }
            ExercicioCatalogo exercicio = exercicioCatalogoRepository.findById(treinoExercicio.getExercicio().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Exercício não encontrado."));
            treinoExercicio.setExercicio(exercicio);
        }

        treino.setUsuario(usuario);
        treino.setTreinoExercicios(exercicios);
        return treinoRepository.save(treino);
    }

    @Transactional
    public void atualizarTreino(Long treinoId, Long usuarioId, Treino treinoDados) {
        Treino treino = treinoRepository.findByIdAndUsuarioId(treinoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Treino não encontrado."));

        treino.setNome(treinoDados.getNome());
        treino.setFoco(treinoDados.getFoco());

        if (treinoDados.getTreinoExercicios() == null) {
            treino.setTreinoExercicios(new ArrayList<>());
        } else {
            List<TreinoExercicio> exerciciosValidos = treinoDados.getTreinoExercicios().stream()
                    .filter(te -> te.getExercicio() != null && te.getExercicio().getId() != null)
                    .toList();

            exerciciosValidos.forEach(te -> {
                te.setId(null);
                if (te.getSeries() == null || te.getSeries() < 1) te.setSeries(1);
                if (te.getRepeticoes() == null || te.getRepeticoes() < 1) te.setRepeticoes(10);
                ExercicioCatalogo exercicio = exercicioCatalogoRepository.findById(te.getExercicio().getId())
                        .orElseThrow(() -> new IllegalArgumentException("Exercício não encontrado."));
                te.setExercicio(exercicio);
            });
            treino.setTreinoExercicios(exerciciosValidos);
        }
        treinoRepository.save(treino);
    }

    @Transactional
    public void atualizarExercicios(Long treinoId, Long usuarioId, List<TreinoExercicio> exercicios) {
        Treino treino = treinoRepository.findByIdAndUsuarioId(treinoId, usuarioId)
                .orElseThrow(() -> new IllegalArgumentException("Treino não encontrado."));

        if (exercicios == null) {
            treino.setTreinoExercicios(new ArrayList<>());
            return;
        }

        exercicios.forEach(exercicio -> {
            exercicio.setId(null);
            if (exercicio.getSeries() == null || exercicio.getSeries() < 1) {
                exercicio.setSeries(1);
            }
            if (exercicio.getRepeticoes() == null || exercicio.getRepeticoes() < 1) {
                exercicio.setRepeticoes(10);
            }
        });
        treino.setTreinoExercicios(exercicios);
    }

    @Transactional
    public void deletarTreino(Long treinoId, Long usuarioId) {
        treinoRepository.findByIdAndUsuarioId(treinoId, usuarioId)
                .ifPresent(treinoRepository::delete);
    }
}
