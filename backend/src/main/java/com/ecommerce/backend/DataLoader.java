package com.ecommerce.backend;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.ecommerce.backend.model.Category;
import com.ecommerce.backend.repository.CategoryRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(CategoryRepository categoryRepository) {
        return args -> {

            if (categoryRepository.count() == 0) {

                Category c1 = new Category();
                c1.setName("Electronics");

                Category c2 = new Category();
                c2.setName("Fashion");

                Category c3 = new Category();
                c3.setName("Mobiles");

                Category c4 = new Category();
                c4.setName("Home Appliances");

                Category c5 = new Category();
                c5.setName("Books");

                categoryRepository.save(c1);
                categoryRepository.save(c2);
                categoryRepository.save(c3);
                categoryRepository.save(c4);
                categoryRepository.save(c5);

                System.out.println("✅ Default Categories Inserted");
            }
        };
    }
}