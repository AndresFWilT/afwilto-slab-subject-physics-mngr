package com.afwilto.physics.labanalysis.domain.model;

import java.util.List;

public record RegressionResult(
        List<RegressionTableRow> table,
        Summations summations,
        RegressionLine regression,
        int linearizationExponent
) {}
