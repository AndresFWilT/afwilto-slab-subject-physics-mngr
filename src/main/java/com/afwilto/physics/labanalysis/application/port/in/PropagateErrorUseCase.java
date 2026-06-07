package com.afwilto.physics.labanalysis.application.port.in;

import com.afwilto.physics.labanalysis.domain.model.PropagatedValue;
import com.afwilto.physics.labanalysis.domain.model.PropagationOperation;

import java.util.List;

public interface PropagateErrorUseCase {
    List<PropagatedValue> execute(
            double[] xValues, double[] yValues,
            double xError, double yError,
            PropagationOperation operation,
            int significantFigures
    );
}
