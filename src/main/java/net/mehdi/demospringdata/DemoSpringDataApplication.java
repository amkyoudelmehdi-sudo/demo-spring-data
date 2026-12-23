package net.mehdi.demospringdata;

import net.mehdi.demospringdata.entities.Product;
import net.mehdi.demospringdata.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoSpringDataApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoSpringDataApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(new Product(null, "Computer", 3400, 2));
            productRepository.save(new Product(null, "Printer", 1200, 13));
            productRepository.save(Product.builder()
                    .name("Smart phone").price(1300).quantity(4).build());
            productRepository.findAll().forEach(System.out::println);
        };
    }
}