package com.watchcart.repository;

import com.watchcart.entity.Watch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface WatchRepository extends JpaRepository<Watch, Long> {

    List<Watch> findByFeaturedTrue();

    List<Watch> findByBrandContainingIgnoreCase(String brand);

    @Query("SELECT w FROM Watch w WHERE w.category.id = :categoryId")
    List<Watch> findByCategoryId(@Param("categoryId") Long categoryId);

    @Query("SELECT w FROM Watch w WHERE LOWER(w.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
           "OR LOWER(w.brand) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Watch> search(@Param("keyword") String keyword);
}
