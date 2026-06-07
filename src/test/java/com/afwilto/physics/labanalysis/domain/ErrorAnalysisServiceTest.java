package com.afwilto.physics.labanalysis.domain;

import com.afwilto.physics.labanalysis.domain.model.MeasurementSet;
import com.afwilto.physics.labanalysis.domain.model.PointStatistics;
import com.afwilto.physics.labanalysis.domain.service.ErrorAnalysisService;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class ErrorAnalysisServiceTest {

    private final ErrorAnalysisService service = new ErrorAnalysisService();

    @Test void computesCorrectMeanForFirstPoint() {
        // point 0: [1.0, 1.1, 0.9] → mean = 1.0
        double[][] data = { {1.0, 1.1, 0.9}, {2.0, 2.2, 1.8} };
        var result = service.analyze(new MeasurementSet(data), 0.01, 4);

        PointStatistics p0 = result.points().get(0);
        assertThat(p0.mean()).isEqualTo(1.0);
        assertThat(p0.standardDeviation()).isGreaterThan(0);
        assertThat(p0.absoluteError()).isGreaterThan(0);
    }

    @Test void absoluteErrorIncludesScaleError() {
        double[][] data = { {1.0, 1.0, 1.0} }; // σ = 0, accidental = 0
        var result = service.analyze(new MeasurementSet(data), 0.05, 4);

        // absoluteError = scaleError + accidental = 0.05 + 0 = 0.05
        assertThat(result.points().get(0).absoluteError()).isEqualTo(0.05);
    }

    @Test void returnsSameNumberOfPointsAsRows() {
        double[][] data = { {1.0, 2.0}, {3.0, 4.0}, {5.0, 6.0} };
        var result = service.analyze(new MeasurementSet(data), 0.01, 3);
        assertThat(result.points()).hasSize(3);
    }
}
