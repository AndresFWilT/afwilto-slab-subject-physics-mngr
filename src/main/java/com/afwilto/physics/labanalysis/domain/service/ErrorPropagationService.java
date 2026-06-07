package com.afwilto.physics.labanalysis.domain.service;

import com.afwilto.physics.labanalysis.domain.RoundingPolicy;
import com.afwilto.physics.labanalysis.domain.model.PropagatedValue;
import com.afwilto.physics.labanalysis.domain.model.PropagationOperation;

import java.util.ArrayList;
import java.util.List;

public class ErrorPropagationService {

    /**
     * Propagates uncertainty for each (x[i], y[i]) pair through the given operation.
     * Each operation owns its formula — no fall-through (legacy bug eliminated).
     */
    public List<PropagatedValue> propagate(
            double[] xValues,
            double[] yValues,
            double xError,
            double yError,
            PropagationOperation operation,
            int significantFigures
    ) {
        if (xValues.length != yValues.length) {
            throw new IllegalArgumentException("xValues and yValues must have the same length");
        }
        List<PropagatedValue> results = new ArrayList<>(xValues.length);
        for (int i = 0; i < xValues.length; i++) {
            double x = xValues[i];
            double y = yValues[i];
            double value       = RoundingPolicy.round(operation.computeValue(x, y), significantFigures);
            double uncertainty = RoundingPolicy.round(operation.computeUncertainty(x, y, xError, yError), significantFigures);
            results.add(new PropagatedValue(value, uncertainty));
        }
        return results;
    }
}
