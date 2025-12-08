package com.p1h.barmateordersservice.service;

import com.p1h.barmateordersservice.model.OrderView;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.streams.state.QueryableStoreTypes;
import org.apache.kafka.streams.state.ReadOnlyKeyValueStore;
import org.springframework.kafka.config.StreamsBuilderFactoryBean;
import org.springframework.kafka.streams.KafkaStreamsInteractiveQueryService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class StreamStoreService {
    private final StreamsBuilderFactoryBean factoryBean;
    private KafkaStreamsInteractiveQueryService queryService;

    @PostConstruct
    private void init() {
        this.queryService = new KafkaStreamsInteractiveQueryService(factoryBean);
    }

    public ReadOnlyKeyValueStore<String, OrderView> getOrdersStore() {
        return queryService.retrieveQueryableStore(
                "orders-store",
                QueryableStoreTypes.keyValueStore()
        );
    }

}
