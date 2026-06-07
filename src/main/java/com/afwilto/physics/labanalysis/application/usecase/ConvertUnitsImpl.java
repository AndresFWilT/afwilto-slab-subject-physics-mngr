package com.afwilto.physics.labanalysis.application.usecase;

import com.afwilto.physics.labanalysis.application.port.in.ConvertUnitsUseCase;
import com.afwilto.physics.labanalysis.domain.model.UnitConversion;
import com.afwilto.physics.labanalysis.domain.service.UnitConversionService;
import org.springframework.stereotype.Service;

@Service
public class ConvertUnitsImpl implements ConvertUnitsUseCase {

    private final UnitConversionService service;

    public ConvertUnitsImpl(UnitConversionService service) {
        this.service = service;
    }

    @Override
    public double[][] execute(double[][] measurements, UnitConversion conversion) {
        return service.convert(measurements, conversion);
    }
}
