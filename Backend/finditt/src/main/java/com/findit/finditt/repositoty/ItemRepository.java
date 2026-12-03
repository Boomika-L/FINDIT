
package com.findit.finditt.repositoty;

import com.findit.finditt.entity.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {
    List<Item> findByStatus(String status);

    List<Item> findByTitleContainingIgnoreCase(String title);

    List<Item> findByCategoryIgnoreCase(String category);

    List<Item> findByLocationContainingIgnoreCase(String location);
    List<Item> findByUserEmail(String userEmail);




}
