# Projeto-Individual-de-Programa-o-Web
# Sistema de cadastro de livros  lidos

## Descrição:
Esse projeto tem como o objetivo cadastrar e ver os livros cadastrados.
Utilizando HTML, css e JavaScript vanilla para o front-end.
E para o Back-end utilizando java, Spring Boot e JdbcTemplate. 
Os dados são armazenados no  banco de dados H2.

## Como executar:

Back-End:
Abrindo o Livros/Back-end/individual no IntelliJ IDEA e clicando no botão de iniciação RUN.
A API ficará disponível em: http://localhost:8080

Front-End:
Abrindo a pasta Livros/Front-end no VS code
com o Live Server instalado, clique em Go Live.
Você será redirecionado a uma página funcional já integrada.

## Endpoints da API:

Listar livros: GET /livros
Retorna os livros cadastrados e seu gênero.

Listar gêneros: GET /livros/generos
Retorna os gêneros usados no campo de seleçt options do formulário.

Cadastrar livro: POST /livros
Utilizado no formulário
Exemplo de Json enviado:

```json

{
  "titulo": "O Hobbit",
  "autor": "J. R. R. Tolkien",
  "nota": 9.5,
  "fk_genero": 1,
  "dataLeitura": "2026-06-01",
  "formato": "Fisico",
  "reler": true
}

```

# Validações
O sistema verifica se:
Os campos obrigatórios foram preenchidos,a nota está entre 0 e 10 e se um gênero foi selecionado.
A validação é feita no front-end e também no back-end.

# Integração

O front-end utiliza a função fetch( ) para se comunicar com a API: fetch("http://localhost:8080/livros" )

O back-end possui CORS já configurado para permitir a comunicação com o front.

# Banco de dados:

Utilizei o H2 com duas tabelas:

livro: armazena os livros cadastrados.
genero: armazena os gêneros dos livros.

# Códigos HTTP:

200 OK: consulta realizada com sucesso.
201 Created: livro cadastrado com sucesso.
400 Bad Request: dados inválidos.