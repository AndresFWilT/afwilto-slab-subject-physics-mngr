package com.afwilto.physics.labanalysis.domain.service;

import com.afwilto.physics.labanalysis.domain.RoundingPolicy;
import com.afwilto.physics.labanalysis.domain.model.ErrorAnalysisResult;
import com.afwilto.physics.labanalysis.domain.model.MeasurementSet;
import com.afwilto.physics.labanalysis.domain.model.PointStatistics;

import java.util.ArrayList;
import java.util.List;

public class ErrorAnalysisService {

    /**
     * Computes mean, σ, accidental error, and absolute error for each data point.
     *
     * Formulas (corrected from legacy):
     *   mean          = Σxᵢ / M
     *   σ             = √(Σ(x̄ - xᵢ)² / M)
     *   accidentalError = σ / √M
     *   absoluteError  = scaleError + accidentalError
     */
    public ErrorAnalysisResult analyze(MeasurementSet measurements, double scaleError, int significantFigures) {
        int n = measurements.n();
        int m = measurements.m();
        List<PointStatistics> points = new ArrayList<>(n);

        for (int i = 0; i < n; i++) {
            double[] row = measurements.row(i);

            double sum = 0;
            for (double v : row) sum += v;
            double mean = RoundingPolicy.round(sum / m, significantFigures);

            double varianceSum = 0;
            for (double v : row) varianceSum += (mean - v) * (mean - v);
            double sigma = RoundingPolicy.round(Math.sqrt(varianceSum / m), significantFigures);

            double accidentalError = RoundingPolicy.round(sigma / Math.sqrt(m), significantFigures);
            double absoluteError   = RoundingPolicy.round(scaleError + accidentalError, significantFigures);

            points.add(new PointStatistics(i, mean, sigma, accidentalError, absoluteError));
        }
        return new ErrorAnalysisResult(points);
    }
}
