package brief.product.config;
import org.springframework.boot.CommandLineRunner;
import brief.product.entity.Product;
import brief.product.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductInitializer {

    @Bean
    CommandLineRunner initializeProducts(ProductService productService){
        return args -> {
            Product product1 = productService
                    .createProduct(new Product(null, "Lait"));
            Product product2 = productService
                    .createProduct(new Product(null, "beurre"));


            System.out.println("Products initialized:");
            System.out.println("ID: " + product1.getId() + ", name: " + product1.getName());
            System.out.println("ID: " + product2.getId() + ", name: " + product2.getName());
        };
    }
}
