package com.p1h.barmateordersservice.repository;

import com.p1h.barmateordersservice.entity.ItemEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface ItemsRepository extends MongoRepository<ItemEntity, String> {
    Optional<ItemEntity> findByName(String name);
}
