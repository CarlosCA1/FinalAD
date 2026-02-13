package org.example.service;

import org.example.model.Serie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;

@Service
public class ConexionService {

    @Autowired
    private RestTemplate restTemplate;


    private static final String POSTGRES_BASE_URL_SERIES = "http://localhost:8082/postgres/series";



    public List<Serie> getAllSeries() {
        try {
            String url = POSTGRES_BASE_URL_SERIES;
            ResponseEntity<List<Serie>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Serie>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Serie getSerieById(Long id) {
        try {
            String url = POSTGRES_BASE_URL_SERIES + "/" + id;
            ResponseEntity<Serie> response = restTemplate.exchange(
                    url, HttpMethod.GET, null, Serie.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro: " + e.getMessage());
            return null;
        }
    }

    public List<Serie> getSerieByTitulo(String titulo) {
        try {
            String url = POSTGRES_BASE_URL_SERIES + "/titulo/" + titulo;
            ResponseEntity<List<Serie>> response = restTemplate.exchange(
                    url, HttpMethod.GET, null,
                    new ParameterizedTypeReference<List<Serie>>() {}
            );
            return response.getBody() != null ? response.getBody() : Collections.emptyList();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Serie createSerie(Serie serie) {
        try {
            String url = POSTGRES_BASE_URL_SERIES;
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            HttpEntity<Serie> request = new HttpEntity<>(serie, headers);

            ResponseEntity<Serie> response = restTemplate.exchange(
                    url, HttpMethod.POST, request, Serie.class
            );
            return response.getBody();
        } catch (HttpClientErrorException e) {
            System.out.println("Erro xenerico: " + e.getMessage());
            return null;
        }
    }


    public boolean deleteSerieById(Long id) {
        try {
            String url = POSTGRES_BASE_URL_SERIES + "/" + id;
            restTemplate.exchange(url, HttpMethod.DELETE, null, Void.class);
            return true;
        } catch (HttpClientErrorException e) {
            System.out.println("Mensaxe xenerica " + e.getMessage());
            return false;
        }
    }

}
