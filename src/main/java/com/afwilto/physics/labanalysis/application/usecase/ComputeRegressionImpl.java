package com.afwilto.physics.labanalysis.application.usecase;

import com.afwilto.physics.labanalysis.application.port.in.ComputeRegressionUseCase;
import com.afwilto.physics.labanalysis.domain.model.DataPoint;
import com.afwilto.physics.labanalysis.domain.model.RegressionResult;
import com.afwilto.physics.labanalysis.domain.service.LeastSquaresService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComputeRegressionImpl implements ComputeRegressionUseCase {

    private final LeastSquaresService service;

    public ComputeRegressionImpl(LeastSquaresService service) {
        this.service = service;
    }

    @Override
    public RegressionResult execute(List<DataPoint> dataPoints, int linearizationExponent, int significantFigures) {
        return service.compute(dataPoints, linearizationExponent, significantFigures);
    }
}
