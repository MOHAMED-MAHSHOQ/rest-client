package com.udemy.restclient.service;

import com.udemy.restclient.model.BeerDTO;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BeerService {
    BeerDTO createBeer(BeerDTO beerDTO);

    Optional<BeerDTO> getBeerById(UUID id);

    List<BeerDTO> getAllBeers();

    Optional<BeerDTO> updateBeer(UUID id, BeerDTO beerDTO);

    boolean deleteBeer(UUID id);
}
