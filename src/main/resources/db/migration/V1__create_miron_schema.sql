CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    nome_usuario VARCHAR(80) NOT NULL UNIQUE,
    email VARCHAR(160) NOT NULL UNIQUE,
    senha VARCHAR(120) NOT NULL,
    nome VARCHAR(120) NOT NULL,
    idade INTEGER,
    peso NUMERIC(38,2),
    altura NUMERIC(38,2),
    nivel_treino VARCHAR(60),
    frequencia_semanal VARCHAR(20),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE treino (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE CASCADE,
    nome VARCHAR(120) NOT NULL,
    foco VARCHAR(160),
    criado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE exercicio_catalogo (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(140) NOT NULL,
    descricao TEXT,
    grupo_muscular VARCHAR(80),
    instrucoes TEXT,
    foto_url VARCHAR(500)
);

CREATE TABLE treino_exercicio (
    id BIGSERIAL PRIMARY KEY,
    treino_id BIGINT NOT NULL REFERENCES treino(id) ON DELETE CASCADE,
    exercicio_id BIGINT NOT NULL REFERENCES exercicio_catalogo(id),
    series INTEGER NOT NULL,
    repeticoes INTEGER NOT NULL,
    aquecimento BOOLEAN NOT NULL DEFAULT FALSE,
    ordem INTEGER NOT NULL DEFAULT 0
);

CREATE TABLE dia_concluido (
    id BIGSERIAL PRIMARY KEY,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id) ON DELETE CASCADE,
    data DATE NOT NULL,
    treino_id BIGINT REFERENCES treino(id) ON DELETE SET NULL
);

CREATE TABLE progresso_exercicio (
    id BIGSERIAL PRIMARY KEY,
    treino_exercicio_id BIGINT NOT NULL REFERENCES treino_exercicio(id) ON DELETE CASCADE,
    carga NUMERIC(6,2),
    rp_carga NUMERIC(6,2),
    data DATE NOT NULL DEFAULT CURRENT_DATE
);

CREATE INDEX idx_treino_usuario ON treino(usuario_id);
CREATE INDEX idx_exercicio_catalogo_grupo ON exercicio_catalogo(grupo_muscular);
CREATE INDEX idx_treino_exercicio_treino ON treino_exercicio(treino_id);
CREATE INDEX idx_treino_exercicio_exercicio ON treino_exercicio(exercicio_id);
CREATE INDEX idx_dia_concluido_usuario ON dia_concluido(usuario_id);
CREATE INDEX idx_progresso_treino_exercicio ON progresso_exercicio(treino_exercicio_id);

