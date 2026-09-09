package com.projeto.individual;


import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.web.bind.annotation.*;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;

@RestController
@RequestMapping("/livros")
@CrossOrigin
public class LivroController {

    private final JdbcTemplate jdbcTemplate;

    public LivroController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping
    public ResponseEntity<List<Livro>> listarLivros() {

        String sql = "SELECT l.*, g.nome AS nome_genero FROM livro l JOIN genero g ON l.fk_genero = g.id_genero";
        List<Livro> livros = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Livro.class));

        return ResponseEntity.status(200).body(livros);
    }

    @GetMapping("/generos")
    public ResponseEntity<List<Genero>> listarGeneros() {
        String sql = "SELECT * FROM genero";
        List<Genero> generos = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(Genero.class));
        return ResponseEntity.ok(generos);
    }

    @PostMapping
    public ResponseEntity<Livro> criarLivro(@RequestBody Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank() ||
                livro.getAutor() == null || livro.getAutor().isBlank() ||
                livro.getDataLeitura() == null || livro.getDataLeitura().isBlank() ||
                livro.getNota() == null || livro.getNota() < 0 || livro.getNota() > 10 ||
                livro.getFk_genero() == null ||
                livro.getFormato() == null || livro.getFormato().isBlank() ||
                livro.getReler() == null) {

            return ResponseEntity.status(400).build();
        }

        String sql = "INSERT INTO livro (titulo, autor, nota, fk_genero, data_leitura, formato, reler) VALUES (?, ?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(con -> {
            PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setDouble(3, livro.getNota());
            ps.setInt(4, livro.getFk_genero());
            ps.setString(5, livro.getDataLeitura());
            ps.setString(6, livro.getFormato());
            ps.setBoolean(7, livro.getReler());
            return ps;
        }, keyHolder);

        Integer idGerado = keyHolder.getKeyAs(Integer.class);
        livro.setId_livro(idGerado);

        return ResponseEntity.status(201).body(livro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Livro> deletarLivro(@PathVariable Integer id) {
        String sql = "DELETE FROM livro WHERE id_livro = ?";
        jdbcTemplate.update(sql, id);
        return ResponseEntity.status(200).body(null);
    }
}
