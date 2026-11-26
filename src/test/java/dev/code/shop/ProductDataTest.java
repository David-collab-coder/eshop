package dev.code.shop;

import dev.code.shop.model.Category;
import dev.code.shop.model.Product;
import dev.code.shop.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ProductDataTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void addProductEndpointTest() throws Exception{

        Product product = new Product("Lenovo", Category.COMPUTER, BigDecimal.valueOf(200),"Valuable product");
        entityManager.persist(product);
        entityManager.flush();
        entityManager.clear(); // clear cache
        Optional<Product> lenovo = productRepository.findByProductName("Lenovo");
        assertThat(lenovo.isPresent()).isTrue();
    }
    @Test
    void productsSavedTest(){
        Product product = new Product("Dell",Category.COMPUTER,BigDecimal.valueOf(100),"Better option");
        Product product2 = new Product("Lenovo",Category.COMPUTER,BigDecimal.valueOf(100),"Best option");
        entityManager.persist(product);
        entityManager.persist(product2);

        List<Product> all = productRepository.findAll();

        assertThat(all.size()).isEqualTo(2);
        assertThat(all).contains(product);
        assertThat(all).contains(product2);
        assertThat(all.getFirst().getPrice().equals(BigDecimal.valueOf(100)));
    }

    @Test
    void productSavedAndDeleted(){
        Product product = new Product("Lenovo",Category.COMPUTER,BigDecimal.valueOf(100),"Best option");
        entityManager.persist(product);
        entityManager.flush();
        Optional<Product> lenovo = productRepository.findByProductName("Lenovo");
        assertThat(lenovo.isPresent()).isTrue();
        //clearing entity
        entityManager.remove(product);
        Optional<Product> lenovo1 = productRepository.findByProductName("Lenovo");
        assertThat(lenovo1.isPresent()).isFalse();
    }
}
