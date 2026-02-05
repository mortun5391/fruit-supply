package com.example.fruits.config;

import com.example.fruits.entity.Supplier;
import com.example.fruits.entity.SupplierPrice;
import com.example.fruits.model.ProductType;
import com.example.fruits.repository.SupplierPriceRepository;
import com.example.fruits.repository.SupplierRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedData(SupplierRepository supplierRepository, SupplierPriceRepository priceRepository) {
        return args -> {
            if (supplierRepository.count() > 0) {
                return;
            }

            Supplier s1 = supplierRepository.save(new Supplier("FreshFruits"));
            Supplier s2 = supplierRepository.save(new Supplier("EcoGarden"));
            Supplier s3 = supplierRepository.save(new Supplier("OrchardPlus"));

            LocalDate start = LocalDate.now().minusDays(10);
            LocalDate end = LocalDate.now().plusMonths(1);

            List<SupplierPrice> prices = List.of(
                    new SupplierPrice(s1, ProductType.APPLE_GALA, BigDecimal.valueOf(2.5), start, end),
                    new SupplierPrice(s1, ProductType.APPLE_GOLDEN, BigDecimal.valueOf(2.7), start, end),
                    new SupplierPrice(s1, ProductType.PEAR_CONFERENCE, BigDecimal.valueOf(3.1), start, end),
                    new SupplierPrice(s1, ProductType.PEAR_WILLIAMS, BigDecimal.valueOf(3.3), start, end),

                    new SupplierPrice(s2, ProductType.APPLE_GALA, BigDecimal.valueOf(2.4), start, end),
                    new SupplierPrice(s2, ProductType.APPLE_GOLDEN, BigDecimal.valueOf(2.8), start, end),
                    new SupplierPrice(s2, ProductType.PEAR_CONFERENCE, BigDecimal.valueOf(3.0), start, end),
                    new SupplierPrice(s2, ProductType.PEAR_WILLIAMS, BigDecimal.valueOf(3.2), start, end),

                    new SupplierPrice(s3, ProductType.APPLE_GALA, BigDecimal.valueOf(2.6), start, end),
                    new SupplierPrice(s3, ProductType.APPLE_GOLDEN, BigDecimal.valueOf(2.9), start, end),
                    new SupplierPrice(s3, ProductType.PEAR_CONFERENCE, BigDecimal.valueOf(3.05), start, end),
                    new SupplierPrice(s3, ProductType.PEAR_WILLIAMS, BigDecimal.valueOf(3.25), start, end)
            );

            priceRepository.saveAll(prices);
        };
    }
}
