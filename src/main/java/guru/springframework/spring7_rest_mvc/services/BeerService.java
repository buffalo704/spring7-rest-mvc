package guru.springframework.spring7_rest_mvc.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import guru.springframework.spring7_rest_mvc.model.BeerDTO;

public interface BeerService {

    List<BeerDTO> listBeers();

    Optional<BeerDTO> getBeerById(UUID id);

    BeerDTO saveNewBeer(BeerDTO beer);

    void updateBeerById(UUID beerId, BeerDTO beer);

    void deleteByBeerId(UUID beerId);

    void patchBeerById(UUID beerId, BeerDTO beer);
}
