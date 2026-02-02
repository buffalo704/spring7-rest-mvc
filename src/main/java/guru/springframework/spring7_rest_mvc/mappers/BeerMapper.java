package guru.springframework.spring7_rest_mvc.mappers;

import org.mapstruct.Mapper;

import guru.springframework.spring7_rest_mvc.entities.Beer;
import guru.springframework.spring7_rest_mvc.model.BeerDTO;

@Mapper
public interface BeerMapper {

    Beer beerDtoToBeer(BeerDTO dto);

    BeerDTO beerToBeerDto(Beer beer);
}
