-- ============================================================
-- Dados iniciais - sistema_filmes
-- Rode DEPOIS do script de criação das tabelas, no Query Tool
-- do banco sistema_filmes.
-- Pode ser rodado várias vezes: ele limpa as tabelas antes.
-- ============================================================

-- (Opcional) Aumentar o tamanho dos campos de nome.
-- Se você já alterou o script de criação (CREATE TABLE), pode apagar estas 2 linhas.
ALTER TABLE usuarios ALTER COLUMN username      TYPE VARCHAR(30);
ALTER TABLE usuarios ALTER COLUMN nome_exibicao TYPE VARCHAR(50);

TRUNCATE comentarios, avaliacoes, direcao, roteiro, elenco,
         categorizacao, generos, pessoas, filmes, usuarios
         RESTART IDENTITY CASCADE;

-- 1. Tabelas sem dependências -------------------------------------------

INSERT INTO usuarios (email, username, nome_exibicao, biografia, data_cadastro) VALUES
('gabriela@exemplo.com', 'gabriela',  'Gabriela',  'gosto de filmes cults',        '2026-12-01'),
('marcela@exemplo.com',  'marcela',   'Marcela',   'maratono séries nos domingos', '2026-12-01'),
('lucas@exemplo.com',    'lucas_cine','Lucas',     'fã de ficção científica',      '2026-12-02');

INSERT INTO generos (nome) VALUES
('Drama'), ('Romance'), ('Comédia'), ('Suspense'), ('Crime'), ('Reality');

INSERT INTO pessoas (nome, data_nascimento, biografia) VALUES
('James Cameron',     '1954-08-16', 'Diretor e roteirista canadense.'),
('Bong Joon-ho',      '1969-09-14', 'Diretor e roteirista sul-coreano.'),
('Greta Gerwig',      '1983-08-04', 'Diretora, roteirista e atriz norte-americana.'),
('Fernando Meirelles','1955-11-09', 'Diretor e produtor brasileiro.');

INSERT INTO filmes (titulo, sinopse, idioma, classificacao_indicativa, duracao, data_lancamento) VALUES
('Titanic',
 'Um jovem artista e uma jovem de família rica se apaixonam a bordo do navio Titanic, durante sua viagem inaugural.',
 'Inglês', '12', 195, '1997-12-19'),
('Parasita',
 'Uma família pobre se infiltra aos poucos na casa de uma família rica, e a convivência traz consequências inesperadas.',
 'Coreano', '16', 132, '2019-05-30'),
('Barbie',
 'Barbie vive em um mundo perfeito até começar a questionar sua rotina e decide visitar o mundo real.',
 'Inglês', '12', 114, '2023-07-21'),
('Cidade de Deus',
 'Dois jovens crescem em uma comunidade do Rio de Janeiro e seguem caminhos opostos entre o crime e a fotografia.',
 'Português', '18', 130, '2002-08-30'),
('Corrida das Blogueiras',
 'Competição em que blogueiras e influenciadores disputam a Coroa de Cola Quente. Apresentada por Edu e Fih, do Diva Depressão.',
 'Português', '16', 60, '2018-11-13');

-- 2. Tabelas que dependem de filmes / pessoas / gêneros -----------------
-- Os IDs abaixo seguem a ordem de inserção acima (1, 2, 3...).

INSERT INTO categorizacao (id_filme, id_genero) VALUES
(1, 1), (1, 2),    -- Titanic: Drama, Romance
(2, 1), (2, 4),    -- Parasita: Drama, Suspense
(3, 3),            -- Barbie: Comédia
(4, 1), (4, 5),    -- Cidade de Deus: Drama, Crime
(5, 6), (5, 3);    -- Corrida das Blogueiras: Reality, Comédia

INSERT INTO direcao (id_filme, id_pessoa) VALUES
(1, 1), (2, 2), (3, 3), (4, 4);

INSERT INTO roteiro (id_filme, id_pessoa) VALUES
(1, 1), (2, 2), (3, 3);

-- 3. Avaliações (dependem de usuários e filmes) -------------------------

INSERT INTO avaliacoes (id_usuario, id_filme, nota, texto_avaliacao, data_assistido) VALUES
(1, 5, 5, 'Humor afiado, jurados ótimos e provas criativas.',                '2026-12-01'),
(1, 2, 5, 'Roteiro muito bem construído, a virada do meio surpreende.',      '2026-11-20'),
(2, 1, 4, 'Clássico. Longo, mas a história segura até o final.',             '2026-11-25'),
(2, 3, 3, 'Divertido e bonito de ver, mas esperava mais da segunda metade.', '2026-11-28'),
(3, 4, 5, 'Direção e montagem muito fortes.',                                '2026-12-02');

-- 4. Comentários (dependem de avaliações e usuários) --------------------

INSERT INTO comentarios (id_avaliacao, id_usuario, texto, data_criacao) VALUES
(1, 2, 'Concordo, as provas dessa temporada são muito boas.', '2026-12-01'),
(2, 3, 'Um dos melhores finais que já vi.',                   '2026-12-02'),
(3, 1, 'Eu daria nota 5, mas entendo seu ponto.',             '2026-12-02');
