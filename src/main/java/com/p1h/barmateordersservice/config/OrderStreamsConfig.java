package com.p1h.barmateordersservice.config;

import com.p1h.barmate.*;
import com.p1h.barmateordersservice.mappers.OrderMapper;
import com.p1h.barmateordersservice.model.OrderView;
import io.confluent.kafka.serializers.KafkaAvroDeserializerConfig;
import io.confluent.kafka.streams.serdes.avro.SpecificAvroSerde;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.config.TopicConfig;
import org.apache.kafka.common.serialization.Serde;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.common.utils.Bytes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.*;
import org.apache.kafka.streams.state.KeyValueStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.support.serializer.JsonSerde;

import java.util.ArrayList;
import java.util.Map;

@Configuration
@EnableKafkaStreams
public class OrderStreamsConfig {

    @Value("${spring.kafka.streams.bootstrap-servers}")
    String bootstrapServers;

    @Value("${spring.kafka.streams.properties.schema.registry.url}")
    String schemaRegistryUrl;

    @Value("${topics.topic-created}")
    String createdTopic;

    @Value("${topics.topic-ready}")
    String readyTopic;

    @Value("${topics.topic-delivered}")
    String deliveredTopic;

    @Value("${topics.topic-cancel}")
    String cancelTopic;

    @Value("${topics.topic-tip}")
    String tipTopic;


    @Bean
    public NewTopic orderCreatedTopic() {
        return TopicBuilder
                .name(createdTopic)
                .replicas(1)
                .partitions(1)
//                .config(TopicConfig.RETENTION_MS_CONFIG, Integer.toString(defaultRetention))
                .build();
    }

    @Bean
    public NewTopic orderCancelTopic() {
        return TopicBuilder
                .name(cancelTopic)
                .replicas(1)
                .partitions(1)
//                .config(TopicConfig.RETENTION_MS_CONFIG, Integer.toString(defaultRetention))
                .build();
    }

    @Bean
    public NewTopic orderReadyTopic() {
        return TopicBuilder
                .name(readyTopic)
                .replicas(1)
                .partitions(1)
//                .config(TopicConfig.RETENTION_MS_CONFIG, Integer.toString(defaultRetention))
                .build();
    }

    @Bean
    public NewTopic orderDeliveredTopic() {
        return TopicBuilder
                .name(deliveredTopic)
                .replicas(1)
                .partitions(1)
//                .config(TopicConfig.RETENTION_MS_CONFIG, Integer.toString(defaultRetention))
                .build();
    }

    @Bean
    public NewTopic orderTipTopic() {
        return TopicBuilder
                .name(tipTopic)
                .replicas(1)
                .partitions(1)
//                .config(TopicConfig.RETENTION_MS_CONFIG, Integer.toString(defaultRetention))
                .build();
    }

    private Map<String, Object> serdeConfig() {
        return Map.of(KafkaAvroDeserializerConfig.SCHEMA_REGISTRY_URL_CONFIG, schemaRegistryUrl);
    }

