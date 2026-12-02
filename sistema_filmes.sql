DROP TABLE IF EXISTS comentarios, avaliacoes, direcao, roteiro, elenco, categorizacao, generos, pessoas, filmes, usuarios CASCADE;

CREATE TABLE usuarios (
	email VARCHAR(50) NOT NULL UNIQUE, 
    id_usuario SERIAL,
    username VARCHAR(30) NOT NULL UNIQUE,
    nome_exibicao VARCHAR(100) NOT NULL,
    biografia VARCHAR(100), 
    data_cadastro DATE NOT NULL,
	basico BOOLEAN NOT NULL DEFAULT TRUE,
    premium BOOLEAN NOT NULL DEFAULT FALSE,
	CHECK (basico <> premium),
    PRIMARY KEY (id_usuario)
);

CREATE TABLE filmes (
    id_filme SERIAL,
    titulo VARCHAR(100) NOT NULL,
    sinopse VARCHAR(500) NOT NULL,
    idioma VARCHAR(20) NOT NULL,
    classificacao_indicativa VARCHAR(20) NOT NULL,
    duracao INT NOT NULL,
    data_lancamento DATE NOT NULL,
    PRIMARY KEY (id_filme)
);

CREATE TABLE pessoas (
    id_pessoa SERIAL,
    nome VARCHAR(50) NOT NULL,
    data_nascimento DATE NOT NULL,
    biografia VARCHAR(100),
    PRIMARY KEY (id_pessoa)
);

CREATE TABLE generos (
    id_genero SERIAL,
    nome VARCHAR(100) NOT NULL UNIQUE,
    PRIMARY KEY (id_genero)
);

CREATE TABLE avaliacoes (
    id_avaliacao SERIAL,
    id_usuario INT NOT NULL,
    id_filme INT NOT NULL,
    nota INT NOT NULL CHECK (nota BETWEEN 1 AND 5),
    texto_avaliacao VARCHAR(500),
    data_assistido DATE NOT NULL,
    PRIMARY KEY (id_avaliacao),
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE,
    FOREIGN KEY (id_filme) REFERENCES filmes(id_filme) ON DELETE CASCADE
);

CREATE TABLE comentarios (
    id_comentario SERIAL,
    id_avaliacao INT NOT NULL,
    id_usuario INT NOT NULL,
    texto VARCHAR(300) NOT NULL,
    data_criacao DATE NOT NULL,
    PRIMARY KEY (id_comentario),
    FOREIGN KEY (id_avaliacao) REFERENCES avaliacoes(id_avaliacao) ON DELETE CASCADE,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id_usuario) ON DELETE CASCADE
);

CREATE TABLE direcao (
    id_filme INT,
    id_pessoa INT,
    PRIMARY KEY (id_filme, id_pessoa),
    FOREIGN KEY (id_filme) REFERENCES filmes(id_filme) ON DELETE CASCADE,
    FOREIGN KEY (id_pessoa) REFERENCES pessoas(id_pessoa) ON DELETE CASCADE
);

CREATE TABLE roteiro (
    id_filme INT,
    id_pessoa INT,
    PRIMARY KEY (id_filme, id_pessoa),
    FOREIGN KEY (id_filme) REFERENCES filmes(id_filme) ON DELETE CASCADE,
    FOREIGN KEY (id_pessoa) REFERENCES pessoas(id_pessoa) ON DELETE CASCADE
);

CREATE TABLE elenco (
    id_filme INT,
    id_pessoa INT,
    PRIMARY KEY (id_filme, id_pessoa),
    FOREIGN KEY (id_filme) REFERENCES filmes(id_filme) ON DELETE CASCADE,
    FOREIGN KEY (id_pessoa) REFERENCES pessoas(id_pessoa) ON DELETE CASCADE
);

CREATE TABLE categorizacao (
    id_filme INT,
    id_genero INT,
    PRIMARY KEY (id_filme, id_genero),
    FOREIGN KEY (id_filme) REFERENCES filmes(id_filme) ON DELETE CASCADE,
    FOREIGN KEY (id_genero) REFERENCES generos(id_genero) ON DELETE CASCADE
);

select * from usuarios;
select * from avaliacoes;
select * from filmes;
select * from comentarios;
