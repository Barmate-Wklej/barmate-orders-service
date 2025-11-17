package com.p1h.barmateordersservice.service;

import com.p1h.barmateordersservice.entity.ItemEntity;
import com.p1h.barmateordersservice.model.ItemDto;
import com.p1h.barmateordersservice.model.OrderDto;
import com.p1h.barmateordersservice.repository.ItemsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ItemsService {
    private final ItemsRepository itemsRepository;

    public void save(ItemDto itemDto) {
        var entity = ItemEntity.builder()
                .name(itemDto.getName())
                .build();
        itemsRepository.save(entity);
    }

    public String switchAvailable(String name) {
        itemsRepository.findByName(name)
                .map(itemEntity -> itemEntity.toBuilder()
                        .available(!itemEntity.isAvailable())
                        .build())
                .ifPresent(itemsRepository::save);
        return name;
    }

    public List<ItemDto> getAllItems() {
        return itemsRepository.findAll().stream()
                .map(itemEntity -> ItemDto.builder()
                        .name(itemEntity.getName())
                        .available(itemEntity.isAvailable())
                        .build())
                .toList();
    }
}