    @Bean
    public KStream<String, OrderView> ordersStream(StreamsBuilder builder,
                                                   SpecificAvroSerde<Order> orderSerde,
                                                   SpecificAvroSerde<OrderReady> orderReadySerde,
                                                   SpecificAvroSerde<OrderDelivered> orderDeliveredSerde,
                                                   SpecificAvroSerde<OrderCancel> orderCancelSerde,
                                                   SpecificAvroSerde<Tip> orderTipSerde) {

        // Building stream from topics (consuming and deserializing objects)
        KStream<String, Order> created = builder
                .stream(createdTopic, Consumed.with(Serdes.String(), orderSerde));
        KStream<String, OrderReady> ready = builder
                .stream(readyTopic, Consumed.with(Serdes.String(), orderReadySerde));
        KStream<String, OrderDelivered> delivered = builder
                .stream(deliveredTopic, Consumed.with(Serdes.String(), orderDeliveredSerde));
        KStream<String, OrderCancel> cancelled = builder
                .stream(cancelTopic, Consumed.with(Serdes.String(), orderCancelSerde));
        KStream<String, Tip> tip = builder
                .stream(tipTopic, Consumed.with(Serdes.String(), orderTipSerde));


        // Map events to unified OrderView (the Materialized View stored in kafka DB)
        KStream<String, OrderView> createdViews = created
                .mapValues(OrderMapper::avroOrderToOrderView);
        KStream<String, OrderView> readyViews = ready
                .mapValues(OrderMapper::avroOrderReadyToOrderView);
        KStream<String, OrderView> deliveredViews = delivered
                .mapValues(OrderMapper::avroOrderDeliveredToOrderView);
        KStream<String, OrderView> canceledViews = cancelled
                .mapValues(OrderMapper::avroOrderCancelToOrderView);
        KStream<String, OrderView> tipViews = tip
                .mapValues(OrderMapper::avroTipToOrderView);

        // Merge all partial views into one stream
        KStream<String, OrderView> merged = createdViews
                .merge(readyViews)
                .merge(deliveredViews)
                .merge(canceledViews)
                .merge(tipViews);

        // Group messages by key
        KGroupedStream<String, OrderView> grouped = merged
                .groupByKey(Grouped.with(Serdes.String(), orderViewSerde()));

        // Aggregate into materialized KTable (state store)
        KTable<String, OrderView> ordersTable = grouped.aggregate(
                // initialize empty object
                OrderView::new,
                // aggregator: for each new partial OrderView, merge into current OrderView
                (orderId, newPartial, current) -> mergeOrderStates(current, newPartial),
                Materialized.<String, OrderView, KeyValueStore<Bytes, byte[]>>as("orders-store")
                        .withKeySerde(Serdes.String())
                        .withValueSerde(orderViewSerde())
        );

        ordersTable.toStream()
                .to("orders.views", Produced.with(Serdes.String(), orderViewSerde()));

        return merged;
    }

    private OrderView mergeOrderStates(OrderView oldState, OrderView newState) {
        if (oldState == null) return newState;
        if (newState == null) return oldState;
        OrderView merged = new OrderView();
        merged.setOrderId(newState.getOrderId() != null ? newState.getOrderId() : oldState.getOrderId());
        merged.setSeatId(newState.getSeatId() != null ? newState.getSeatId() : oldState.getSeatId());
        merged.setUsername(newState.getUsername() != null ? newState.getUsername() : oldState.getUsername());
        merged.setItems(newState.getItems() != null ? new ArrayList<>(newState.getItems()) : (oldState.getItems() != null ? new ArrayList<>(oldState.getItems()) : null));
        merged.setOrderStatus(newState.getOrderStatus() != null ? newState.getOrderStatus() : oldState.getOrderStatus());
        merged.setTipped(newState.getTipped() != null ? newState.getTipped() : oldState.getTipped());
        merged.setCreatedAt(oldState.getCreatedAt() != null ? oldState.getCreatedAt() : newState.getCreatedAt());
        return merged;
    }

    @Bean
    public SpecificAvroSerde<Order> orderSerde() {
        var serde = new SpecificAvroSerde<Order>();
        serde.configure(serdeConfig(), false);
        return serde;
    }

    @Bean
    public SpecificAvroSerde<OrderReady> orderReadySerde() {
        var serde = new SpecificAvroSerde<OrderReady>();
        serde.configure(serdeConfig(), false);
        return serde;
    }

    @Bean
    public SpecificAvroSerde<OrderDelivered> orderDeliveredSerde() {
        var serde = new SpecificAvroSerde<OrderDelivered>();
        serde.configure(serdeConfig(), false);
        return serde;
    }

    @Bean
    public SpecificAvroSerde<OrderCancel> orderCancelSerde() {
        var serde = new SpecificAvroSerde<OrderCancel>();
        serde.configure(serdeConfig(), false);
        return serde;
    }

    @Bean
    public SpecificAvroSerde<Tip> orderTipSerde() {
        var serde = new SpecificAvroSerde<Tip>();
        serde.configure(serdeConfig(), false);
        return serde;
    }

    @Bean
    public Serde<OrderView> orderViewSerde() {
        return new JsonSerde<>(OrderView.class);
    }
}
