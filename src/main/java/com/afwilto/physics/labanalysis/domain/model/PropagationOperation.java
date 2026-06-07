package com.afwilto.physics.labanalysis.domain.model;

/**
 * Each variant owns its own formula — eliminates the legacy switch fall-through bug
 * where every case executed the division formula due to missing break statements.
 */
public enum PropagationOperation {

    ADD {
        @Override public double computeValue(double x, double y)                           { return x + y; }
        @Override public double computeUncertainty(double x, double y, double dx, double dy) { return dx + dy; }
    },
    SUBTRACT {
        @Override public double computeValue(double x, double y)                           { return x - y; }
        @Override public double computeUncertainty(double x, double y, double dx, double dy) { return dx + dy; }
    },
    MULTIPLY {
        @Override public double computeValue(double x, double y)                           { return x * y; }
        @Override public double computeUncertainty(double x, double y, double dx, double dy) { return Math.abs(x) * dy + Math.abs(y) * dx; }
    },
    DIVIDE {
        @Override public double computeValue(double x, double y)                           { return x / y; }
        /** Corrected: legacy used x for both terms. δ(x/y) = (|x|δy + |y|δx) / y² */
        @Override public double computeUncertainty(double x, double y, double dx, double dy) { return (Math.abs(x) * dy + Math.abs(y) * dx) / (y * y); }
    };

    public abstract double computeValue(double x, double y);
    public abstract double computeUncertainty(double x, double y, double dx, double dy);
}
