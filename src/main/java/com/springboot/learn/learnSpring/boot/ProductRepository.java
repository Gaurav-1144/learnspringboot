package com.springboot.learn.learnSpring.boot;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long>{

    Optional<ProductEntity> findByTitle(String title);

    Optional<ProductEntity> findByPrice(double price);

    Optional<ProductEntity> getByPriceAndTitle(double d, String string);

    Optional<ProductEntity> queryByPriceOrTitle(double d, String string);


    Optional<ProductEntity> readByTitleLike(String string);

    Optional<ProductEntity> findTop10ByTitle(String string);

    Optional<ProductEntity> findDistinctByTitle(String string);
    @Query("select e from ProductEntity e where e.title=?1 and e.sku=?2")
    Optional<ProductEntity> findByTitleAndSku(String title,String sku);

    List<ProductEntity> findBy(Sort Sortby);

}
