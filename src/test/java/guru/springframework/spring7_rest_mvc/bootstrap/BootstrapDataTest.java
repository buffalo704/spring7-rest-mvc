package guru.springframework.spring7_rest_mvc.bootstrap;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import guru.springframework.spring7_rest_mvc.repositories.BeerRepository;
import guru.springframework.spring7_rest_mvc.repositories.CustomerRepository;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class BootstrapDataTest {

    @Autowired
    BeerRepository beerRepository;
    
    @Autowired
    CustomerRepository customerRepository;

    BoostrapData bootstrapData;

    @BeforeEach
    void setUp() {
        bootstrapData = new BoostrapData(beerRepository, customerRepository);
    }

    @Test
    void Testrun () throws Exception {
        bootstrapData.run(null);

        assertThat(beerRepository.count()).isEqualTo(3);
        assertThat(customerRepository.count()).isEqualTo(3);
    }
}
