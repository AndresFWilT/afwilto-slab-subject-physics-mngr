package com.afwilto.physics.labanalysis.domain.service;

import com.afwilto.physics.labanalysis.domain.RoundingPolicy;
import com.afwilto.physics.labanalysis.domain.model.*;

import java.util.ArrayList;
import java.util.List;

public class LeastSquaresService {

    /**
     * Computes the full least-squares regression.
     * xi = x^exponent (linearization), then standard linear regression on (xi, yi).
     *
     * Formulas corrected from legacy:
     *   σm = √((n·χ²) / ((n·Σx² − (Σx)²) · (n−2)))   ← legacy had *(n-2) instead of /(n-2)
     *   σb = √((χ²·Σx²) / ((n·Σx² − (Σx)²) · (n−2)))
     */
    public RegressionResult compute(List<DataPoint> dataPoints, int exponent, int significantFigures) {
        int n = dataPoints.size();
        if (n < 2) throw new IllegalArgumentException("At least 2 data points required for regression");

        double sx = 0, sy = 0, sxy = 0, sxx = 0, syy = 0;
        double[] xi = new double[n];
        double[] yi = new double[n];

        for (int i = 0; i < n; i++) {
            xi[i] = Math.pow(dataPoints.get(i).x(), exponent);
            yi[i] = dataPoints.get(i).y();
            sx  += xi[i];
            sy  += yi[i];
            sxy += xi[i] * yi[i];
            sxx += xi[i] * xi[i];
            syy += yi[i] * yi[i];
        }

        double denom = n * sxx - sx * sx;

        double slope     = RoundingPolicy.round(denom != 0 ? (n * sxy - sx * sy) / denom : 0, significantFigures);
        double intercept = RoundingPolicy.round((sy - slope * sx) / n, significantFigures);

        double numR = n * sxy - sx * sy;
        double denR = Math.sqrt((n * sxx - sx * sx) * (n * syy - sy * sy));
        double r    = RoundingPolicy.round(denR != 0 ? numR / denR : 0, significantFigures);

        double chi2 = 0;
        List<RegressionTableRow> rows = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            double predicted = slope * xi[i] + intercept;
            double residual  = yi[i] - predicted;
            double term      = RoundingPolicy.round(residual * residual, significantFigures);
            chi2 += term;
            rows.add(new RegressionTableRow(
                    RoundingPolicy.round(xi[i], significantFigures),
                    RoundingPolicy.round(yi[i], significantFigures),
                    RoundingPolicy.round(xi[i] * yi[i], significantFigures),
                    RoundingPolicy.round(xi[i] * xi[i], significantFigures),
                    RoundingPolicy.round(yi[i] * yi[i], significantFigures),
                    term
            ));
        }
        chi2 = RoundingPolicy.round(chi2, significantFigures);

        double sigmaDenom = denom * (n - 2);
        double sm = (sigmaDenom > 0) ? RoundingPolicy.round(Math.sqrt((n * chi2) / sigmaDenom), significantFigures) : 0;
        double sb = (sigmaDenom > 0) ? RoundingPolicy.round(Math.sqrt((chi2 * sxx) / sigmaDenom), significantFigures) : 0;

        Summations summations = new Summations(n,
                RoundingPolicy.round(sx, significantFigures),
                RoundingPolicy.round(sy, significantFigures),
                RoundingPolicy.round(sxy, significantFigures),
                RoundingPolicy.round(sxx, significantFigures),
                RoundingPolicy.round(syy, significantFigures));

        RegressionLine line = new RegressionLine(slope, intercept, r, chi2, sm, sb);
        return new RegressionResult(rows, summations, line, exponent);
    }
}
