package com.afwilto.physics.labanalysis.adapter.in.rest.dto;

import com.afwilto.physics.labanalysis.domain.model.PropagationOperation;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record PropagateErrorRequest(
        @NotNull List<Double> xValues,
        @NotNull List<Double> yValues,
        @NotNull Double xError,
        @NotNull Double yError,
        @NotNull PropagationOperation operation,
        Integer significantFigures
) {
    /** Defaults to 4 when the caller omits the field. */
    public int resolvedSignificantFigures() {
        return (significantFigures != null && significantFigures >= 1) ? significantFigures : 4;
    }
}
