package com.re.controller;

import com.re.entity.Item;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/items")
public class ItemController {
    // hard code giải quyết bài tập
    private List<Item> items = new ArrayList<>();

    @GetMapping("/{id}")
    public ResponseEntity<Item> getItemById(@PathVariable long id){
        Optional<Item> itemOptional = items.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();

        if(itemOptional.isPresent()){
            return ResponseEntity.ok(itemOptional.get());
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item newItem){
        items.add(newItem);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateItem(@PathVariable long id, @RequestBody Item updatedItem) {
        Optional<Item> itemOpt = items.stream().filter(i -> i.getId().equals(id)).findFirst();

        if (itemOpt.isPresent()) {
            Item existingItem = itemOpt.get();
            existingItem.setName(updatedItem.getName());
            existingItem.setQuantity(updatedItem.getQuantity());
            return ResponseEntity.ok(existingItem);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteItem(@PathVariable long id) {
        Optional<Item> itemOpt = items.stream().filter(i -> i.getId().equals(id)).findFirst();

        if (itemOpt.isPresent()) {
            items.remove(itemOpt.get());

            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}