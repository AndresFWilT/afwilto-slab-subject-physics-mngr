package com.afwilto.physics.labanalysis.application.usecase;

import com.afwilto.physics.labanalysis.application.port.in.AnalyzeMeasurementsUseCase;
import com.afwilto.physics.labanalysis.domain.model.ErrorAnalysisResult;
import com.afwilto.physics.labanalysis.domain.model.MeasurementSet;
import com.afwilto.physics.labanalysis.domain.service.ErrorAnalysisService;
import org.springframework.stereotype.Service;

@Service
public class AnalyzeMeasurementsImpl implements AnalyzeMeasurementsUseCase {

    private final ErrorAnalysisService service;

    public AnalyzeMeasurementsImpl(ErrorAnalysisService service) {
        this.service = service;
    }

    @Override
    public ErrorAnalysisResult execute(MeasurementSet measurements, double scaleError, int significantFigures) {
        return service.analyze(measurements, scaleError, significantFigures);
    }
}