INSERT INTO exercicio_catalogo
(nome, descricao, grupo_muscular, instrucoes, foto_url)
VALUES
    ('Remada baixa máquina', 'Remada na máquina pegada neutra', 'Costas',
     'Puxe o cabo em direção ao abdômen mantendo postura reta.', NULL),

    ('Remada baixa pronada', 'Remada baixa com pegada pronada', 'Costas',
     'Puxe o cabo com pegada pronada controlando o movimento.', NULL),

    ('Puxada alta aberta', 'Puxada alta tradicional', 'Costas',
     'Puxe a barra até o peito mantendo os cotovelos para baixo.', NULL),

    ('Puxada alta triângulo', 'Puxada alta com triângulo', 'Costas',
     'Puxe o triângulo em direção ao peito.', NULL),

    ('Remada curvada', 'Remada com barra', 'Costas',
     'Mantenha tronco inclinado e puxe a barra.', NULL),

    ('Pulldown', 'Pulldown no cabo', 'Costas',
     'Puxe o cabo em direção ao quadril.', NULL),

    ('Remada unilateral halter', 'Remada unilateral apoiada', 'Costas',
     'Puxe o halter mantendo a coluna neutra.', NULL),

    ('Remada cavalinho', 'Remada T-bar', 'Costas',
     'Puxe a barra em direção ao abdômen.', NULL),

    ('Barra fixa', 'Exercício peso corporal', 'Costas',
     'Suba até o queixo ultrapassar a barra.', NULL),

    ('Rack pull', 'Levantamento parcial', 'Costas',
     'Eleve a barra mantendo postura correta.', NULL),

    ('Supino reto', 'Supino reto com barra', 'Peito',
     'Desça a barra até o peito e empurre.', NULL),

    ('Supino inclinado', 'Supino inclinado com barra', 'Peito',
     'Empurre a barra acima do peito.', NULL),

    ('Supino halteres', 'Supino com halteres', 'Peito',
     'Empurre os halteres controladamente.', NULL),

    ('Crucifixo reto', 'Crucifixo banco reto', 'Peito',
     'Abra os braços levemente flexionados.', NULL),

    ('Crucifixo inclinado', 'Crucifixo inclinado', 'Peito',
     'Controle a abertura e subida.', NULL),

    ('Cross over', 'Cross no cabo', 'Peito',
     'Cruze os cabos à frente do corpo.', NULL),

    ('Flexão', 'Flexão tradicional', 'Peito',
     'Desça o corpo mantendo alinhamento.', NULL),

    ('Peck deck', 'Voador máquina', 'Peito',
     'Feche os braços contraindo o peito.', NULL),

    ('Desenvolvimento halteres', 'Desenvolvimento sentado', 'Ombro',
     'Empurre os halteres acima da cabeça.', NULL),

    ('Desenvolvimento máquina', 'Desenvolvimento na máquina', 'Ombro',
     'Empurre a carga verticalmente.', NULL),

    ('Elevação lateral', 'Elevação lateral com halteres', 'Ombro',
     'Levante os braços lateralmente.', NULL),

    ('Elevação frontal', 'Elevação frontal', 'Ombro',
     'Levante os halteres à frente.', NULL),

    ('Crucifixo invertido', 'Posterior de ombro', 'Ombro',
     'Abra os braços para trás.', NULL),

    ('Arnold press', 'Desenvolvimento Arnold', 'Ombro',
     'Rotacione os halteres durante a subida.', NULL),

    ('Rosca direta', 'Rosca direta com barra', 'Bíceps',
     'Flexione os cotovelos elevando a barra.', NULL),

    ('Rosca alternada', 'Rosca alternada com halteres', 'Bíceps',
     'Suba alternando os braços.', NULL),

    ('Rosca martelo', 'Rosca martelo', 'Bíceps',
     'Mantenha pegada neutra.', NULL),

    ('Rosca concentrada', 'Rosca concentrada', 'Bíceps',
     'Apoie o braço na perna.', NULL),

    ('Rosca scott', 'Rosca no banco Scott', 'Bíceps',
     'Controle a descida da barra.', NULL),

    ('Tríceps pulley', 'Tríceps na polia', 'Tríceps',
     'Empurre a barra para baixo.', NULL),

    ('Tríceps corda', 'Tríceps corda', 'Tríceps',
     'Abra a corda ao final do movimento.', NULL),

    ('Tríceps francês', 'Tríceps acima da cabeça', 'Tríceps',
     'Estenda os braços acima da cabeça.', NULL),

    ('Tríceps banco', 'Mergulho no banco', 'Tríceps',
     'Desça o corpo flexionando os cotovelos.', NULL),

    ('Supino fechado', 'Supino pegada fechada', 'Tríceps',
     'Mantenha os cotovelos próximos.', NULL),

    ('Agachamento livre', 'Agachamento com barra', 'Quadríceps',
     'Desça mantendo coluna neutra.', NULL),

    ('Leg press 45', 'Leg press inclinado', 'Quadríceps',
     'Empurre a plataforma sem estender totalmente.', NULL),

    ('Cadeira extensora', 'Extensora máquina', 'Quadríceps',
     'Estenda os joelhos controladamente.', NULL),

    ('Hack squat', 'Hack machine', 'Quadríceps',
     'Desça controlando a carga.', NULL),

    ('Afundo', 'Afundo com halteres', 'Quadríceps',
     'Dê um passo à frente e desça.', NULL),

    ('Mesa flexora', 'Flexora deitada', 'Posterior de Coxa',
     'Flexione os joelhos lentamente.', NULL),

    ('Stiff', 'Stiff com barra', 'Posterior de Coxa',
     'Desça mantendo pernas semi flexionadas.', NULL),

    ('Levantamento terra', 'Deadlift tradicional', 'Posterior de Coxa',
     'Eleve a barra mantendo postura.', NULL),

    ('Flexora sentado', 'Flexora sentada', 'Posterior de Coxa',
     'Flexione os joelhos sentado.', NULL),

    ('Elevação pélvica', 'Hip thrust', 'Glúteos',
     'Eleve o quadril contraindo os glúteos.', NULL),

    ('Coice polia', 'Glúteo no cabo', 'Glúteos',
     'Empurre a perna para trás.', NULL),

    ('Abdutora', 'Máquina abdutora', 'Glúteos',
     'Abra as pernas contraindo os glúteos.', NULL),

    ('Agachamento sumô', 'Agachamento sumô halter', 'Glúteos',
     'Mantenha pés afastados.', NULL),

    ('Panturrilha em pé', 'Panturrilha máquina', 'Panturrilhas',
     'Eleve os calcanhares completamente.', NULL),

    ('Panturrilha sentado', 'Panturrilha sentado', 'Panturrilhas',
     'Controle a descida.', NULL),

    ('Panturrilha leg press', 'Panturrilha no leg', 'Panturrilhas',
     'Empurre usando apenas os pés.', NULL),

    ('Abdominal infra', 'Abdominal infra solo', 'Abdômen',
     'Eleve as pernas controladamente.', NULL),

    ('Abdominal supra', 'Abdominal tradicional', 'Abdômen',
     'Eleve o tronco.', NULL),

    ('Prancha', 'Prancha isométrica', 'Abdômen',
     'Mantenha o corpo alinhado.', NULL),

    ('Abdominal bicicleta', 'Bicicleta no solo', 'Abdômen',
     'Alterne os lados.', NULL),

    ('Hiperextensão lombar', 'Banco romano', 'Lombar',
     'Eleve o tronco lentamente.', NULL),

    ('Good morning', 'Good morning barra', 'Lombar',
     'Incline o tronco mantendo postura.', NULL);
