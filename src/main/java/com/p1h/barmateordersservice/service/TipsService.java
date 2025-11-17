package com.p1h.barmateordersservice.service;

import com.p1h.barmateordersservice.entity.TipEntity;
import com.p1h.barmateordersservice.model.TipDto;
import com.p1h.barmateordersservice.repository.TipsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TipsService {
    private final TipsRepository tipsRepository;
    private final OrdersService ordersService;

    public void save(TipDto tipDto) {
        var entity = TipEntity.builder()
                .orderId(tipDto.getOrderId())
                .username(tipDto.getUsername())
                .amount(tipDto.getAmount())
                .build();
        tipsRepository.save(entity);
        ordersService.switchTipped(tipDto.getOrderId());
    }
}
