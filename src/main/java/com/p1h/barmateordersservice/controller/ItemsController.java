package com.p1h.barmateordersservice.controller;

import com.p1h.barmateordersservice.model.ItemDto;
import com.p1h.barmateordersservice.service.ItemsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/items")
public class ItemsController {
    private final ItemsService itemsService;

    @PostMapping("/add")
    public ResponseEntity<ItemDto> addItem(@RequestBody ItemDto itemDto) {
        itemsService.save(itemDto);
        return ResponseEntity.ok(itemDto);
    }

    @PostMapping("/switchAvailable")
    public ResponseEntity<String> switchAvailable(@RequestBody ItemDto itemDto) {
        var itemName = itemsService.switchAvailable(itemDto.getName());
        return ResponseEntity.ok(itemName);
    }

    @GetMapping
    public ResponseEntity<List<ItemDto>> switchAvailable() {
        var items = itemsService.getAllItems();
        return ResponseEntity.ok(items);
    }

}