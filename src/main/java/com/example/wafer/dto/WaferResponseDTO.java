package com.example.wafer.dto;

import java.util.List;

public record WaferResponseDTO(
        int waferRadiusInDies,
        int totalDies,
        int passCount,
        int failCount,
        List<DieDTO> dies
) {}