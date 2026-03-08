package br.com.vinicius.literalura.repository;

import br.com.vinicius.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;


public interface AutorRepository extends JpaRepository<Autor, Long> {

    List<Autor> findByAnoNascimentoLessThanEqual(Integer ano);
}