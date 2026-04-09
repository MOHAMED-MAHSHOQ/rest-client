package com.udemy.restclient.client;

import com.udemy.restclient.model.BeerDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class BeerClient {
    private static final String BEER_PATH = "/api/v1/beers";
    private static final String BEER_BY_ID_PATH = "/api/v1/beers/{beerId}";
    private final RestClient restClient;

    public BeerDTO createBeer(BeerDTO newBeer) {

        ResponseEntity<BeerDTO> response = restClient
                .post()
                .uri(BEER_PATH)
                .contentType(MediaType.APPLICATION_JSON)
                .body(newBeer)
                .retrieve()
                .toEntity(BeerDTO.class);

        return response.getBody();
    }

    public BeerDTO getBeerById(UUID beerId) {
        try {
            return restClient
                    .get()
                    .uri(BEER_BY_ID_PATH, beerId)
                    .retrieve()
                    .body(BeerDTO.class);

        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }

    public List<BeerDTO> listBeers() {
        return restClient
                .get()
                .uri(BEER_PATH)
                .retrieve()
                .body(new ParameterizedTypeReference<List<BeerDTO>>() {});
    }

    public boolean updateBeer(UUID beerId, BeerDTO updatedBeer) {
        try {
            ResponseEntity<Void> response = restClient
                    .put()
                    .uri(BEER_BY_ID_PATH, beerId)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(updatedBeer)
                    .retrieve()
                    .toBodilessEntity();
            return response.getStatusCode().is2xxSuccessful();

        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }

    public boolean deleteBeer(UUID beerId) {
        try {
            restClient
                    .delete()
                    .uri(BEER_BY_ID_PATH, beerId)
                    .retrieve()
                    .toBodilessEntity();
            return true;

        } catch (HttpClientErrorException.NotFound e) {
            return false;
        }
    }

    public ResponseEntity<BeerDTO> getBeerByIdFullResponse(UUID beerId) {
        return restClient
                .get()
                .uri(BEER_BY_ID_PATH, beerId)
                .retrieve()
                .toEntity(BeerDTO.class);
    }
}
