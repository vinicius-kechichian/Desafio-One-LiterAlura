package br.com.vinicius.literalura.service;

import org.springframework.web.client.RestTemplate;

public class ConsumoApi {

    private final String ENDERECO = "https://gutendex.com/books/?search=";

    public String obterDados(String busca) {
        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(ENDERECO + busca, String.class);
    }
}