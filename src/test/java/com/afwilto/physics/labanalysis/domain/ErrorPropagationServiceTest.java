package com.afwilto.physics.labanalysis.domain;

import com.afwilto.physics.labanalysis.domain.model.PropagationOperation;
import com.afwilto.physics.labanalysis.domain.service.ErrorPropagationService;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

/**
 * Each operation is tested independently — this catches the legacy fall-through bug
 * where a missing break caused every case to execute the DIVIDE formula.
 */
class ErrorPropagationServiceTest {

    private final ErrorPropagationService service = new ErrorPropagationService();
    private final double[] x  = {5.0};
    private final double[] y  = {2.0};
    private final double   dx = 0.1;
    private final double   dy = 0.05;

    @Test void addValue()          { assertThat(result(PropagationOperation.ADD).value()).isEqualTo(7.0); }
    @Test void addUncertainty()    { assertThat(result(PropagationOperation.ADD).uncertainty()).isEqualTo(0.15); }
    @Test void subtractValue()     { assertThat(result(PropagationOperation.SUBTRACT).value()).isEqualTo(3.0); }
    @Test void subtractUnc()       { assertThat(result(PropagationOperation.SUBTRACT).uncertainty()).isEqualTo(0.15); }
    @Test void multiplyValue()     { assertThat(result(PropagationOperation.MULTIPLY).value()).isEqualTo(10.0); }
    @Test void multiplyUnc()       { assertThat(result(PropagationOperation.MULTIPLY).uncertainty()).isEqualTo(0.75); }
    @Test void divideValue()       { assertThat(result(PropagationOperation.DIVIDE).value()).isEqualTo(2.5); }
    @Test void divideUnc()         {
        // (|x|δy + |y|δx) / y² = (5*0.05 + 2*0.1) / 4 = 0.45/4 = 0.1125 → rounded to 4 figures = 0.1125
        assertThat(result(PropagationOperation.DIVIDE).uncertainty()).isCloseTo(0.1125, within(1e-9));
    }

    private com.afwilto.physics.labanalysis.domain.model.PropagatedValue result(PropagationOperation op) {
        return service.propagate(x, y, dx, dy, op, 4).get(0);
    }

    private static <T extends Number> org.assertj.core.data.Offset<T> within(double d) {
        return org.assertj.core.api.Assertions.within((T)(Double) d);
    }
}
