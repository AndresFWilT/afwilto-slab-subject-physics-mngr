package com.afwilto.physics.labanalysis.application.port.in;

import com.afwilto.physics.labanalysis.domain.model.UnitConversion;

public interface ConvertUnitsUseCase {
    double[][] execute(double[][] measurements, UnitConversion conversion);
}
