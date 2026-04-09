package com.udemy.restclient;

import com.udemy.restclient.client.BeerClient;
import com.udemy.restclient.model.BeerDTO;
import com.udemy.restclient.model.Beer;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.web.client.RestClient;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class BeerClientIntegrationTest {

    @LocalServerPort
    int port;

    BeerClient beerClient;

    static UUID createdBeerId;

    @BeforeEach
    void setUp() {
        RestClient testRestClient = RestClient.builder()
                .baseUrl("http://localhost:" + port)
                .build();

        beerClient = new BeerClient(testRestClient);
    }

    @Test
    @Order(1)
    @DisplayName("Integration Test 1: List Beers - Should return sample beers")
    void testListBeers() {
        List<BeerDTO> beers = beerClient.listBeers();

        System.out.println("Found " + beers.size() + " beers in database:");
        beers.forEach(b -> System.out.println("  - " + b.getName() + " (" + b.getStyle() + ")"));

        assertThat(beers).isNotNull();
        assertThat(beers).isNotEmpty();
        assertThat(beers.size()).isGreaterThanOrEqualTo(3);
    }

    @Test
    @Order(2)
    @DisplayName("Integration Test 2: Create Beer - Should persist and return ID")
    void testCreateBeer() {
        BeerDTO newBeer = BeerDTO.builder()
                .name("Test Brew Special Edition")
                .style(Beer.BeerStyle.PORTER)
                .upc("TEST-UPC-001")
                .price(new BigDecimal("14.99"))
                .quantityOnHand(50)
                .build();

        BeerDTO created = beerClient.createBeer(newBeer);

        createdBeerId = created.getId();

        System.out.println("Created beer: " + created.getName() + " with ID: " + createdBeerId);

        assertThat(created).isNotNull();
        assertThat(created.getId()).isNotNull();
        assertThat(created.getName()).isEqualTo("Test Brew Special Edition");
        assertThat(created.getCreatedDate()).isNotNull();
    }

    @Test
    @Order(3)
    @DisplayName("Integration Test 3: Get Beer By ID - Should find created beer")
    void testGetBeerById() {
        assertThat(createdBeerId).isNotNull();

        BeerDTO found = beerClient.getBeerById(createdBeerId);

        System.out.println("Found beer: " + found);

        assertThat(found).isNotNull();
        assertThat(found.getId()).isEqualTo(createdBeerId);
        assertThat(found.getName()).isEqualTo("Test Brew Special Edition");
    }

    @Test
    @Order(4)
    @DisplayName("Integration Test 4: Update Beer - Should update in database")
    void testUpdateBeer() {
        assertThat(createdBeerId).isNotNull();

        BeerDTO updatedBeer = BeerDTO.builder()
                .name("Test Brew Special Edition UPDATED")
                .style(Beer.BeerStyle.STOUT)
                .upc("TEST-UPC-001")
                .price(new BigDecimal("16.99"))
                .quantityOnHand(75)
                .build();

        boolean updateResult = beerClient.updateBeer(createdBeerId, updatedBeer);

        System.out.println("Update result: " + updateResult);
        assertThat(updateResult).isTrue();

        BeerDTO afterUpdate = beerClient.getBeerById(createdBeerId);
        assertThat(afterUpdate.getName()).isEqualTo("Test Brew Special Edition UPDATED");
        assertThat(afterUpdate.getStyle()).isEqualTo(Beer.BeerStyle.STOUT);
        assertThat(afterUpdate.getPrice()).isEqualByComparingTo("16.99");

        System.out.println("Verified updated name: " + afterUpdate.getName());
    }

    @Test
    @Order(5)
    @DisplayName("Integration Test 5: Delete Beer - Should remove from database")
    void testDeleteBeer() {
        assertThat(createdBeerId).isNotNull();

        boolean deleteResult = beerClient.deleteBeer(createdBeerId);

        System.out.println("Delete result: " + deleteResult);
        assertThat(deleteResult).isTrue();

        BeerDTO shouldBeNull = beerClient.getBeerById(createdBeerId);
        assertThat(shouldBeNull).isNull();

        System.out.println("Verified beer is deleted (returns null)");
    }

    @Test
    @Order(6)
    @DisplayName("Integration Test 6: Get Non-Existent Beer - Should return null")
    void testGetNonExistentBeer() {
        UUID randomId = UUID.randomUUID();

        BeerDTO result = beerClient.getBeerById(randomId);

        assertThat(result).isNull();
        System.out.println("✓ Non-existent beer correctly returned null");
    }
}

