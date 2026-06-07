package com.afwilto.physics.labanalysis.adapter.in.rest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record AnalyzeMeasurementsRequest(
        @NotNull List<List<Double>> measurements,
        @NotNull Double scaleError,
        @Min(1) int significantFigures
) {}
