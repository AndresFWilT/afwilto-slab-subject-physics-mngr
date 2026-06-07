package com.afwilto.physics.labanalysis.application.usecase;

import com.afwilto.physics.labanalysis.domain.service.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DomainServiceConfig {

    @Bean public ErrorAnalysisService errorAnalysisService()     { return new ErrorAnalysisService(); }
    @Bean public UnitConversionService unitConversionService()   { return new UnitConversionService(); }
    @Bean public ErrorPropagationService errorPropagationService() { return new ErrorPropagationService(); }
    @Bean public LeastSquaresService leastSquaresService()       { return new LeastSquaresService(); }
}
