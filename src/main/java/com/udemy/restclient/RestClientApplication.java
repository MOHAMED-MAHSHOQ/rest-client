package com.udemy.restclient;

import com.udemy.restclient.model.Beer;
import com.udemy.restclient.service.BeerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class RestClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestClientApplication.class, args);
    }

    @Bean
    public CommandLineRunner loadSampleData(BeerRepository beerRepository) {
        return args -> {
            if (beerRepository.count() == 0) {

                beerRepository.save(Beer.builder()
                        .name("Galaxy Cat")
                        .style(Beer.BeerStyle.PALE_ALE)
                        .upc("12356")
                        .price(new BigDecimal("12.99"))
                        .quantityOnHand(122)
                        .build());

                beerRepository.save(Beer.builder()
                        .name("Crank Works Lager")
                        .style(Beer.BeerStyle.LAGER)
                        .upc("12356222")
                        .price(new BigDecimal("11.99"))
                        .quantityOnHand(392)
                        .build());

                beerRepository.save(Beer.builder()
                        .name("Sunshine City IPA")
                        .style(Beer.BeerStyle.IPA)
                        .upc("12356777")
                        .price(new BigDecimal("13.99"))
                        .quantityOnHand(144)
                        .build());
            }
        };
    }

}
