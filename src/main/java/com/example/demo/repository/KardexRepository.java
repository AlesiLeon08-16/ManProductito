package com.example.demo.repository;

import com.example.demo.entity.Kardex;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface KardexRepository extends JpaRepository<Kardex, Integer> {
    List<Kardex> findByCodiProdOrderByCodiKardAsc(Integer codiProd);

    @Query("SELECT k FROM Kardex k WHERE k.codiKard = " +
            "(SELECT MAX(k2.codiKard) FROM Kardex k2 WHERE k2.codiProd = k.codiProd)")
    List<Kardex> findUltimoSaldoPorProducto();
}