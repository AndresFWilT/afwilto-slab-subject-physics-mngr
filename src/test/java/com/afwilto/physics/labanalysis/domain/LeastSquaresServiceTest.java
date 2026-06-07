package com.afwilto.physics.labanalysis.domain;

import com.afwilto.physics.labanalysis.domain.model.DataPoint;
import com.afwilto.physics.labanalysis.domain.service.LeastSquaresService;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.*;

class LeastSquaresServiceTest {

    private final LeastSquaresService service = new LeastSquaresService();

    @Test void perfectLinearData_slopeAndInterceptCorrect() {
        // y = 2x → slope=2, intercept=0, r=1
        var points = List.of(
                new DataPoint(1.0, 2.0),
                new DataPoint(2.0, 4.0),
                new DataPoint(3.0, 6.0),
                new DataPoint(4.0, 8.0)
        );
        var result = service.compute(points, 1, 6);

        assertThat(result.regression().slope()).isCloseTo(2.0, within(1e-4));
        assertThat(result.regression().intercept()).isCloseTo(0.0, within(1e-4));
        assertThat(result.regression().correlationCoefficient()).isCloseTo(1.0, within(1e-4));
        assertThat(result.regression().chiSquared()).isCloseTo(0.0, within(1e-6));
    }

    @Test void correlationCoefficientInRange() {
        var points = List.of(
                new DataPoint(1.0, 2.1),
                new DataPoint(2.0, 3.9),
                new DataPoint(3.0, 6.2),
                new DataPoint(4.0, 8.0)
        );
        var result = service.compute(points, 1, 6);
        double r = result.regression().correlationCoefficient();
        assertThat(r).isBetween(-1.0, 1.0);
    }

    @Test void tableHasSameRowCountAsInput() {
        var points = List.of(new DataPoint(1, 1), new DataPoint(2, 2), new DataPoint(3, 3));
        var result = service.compute(points, 1, 4);
        assertThat(result.table()).hasSize(3);
        assertThat(result.summations().n()).isEqualTo(3);
    }

    @Test void linearizationExponentApplied() {
        // x^2 linearization: xi = [1, 4, 9]
        var points = List.of(new DataPoint(1, 3), new DataPoint(2, 5), new DataPoint(3, 11));
        var result = service.compute(points, 2, 4);
        assertThat(result.linearizationExponent()).isEqualTo(2);
        assertThat(result.table().get(0).xi()).isCloseTo(1.0, within(1e-9));
        assertThat(result.table().get(1).xi()).isCloseTo(4.0, within(1e-9));
        assertThat(result.table().get(2).xi()).isCloseTo(9.0, within(1e-9));
    }

    private static org.assertj.core.data.Offset<Double> within(double d) {
        return org.assertj.core.api.Assertions.within(d);
    }
}
