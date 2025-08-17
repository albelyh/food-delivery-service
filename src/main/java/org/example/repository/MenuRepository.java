package org.example.repository;

import org.example.domain.Menu;
import org.example.dto.MenuResponseDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MenuRepository extends JpaRepository<Menu, Long> {

    List<Menu> findByRestaurantsId(Long restaurantId);

    boolean existsByNameDishAndRestaurantsId(String nameDish, Long restaurantId);



}
