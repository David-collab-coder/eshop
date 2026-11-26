package dev.code.shop;

import dev.code.shop.model.Category;
import dev.code.shop.model.Product;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.JsonTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.json.JsonContent;

import java.io.IOException;
import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@JsonTest
public class ProductJsonTest {
    @Autowired
    private JacksonTester<Product> jacksonTester;

    @Test
    public void productSerializeTest() throws IOException {
        Product product = new Product("Dell", Category.COMPUTER, BigDecimal.valueOf(200),"A good laptop");
        JsonContent<Product> written = jacksonTester.write(product);
        assertThat(written).isNotNull();
        assertThat(written).extractingJsonPathStringValue("$.productName").isEqualTo("Dell");
        assertThat(written).extractingJsonPathValue("$.category").isEqualTo("COMPUTER");
    }

    @Test
    void productDeserializeTest() throws Exception{
        String content= """
                {
                "productName": "Dell",
                "category": "COMPUTER",
                "price": 200,
                "description": "A good laptop"
                }
                """;

        Product product = jacksonTester.parseObject(content);
        assertThat(product.getProductName()).isEqualTo("Dell");
        assertThat(product.getCategory()).isEqualTo(Category.COMPUTER);
        assertThat(product.getPrice()).isEqualTo(BigDecimal.valueOf(200));
        assertThat(product.getDescription()).isEqualTo("A good laptop");
    }
}
