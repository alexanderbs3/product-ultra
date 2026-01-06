package br.leetjourney.productultra;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ProductUltraApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductUltraApplication.class, args);
    }

}
