package com.p1h.barmateordersservice.repository;

import com.p1h.barmateordersservice.entity.TipEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TipsRepository extends MongoRepository<TipEntity, String> {

}
