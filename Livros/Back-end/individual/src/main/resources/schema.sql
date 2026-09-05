CREATE TABLE genero (
    id_genero INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(60) NOT NULL,
    descricao VARCHAR(200)
);

CREATE TABLE livro (
    id_livro INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    nota DECIMAL(3,1),
    fk_genero INT NOT NULL,
    data_leitura VARCHAR(20),
    formato VARCHAR(20),
    reler BOOLEAN,
    CONSTRAINT fk_livro_genero
        FOREIGN KEY (fk_genero) REFERENCES genero(id_genero)
);


INSERT INTO genero (id_genero, nome) VALUES (1, 'Ficção');
INSERT INTO genero (id_genero, nome) VALUES (2, 'Terror');
INSERT INTO genero (id_genero, nome) VALUES (3, 'Romance');
INSERT INTO genero (id_genero, nome) VALUES (4, 'Filosofia');


INSERT INTO livro (titulo, autor, nota, fk_genero, data_leitura, formato, reler)
VALUES ('O Hobbit', 'J.R.R. Tolkien',
        9.5, 1, '2026-06-01', 'Fisico', TRUE);

INSERT INTO livro (titulo, autor, nota, fk_genero, data_leitura, formato, reler)
VALUES ('Meditações', 'Marco Aúrelio',
        10.0, 4, '2026-06-05', 'Fisico', TRUE);