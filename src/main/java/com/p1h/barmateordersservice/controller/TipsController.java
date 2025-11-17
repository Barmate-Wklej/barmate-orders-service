package com.p1h.barmateordersservice.controller;

import com.p1h.barmateordersservice.model.TipDto;
import com.p1h.barmateordersservice.service.TipsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tips")
public class TipsController {
    private final TipsService tipsService;

    @PostMapping("/add")
    public ResponseEntity<TipDto> addTip(@RequestBody TipDto tipDto) {
        tipsService.save(tipDto);
        return ResponseEntity.ok(tipDto);
    }

}