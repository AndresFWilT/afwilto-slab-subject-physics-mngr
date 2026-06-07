package com.afwilto.physics.labanalysis.domain.service;

import com.afwilto.physics.labanalysis.domain.model.UnitConversion;

import java.util.List;
import java.util.Map;

public class UnitConversionService {

    private static final Map<String, Double> FACTORS = Map.ofEntries(
            Map.entry("km:m",    1000.0),
            Map.entry("km:cm",   100000.0),
            Map.entry("m:km",    0.001),
            Map.entry("m:cm",    100.0),
            Map.entry("cm:km",   0.00001),
            Map.entry("cm:m",    0.01),
            Map.entry("h:min",   60.0),
            Map.entry("h:s",     3600.0),
            Map.entry("h:ms",    3600000.0),
            Map.entry("min:h",   1.0 / 60.0),
            Map.entry("min:s",   60.0),
            Map.entry("min:ms",  60000.0),
            Map.entry("s:h",     1.0 / 3600.0),
            Map.entry("s:min",   1.0 / 60.0),
            Map.entry("s:ms",    1000.0),
            Map.entry("ms:h",    1.0 / 3600000.0),
            Map.entry("ms:min",  1.0 / 60000.0),
            Map.entry("ms:s",    0.001)
    );

    public double[][] convert(double[][] measurements, UnitConversion conversion) {
        String key = conversion.fromUnit() + ":" + conversion.toUnit();
        double factor = FACTORS.getOrDefault(key, Double.NaN);
        if (Double.isNaN(factor)) {
            throw new IllegalArgumentException("UNKNOWN_CONVERSION: " + key);
        }
        int n = measurements.length;
        int m = measurements[0].length;
        double[][] result = new double[n][m];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++)
                result[i][j] = measurements[i][j] * factor;
        return result;
    }

    public List<Map<String, Object>> availableUnits() {
        return List.of(
                Map.of("category", "distance", "units", List.of("km", "m", "cm")),
                Map.of("category", "time",     "units", List.of("h", "min", "s", "ms"))
        );
    }
}
