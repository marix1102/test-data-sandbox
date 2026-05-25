package com.example.wafer.dto;

import java.util.Map;

public record DieDTO(
        int x,
        int y,
        Map<String, Object> properties
) {}