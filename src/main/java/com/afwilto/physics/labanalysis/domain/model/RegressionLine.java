package com.afwilto.physics.labanalysis.domain.model;

public record RegressionLine(
        double slope,
        double intercept,
        double correlationCoefficient,
        double chiSquared,
        double slopeDeviation,
        double interceptDeviation
) {}
