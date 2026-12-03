
package com.findit.finditt.service;

import com.findit.finditt.dto.ItemRequest;
import com.findit.finditt.entity.Item;
import com.findit.finditt.repositoty.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;


    public Item addItem(ItemRequest request) {

        Item item = new Item();

        item.setTitle(request.getTitle());
        item.setDescription(request.getDescription());
        item.setCategory(request.getCategory());
        item.setLocation(request.getLocation());
        item.setDate(request.getDate());
        item.setStatus(request.getStatus());
        item.setImageUrl(request.getImageUrl());
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        item.setUserEmail(email);
        return itemRepository.save(item);
    }


    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }
    public Item getItemById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Item not found"));
    }

    public String deleteItem(Long id) {
        itemRepository.deleteById(id);
        return "Item deleted successfully";
    }



    public List<Item> getItemsByStatus(String status) {
        return itemRepository.findByStatus(status);
    }


    public List<Item> searchByTitle(String title) {
        return itemRepository.findByTitleContainingIgnoreCase(title);
    }


    public List<Item> getItemsByCategory(String category) {
        return itemRepository.findByCategoryIgnoreCase(category);
    }


    public List<Item> getItemsByLocation(String location) {
        return itemRepository.findByLocationContainingIgnoreCase(location);
    }
    public List<Item> getMyItems() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return itemRepository.findByUserEmail(email);
    }
}
