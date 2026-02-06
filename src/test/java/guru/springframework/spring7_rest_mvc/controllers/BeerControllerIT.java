package guru.springframework.spring7_rest_mvc.controllers;

import guru.springframework.spring7_rest_mvc.entities.Beer;
import guru.springframework.spring7_rest_mvc.mappers.BeerMapper;
import guru.springframework.spring7_rest_mvc.model.BeerDTO;
import guru.springframework.spring7_rest_mvc.repositories.BeerRepository;
import jakarta.transaction.Transactional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.hamcrest.Matchers.is;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
public class BeerControllerIT {
  @Autowired
  BeerController beerController;

  @Autowired
  BeerRepository beerRepository;

  @Autowired
  BeerMapper beerMapper;

  @Autowired
  ObjectMapper objectMapper;

  @Autowired
  WebApplicationContext wac;

  MockMvc mockMvc;

  @BeforeEach
  void setUp() {
    mockMvc = MockMvcBuilders.webAppContextSetup(wac).build();
  }

  @Test
  void testPatchBeerBadName() throws Exception {
    Beer beer = beerRepository.findAll().get(0);

    Map<String, Object> beerMap = new HashMap<>();
    beerMap.put("beerName", "New Name 123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890123456789012345678901234567890"); // too long name

    MvcResult result = mockMvc.perform(patch(BeerController.BEER_PATH_ID, beer.getId())
        .contentType(MediaType.APPLICATION_JSON)
                    .accept(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(beerMap)))
        .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.length()", is(1)))
                    .andReturn();

      System.out.println(result.getResponse().getContentAsString());
  }

  @Test
  void testDeleteNotFound() {
    assertThrows(NotFoundException.class, () -> {
      beerController.deleteByBeerId(UUID.randomUUID());
    });
  }

  @Rollback
  @Transactional
  @Test
  void testDeleteBeerByIdFound() {
    Beer beer = beerRepository.findAll().get(0);

    ResponseEntity<?> responseEntity = beerController.deleteByBeerId(beer.getId());
    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(204));

    assertThat(beerRepository.findById(beer.getId()).isEmpty());
  }

  @Test
  void testUpdateNotFound() {
    assertThrows(NotFoundException.class, () -> {
      beerController.updateBeerById(UUID.randomUUID(), BeerDTO.builder().build());
    });
  }

  @Rollback
  @Transactional
  @Test
  void testUpdateExistingBeer() {
    Beer beer = beerRepository.findAll().get(0);
    BeerDTO beerDTO = beerMapper.beerToBeerDto(beer);
    beerDTO.setId(null);
    beerDTO.setVersion(null);
    final String beerName = "Updated Beer Name";
    beerDTO.setBeerName(beerName);

    ResponseEntity<?> responseEntity = beerController.updateBeerById(beer.getId(), beerDTO);

    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(204));

    Beer updatedBeer = beerRepository.findById(beer.getId()).get();
    assertThat(updatedBeer.getBeerName()).isEqualTo(beerName);
  }

  @Rollback
  @Transactional
  @Test
  void testSaveNewBeer() {
    BeerDTO beerDTO = BeerDTO.builder()
            .beerName("New Beer")
            .build();

    ResponseEntity responseEntity = beerController.handlePost(beerDTO);

    assertThat(responseEntity.getStatusCode()).isEqualTo(HttpStatusCode.valueOf(201));
    assertThat(responseEntity.getHeaders().getLocation()).isNotNull();
  }

  @Test
  void testBeerIdNotFound() {
    assertThrows(NotFoundException.class, () -> {
      beerController.getBeerById(UUID.randomUUID());
    });
  }

  @Test
  void testGetById() {
    Beer beer = beerRepository.findAll().get(0);
    BeerDTO dto = beerController.getBeerById(beer.getId());

    assertThat(dto).isNotNull();
  }

  @Test
  void testListBeers() {
    List<BeerDTO> dtos = beerController.listBeers();

    assertThat(dtos.size()).isEqualTo(3);
  }

  @Rollback
  @Transactional
  @Test
  void testEmptyList() {
    beerRepository.deleteAll();
    List<BeerDTO> dtos = beerController.listBeers();

    assertThat(dtos.size()).isEqualTo(0);
  }
}
