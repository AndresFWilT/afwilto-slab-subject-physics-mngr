package com.afwilto.physics.labanalysis.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record ConvertUnitsRequest(
        @NotNull List<List<Double>> measurements,
        @NotBlank String fromUnit,
        @NotBlank String toUnit
) {}
