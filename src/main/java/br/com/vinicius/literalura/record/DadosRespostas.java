package br.com.vinicius.literalura.record;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosRespostas(
        Integer count,
        List<DadosLivros> results
) {}