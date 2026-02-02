package guru.springframework.spring7_rest_mvc.bootstrap;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.UUID;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import guru.springframework.spring7_rest_mvc.entities.Beer;
import guru.springframework.spring7_rest_mvc.entities.Customer;
import guru.springframework.spring7_rest_mvc.model.BeerStyle;
import guru.springframework.spring7_rest_mvc.repositories.BeerRepository;
import guru.springframework.spring7_rest_mvc.repositories.CustomerRepository;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BoostrapData implements CommandLineRunner {
    private final BeerRepository beerRepository;
    private final CustomerRepository customerRepository;
    
    @Override
    public void run(String... args) throws Exception {
        loadBeerData();
        loadCustomerData();
    }

    private void loadBeerData() {
        if (beerRepository.count() > 0) {
            return;
        }

         Beer beer1 = Beer.builder()
            .beerName("Galaxy Cat")
            .beerStyle(BeerStyle.PALE_ALE)
            .upc("123456789012L")
            .quantityOnHand(394)
            .price(new BigDecimal("12.99"))
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build();

        Beer beer2 = Beer.builder()
            .beerName("Crank")
            .beerStyle(BeerStyle.PALE_ALE)
            .upc("123456789013L")
            .quantityOnHand(392)
            .price(new BigDecimal("11.99"))
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build();   

        Beer beer3 = Beer.builder()
            .beerName("Sunshine City")
            .beerStyle(BeerStyle.IPA)
            .upc("123456789014L")
            .quantityOnHand(144)
            .price(new BigDecimal("13.99"))
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build();

            beerRepository.saveAll(Arrays.asList(beer1, beer2, beer3));
    }

    private void loadCustomerData() {
        if (customerRepository.count() > 0) {
            return;
        }

        Customer customer1 = Customer.builder()
                .customerName("John Doe")
                .version(1)
                .createdDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .build();

        Customer customer2 = Customer.builder()
                .customerName("Jane Smith")
                .version(1)
                .createdDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .build();

        Customer customer3 = Customer.builder()
                .customerName("Alice Johnson")
                .version(1)
                .createdDate(LocalDateTime.now())
                .updateDate(LocalDateTime.now())
                .build();

                customerRepository.saveAll(Arrays.asList(customer1, customer2, customer3));
    }
}
