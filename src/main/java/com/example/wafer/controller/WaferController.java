package com.example.wafer.controller;

import com.example.wafer.dto.WaferResponseDTO;
import com.example.wafer.service.WaferService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/wafer")
public class WaferController {

    private final WaferService waferService;

    public WaferController(WaferService waferService) {
        this.waferService = waferService;
    }

    @GetMapping("/map-data")
    public ResponseEntity<WaferResponseDTO> getWaferMapData() {
        WaferResponseDTO responseData = waferService.generateWaferMapData();

        return ResponseEntity.ok(responseData);
    }
}