package net.aitoulahyan.inventoryservice;

import net.aitoulahyan.inventoryservice.entities.Product;
import net.aitoulahyan.inventoryservice.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.UUID;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ProductRepository productRepository){
        return args ->{
            productRepository.save(Product.builder()
                            .id(UUID.randomUUID().toString())
                    .name("Computer")
                    .price(23000)
                    .quantity(12)
                    .build()
            );
            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("Print")
                    .price(12000)
                    .quantity(10)
                    .build()
            );
            productRepository.save(Product.builder()
                    .id(UUID.randomUUID().toString())
                    .name("SmartPhone")
                    .price(4000)
                    .quantity(6)
                    .build()
            );
        };
    }



}
