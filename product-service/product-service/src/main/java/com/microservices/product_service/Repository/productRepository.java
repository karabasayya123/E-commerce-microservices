package com.microservices.product_service.Repository;

import com.microservices.product_service.Entity.productEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface productRepository extends JpaRepository<productEntity,Long> {

}
