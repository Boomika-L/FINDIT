
package com.findit.finditt.service;

import com.findit.finditt.dto.ItemRequest;
import com.findit.finditt.entity.Item;
import com.findit.finditt.repositoty.ItemRepository;
import lombok.RequiredArgsConstructor;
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
}
