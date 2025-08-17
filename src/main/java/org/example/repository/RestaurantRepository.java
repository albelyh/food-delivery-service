package org.example.repository;


import org.example.domain.Restaurant;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    @Query("select r from Restaurant r where r.address.country = :country and r.address.city = :city and r.address.street = :street and r.address.building = :building")
    Optional<Restaurant> findRestaurantByAddress(
            @Param("country")String country,
            @Param("city")String city,
            @Param("street")String street,
            @Param("building")Integer building
    );
}
