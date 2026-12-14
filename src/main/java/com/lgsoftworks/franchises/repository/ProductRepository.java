package com.lgsoftworks.franchises.repository;

import com.lgsoftworks.franchises.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByIdAndBranchId(Long id, Long branchId);

    @Query(nativeQuery = true, value = """
            SELECT branchId, branchName, productId, productName, stock
            FROM (
                SELECT b.id   AS branchId,
                       b.name AS branchName,
                       p.id   AS productId,
                       p.name AS productName,
                       p.stock AS stock,
                       ROW_NUMBER() OVER (PARTITION BY b.id ORDER BY p.stock DESC, p.name, p.id) AS position
                FROM branch b
                JOIN product p ON p.branch_id = b.id
                WHERE b.franchise_id = :franchiseId
            ) ranked
            WHERE position = 1
            ORDER BY branchName
            """)
    List<TopStockView> findTopStockByFranchiseId(@Param("franchiseId") Long franchiseId);

}
