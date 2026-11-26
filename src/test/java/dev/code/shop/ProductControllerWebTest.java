package dev.code.shop;

import dev.code.shop.model.Category;
import dev.code.shop.model.Product;
import dev.code.shop.service.ProductService;
import dev.code.shop.web.ProductController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(value = ProductController.class)
@AutoConfigureMockMvc
public class ProductControllerWebTest {

    @MockitoBean
    private ProductService productService;

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getAllProductsTest() throws Exception {
        when(productService.findAll())
                .thenReturn(List.of());

        mockMvc.perform(get("/products").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON)
                )
                .andExpect(content().string("[]"));
    }

    @Test
    void getProductsLoadedTest() throws Exception {
        Product product = new Product("HP", Category.COMPUTER, BigDecimal.valueOf(200),"A valuable product");
        when(productService.findAll())
                .thenReturn(List.of(product));
        mockMvc.perform(get("/products").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].productName").value("HP"))
                .andExpect(jsonPath("$[0].description").value("A valuable product"));
    }

    @Test
    void postProductEndpointTest() throws Exception{

        Product value = new Product("Lenovo", Category.COMPUTER, BigDecimal.valueOf(200), "A valuable product");
        when(productService.create(any(Product.class)))
                .thenReturn(value);
        String content = """
                {
                "productName": "Lenovo",
                "price": 200,
                "category": "COMPUTER",
                "description": "A valuable product"
                
                }
                """;
        mockMvc.perform(post("/products").contentType(MediaType.APPLICATION_JSON)
                        .content(content)
                )
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.productName").value("Lenovo"));

    }

    @Test
    void deleteProductEndpointTest() throws Exception{
        mockMvc.perform(delete("/products/" + UUID.randomUUID().toString()))
                .andExpect(status().isNoContent());
    }


    // utility method for serializing the product object
    private static String toJson(final Object o){
        try {
            return new ObjectMapper().writeValueAsString(o);
        } catch (JacksonException e) {
            throw new RuntimeException(e);
        }
    }
}
