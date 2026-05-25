package com.example.wafer.service;

import com.example.wafer.dto.DieDTO;
import com.example.wafer.dto.WaferResponseDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class WaferService {

    public WaferResponseDTO generateWaferMapData() {
        int radius = 30;
        List<DieDTO> dies = new ArrayList<>();
        Random random = new Random();

        int pCount = 0;
        int fCount = 0;

        for (int x = -radius; x <= radius; x++) {
            for (int y = -radius; y <= radius; y++) {
                if (isDieFullyInsideWafer(x, y, radius)) {
                    boolean isPass = random.nextDouble() > 0.12;

                    int bin = isPass ? 1 : 2;
                    int softBin = isPass ? (random.nextBoolean() ? 11 : 12) : 21;
                    double voltage = isPass ? 1.1 + random.nextDouble() * 0.2 : 0.5 + random.nextDouble() * 0.4;
                    double current = random.nextDouble() * 50;

                    double finalVoltage = BigDecimal.valueOf(voltage).setScale(3, RoundingMode.HALF_UP).doubleValue();
                    double finalCurrent = BigDecimal.valueOf(current).setScale(2, RoundingMode.HALF_UP).doubleValue();

                    Map<String, Object> properties = Map.of(
                            "bin", bin,
                            "softBin", softBin,
                            "voltage", finalVoltage,
                            "current", finalCurrent
                    );

                    dies.add(new DieDTO(x, y, properties));

                    if (isPass) pCount++;
                    else fCount++;
                }
            }
        }

        return new WaferResponseDTO(radius, dies.size(), pCount, fCount, dies);
    }

    private boolean isDieFullyInsideWafer(int x, int y, int radius) {
        int[][] corners = {
                {x, y}, {x + 1, y}, {x, y + 1}, {x + 1, y + 1}
        };
        for (int[] corner : corners) {
            if (corner[0] * corner[0] + corner[1] * corner[1] > radius * radius) {
                return false;
            }
        }
        return true;
    }
}
