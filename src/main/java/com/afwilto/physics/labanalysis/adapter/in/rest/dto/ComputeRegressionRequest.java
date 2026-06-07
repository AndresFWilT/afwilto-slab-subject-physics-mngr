package com.afwilto.physics.labanalysis.adapter.in.rest.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record ComputeRegressionRequest(
        @NotNull @Size(min = 2) List<DataPointDto> dataPoints,
        @Min(1) int linearizationExponent,
        @Min(1) int significantFigures
) {
    public record DataPointDto(double x, double y) {}
}
