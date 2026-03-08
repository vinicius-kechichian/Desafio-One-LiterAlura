package br.com.vinicius.literalura.repository;

import br.com.vinicius.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {
    // Listar todos os livros (já vem por padrão com findAll())

    // Filtrar por idioma
    long countByIdioma(String idioma);
    List<Livro> findByIdioma(String idioma);
}