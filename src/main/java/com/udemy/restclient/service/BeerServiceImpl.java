package com.udemy.restclient.service;

import com.udemy.restclient.model.Beer;
import com.udemy.restclient.model.BeerDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BeerServiceImpl implements BeerService {
    private final BeerRepository beerRepository;

    @Override
    public BeerDTO createBeer(BeerDTO beerDTO) {
        Beer beer = convertToEntity(beerDTO);
        Beer savedBeer = beerRepository.save(beer);
        return convertToDTO(savedBeer);
    }

    @Override
    public Optional<BeerDTO> getBeerById(UUID id) {
        return beerRepository.findById(id)
                .map(this::convertToDTO);
    }

    @Override
    public List<BeerDTO> getAllBeers() {
        return beerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<BeerDTO> updateBeer(UUID id, BeerDTO beerDTO) {
        return beerRepository.findById(id)
                .map(existingBeer -> {
                    existingBeer.setName(beerDTO.getName());
                    existingBeer.setStyle(beerDTO.getStyle());
                    existingBeer.setUpc(beerDTO.getUpc());
                    existingBeer.setPrice(beerDTO.getPrice());
                    existingBeer.setQuantityOnHand(beerDTO.getQuantityOnHand());
                    Beer updatedBeer = beerRepository.save(existingBeer);

                    log.info("Updated beer with ID: {}", id);

                    return convertToDTO(updatedBeer);
                });
    }

    @Override
    public boolean deleteBeer(UUID id) {
        if (beerRepository.existsById(id)) {
            beerRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Beer convertToEntity(BeerDTO dto) {
        return Beer.builder()
                .name(dto.getName())
                .style(dto.getStyle())
                .upc(dto.getUpc())
                .price(dto.getPrice())
                .quantityOnHand(dto.getQuantityOnHand())
                .build();
    }

    private BeerDTO convertToDTO(Beer beer) {
        return BeerDTO.builder()
                .id(beer.getId())
                .name(beer.getName())
                .style(beer.getStyle())
                .upc(beer.getUpc())
                .price(beer.getPrice())
                .quantityOnHand(beer.getQuantityOnHand())
                .createdDate(beer.getCreatedDate())
                .lastModifiedDate(beer.getLastModifiedDate())
                .build();
    }
}
