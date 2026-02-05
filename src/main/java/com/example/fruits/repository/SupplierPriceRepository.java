package com.example.fruits.repository;

import com.example.fruits.entity.SupplierPrice;
import com.example.fruits.model.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SupplierPriceRepository extends JpaRepository<SupplierPrice, Long> {

    @Query("select p from SupplierPrice p where p.supplier.id = :supplierId and p.productType = :productType and :date between p.startDate and p.endDate")
    Optional<SupplierPrice> findActivePrice(@Param("supplierId") Long supplierId,
                                            @Param("productType") ProductType productType,
                                            @Param("date") LocalDate date);

    List<SupplierPrice> findBySupplierId(Long supplierId);
}
