package com.afwilto.physics.labanalysis.application.port.in;

import com.afwilto.physics.labanalysis.domain.model.ErrorAnalysisResult;
import com.afwilto.physics.labanalysis.domain.model.MeasurementSet;

public interface AnalyzeMeasurementsUseCase {
    ErrorAnalysisResult execute(MeasurementSet measurements, double scaleError, int significantFigures);
}
