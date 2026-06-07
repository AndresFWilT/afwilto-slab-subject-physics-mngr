package com.afwilto.physics.labanalysis.domain.model;

public record RegressionTableRow(
        double xi, double yi,
        double xiYi, double xiSquared, double yiSquared,
        double chiSquaredTerm
) {}
