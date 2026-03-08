package br.com.vinicius.literalura.model;

import br.com.vinicius.literalura.record.DadosLivros;
import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String idioma;
    private Integer numeroDownloads;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Livro() {}

    public Livro(DadosLivros dados) {
        this.titulo = dados.titulo();

        if (dados.idiomas() != null && !dados.idiomas().isEmpty()) {
            this.idioma = dados.idiomas().get(0);
        }

        this.numeroDownloads = dados.numeroDownloads();
    }

    // ===== GETTERS E SETTERS =====

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public Integer getNumeroDownloads() {
        return numeroDownloads;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public void setNumeroDownloads(Integer numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return """
                Livro:
                Título: %s
                Autor: %s
                Idioma: %s
                Downloads: %d
                """.formatted(
                titulo,
                autor != null ? autor.getNome() : "Desconhecido",
                idioma,
                numeroDownloads
        );
    }
}