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
    CONSTRAINT fk_livro_genero
        FOREIGN KEY (fk_genero) REFERENCES genero(id_genero)
);