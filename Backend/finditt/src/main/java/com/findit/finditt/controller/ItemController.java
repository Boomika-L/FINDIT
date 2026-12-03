
package com.findit.finditt.controller;

import com.findit.finditt.dto.ItemRequest;
import com.findit.finditt.entity.Item;
import com.findit.finditt.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping("/add")
    public ResponseEntity<Item> addItem(
            @RequestBody ItemRequest request) {
        return ResponseEntity.ok(itemService.addItem(request));
    }

    @GetMapping("/all")
    public ResponseEntity<List<Item>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(
            @PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteItem(
            @PathVariable Long id) {
        return ResponseEntity.ok(itemService.deleteItem(id));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Item>> getItemsByStatus(
            @PathVariable String status) {
        return ResponseEntity.ok(
                itemService.getItemsByStatus(status.toUpperCase())
        );
    }

    @GetMapping("/search")
    public ResponseEntity<List<Item>> searchByTitle(
            @RequestParam String title) {
        return ResponseEntity.ok(
                itemService.searchByTitle(title)
        );
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Item>> getItemsByCategory(
            @PathVariable String category) {
        return ResponseEntity.ok(
                itemService.getItemsByCategory(category)
        );
    }

    @GetMapping("/location/{location}")
    public ResponseEntity<List<Item>> getItemsByLocation(
            @PathVariable String location) {
        return ResponseEntity.ok(
                itemService.getItemsByLocation(location)
        );
    }
    @GetMapping("/my-items")
    public ResponseEntity<List<Item>> getMyItems() {
        return ResponseEntity.ok(itemService.getMyItems());
    }
}
