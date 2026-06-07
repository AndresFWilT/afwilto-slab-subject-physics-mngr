package com.afwilto.physics.labanalysis.application.usecase;

import com.afwilto.physics.labanalysis.application.port.in.PropagateErrorUseCase;
import com.afwilto.physics.labanalysis.domain.model.PropagatedValue;
import com.afwilto.physics.labanalysis.domain.model.PropagationOperation;
import com.afwilto.physics.labanalysis.domain.service.ErrorPropagationService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropagateErrorImpl implements PropagateErrorUseCase {

    private final ErrorPropagationService service;

    public PropagateErrorImpl(ErrorPropagationService service) {
        this.service = service;
    }

    @Override
    public List<PropagatedValue> execute(
            double[] xValues, double[] yValues,
            double xError, double yError,
            PropagationOperation operation,
            int significantFigures
    ) {
        return service.propagate(xValues, yValues, xError, yError, operation, significantFigures);
    }
}
