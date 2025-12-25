package com.microservices.cart_service.Repository;

import com.microservices.cart_service.Entity.CartEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CartRepository extends JpaRepository<CartEntity,Long> {

    List<CartEntity> findByUserId(Long userId);

    void deleteByUserId(Long userId);


//    @Modifying
//    @Query("DELETE FROM Cart c WHERE c.user.id = :userId")
//    void deleteByUserId(@Param("userId") Long userId);
}
