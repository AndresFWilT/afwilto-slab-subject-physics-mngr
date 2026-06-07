package com.afwilto.physics.labanalysis.application.port.in;

import com.afwilto.physics.labanalysis.domain.model.DataPoint;
import com.afwilto.physics.labanalysis.domain.model.RegressionResult;

import java.util.List;

public interface ComputeRegressionUseCase {
    RegressionResult execute(List<DataPoint> dataPoints, int linearizationExponent, int significantFigures);
}
