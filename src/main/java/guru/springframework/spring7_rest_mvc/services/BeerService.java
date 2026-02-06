package guru.springframework.spring7_rest_mvc.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import guru.springframework.spring7_rest_mvc.model.BeerDTO;

public interface BeerService {

    List<BeerDTO> listBeers();

    Optional<BeerDTO> getBeerById(UUID id);

    BeerDTO saveNewBeer(BeerDTO beer);

    Optional<BeerDTO> updateBeerById(UUID beerId, BeerDTO beer);

    Boolean deleteByBeerId(UUID beerId);

    Optional<BeerDTO> patchBeerById(UUID beerId, BeerDTO beer);
}
