package com.afwilto.physics.labanalysis.domain.model;

public record PointStatistics(
        int index,
        double mean,
        double standardDeviation,
        double accidentalError,
        double absoluteError
) {}
