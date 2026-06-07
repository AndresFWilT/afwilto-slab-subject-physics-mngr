package com.afwilto.physics.labanalysis.domain;

public final class RoundingPolicy {

    private RoundingPolicy() {}

    /** Replaces 800-line legacy Redondear.java: rounds to n decimal places. */
    public static double round(double value, int significantFigures) {
        if (value == 0.0) return 0.0;
        double factor = Math.pow(10, significantFigures);
        return Math.rint(value * factor) / factor;
    }
}
