package com.afwilto.physics.labanalysis.domain.model;

import java.util.Objects;

public record MeasurementSet(double[][] values) {

    public MeasurementSet {
        Objects.requireNonNull(values, "values must not be null");
        if (values.length == 0) throw new IllegalArgumentException("MeasurementSet requires at least 1 row");
        if (values[0].length < 2) throw new IllegalArgumentException("MeasurementSet requires at least 2 measurements per point");
    }

    public int n() { return values.length; }
    public int m() { return values[0].length; }
    public double[] row(int i) { return values[i]; }
}
