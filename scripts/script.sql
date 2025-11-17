CREATE DATABASE IF NOT EXISTS catalogo_livros;
USE catalogo_livros;
CREATE TABLE IF NOT EXISTS livro (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    ano INT NOT NULL,
    genero VARCHAR(100) NOT NULL,
    sinopse TEXT,
    imagem VARCHAR(255)
);
INSERT INTO livro (titulo, autor, ano, genero, sinopse, imagem) VALUES
('Hábitos Atômicos', 'James Clear', 2018, 'Autoajuda', 'Ensina a criar bons hábitos e a se livrar dos maus através de pequenas mudanças diárias.', 'imagens/habitos-atomicos.jpg'),
('Nunca é Hora De Parar', 'David Goggins', 2023, 'Autoajuda', 'Nos conduz por uma jornada inspiradora de autoconhecimento e crescimento pessoal.', 'imagens/nunca-e-hora-de-parar.jpg'),
('Por que ninguém me disse isso antes', 'Dra. Julie Smith', 2022, 'Autoajuda', 'Guia prático e acessível com ferramentas para enfrentar os altos e baixos da vida.', 'imagens/por-que-ninguem-me-disse-isso-antes.jpg'),
('O ego é seu inimigo', 'Ryan Holiday', 2017, 'Autoajuda', 'Explora como o ego pode atrapalhar o sucesso em todas as fases da vida.', 'imagens/o-ego-e-seu-inimigo.jpg'),
('100 Coisas Que Pessoas De Sucesso Fazem', 'Nigel Cumberland', 2021, 'Negócios / Saúde e Bem-estar', 'Apresenta atitudes mentais comuns entre pessoas bem-sucedidas.', 'imagens/100-coisas.jpg');
