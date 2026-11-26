package dev.code.shop;

import dev.code.shop.model.Category;
import dev.code.shop.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@AutoConfigureRestTestClient
public class ProductControllerTest {

    @Autowired
    private RestTestClient restTestClient;

    @Test
    void findAllEndPointTest(){
        restTestClient.get()
                .uri("/products")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBody(Product[].class)
                .value(products -> {
                    assertThat(products).hasSize(0);
//                   assertThat(products).extracting(Product::getProductName).isEqualTo("Iphone");
                });
    }

    @Test
    void postEndPointTest(){
        restTestClient.post()
                .uri("/products")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .body(new Product("Iphone", Category.PHONE, BigDecimal.valueOf(100),"Valuable phone"))
                .exchange()
                .expectStatus().isCreated()
                .expectBody(Product.class);
    }

    @Test
    void getResourceEndPointTest(){
        restTestClient.get()
                .uri("/products/{name}","Iphone")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isNotFound();

    }
}
