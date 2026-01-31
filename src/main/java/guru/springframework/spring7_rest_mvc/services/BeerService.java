package guru.springframework.spring7_rest_mvc.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import guru.springframework.spring7_rest_mvc.model.Beer;

public interface BeerService {

    List<Beer> listBeers();

    Optional<Beer> getBeerById(UUID id);

    Beer saveNewBeer(Beer beer);

    void updateBeerById(UUID beerId, Beer beer);

    void deleteByBeerId(UUID beerId);

    void patchBeerById(UUID beerId, Beer beer);
}
