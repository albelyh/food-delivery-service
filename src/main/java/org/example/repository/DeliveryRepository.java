package org.example.repository;

import org.example.domain.DeliveryZone;
import org.example.domain.Menu;
import org.example.domain.Restaurant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DeliveryRepository extends JpaRepository<DeliveryZone, Long> {

    Page<DeliveryZone> findByRestaurant_Id(Long restaurantId, Pageable pageable);

}
