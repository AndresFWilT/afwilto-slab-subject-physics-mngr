package com.afwilto.physics.labanalysis.domain;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class RoundingPolicyTest {

    @Test void roundsToSpecifiedDecimalPlaces() {
        assertThat(RoundingPolicy.round(1.23456, 3)).isEqualTo(1.235);
    }

    @Test void zeroRemainsZero() {
        assertThat(RoundingPolicy.round(0.0, 5)).isEqualTo(0.0);
    }

    @Test void roundsUp() {
        assertThat(RoundingPolicy.round(9.9995, 3)).isEqualTo(10.0);
    }

    @Test void oneDecimalPlace() {
        assertThat(RoundingPolicy.round(2.75, 1)).isEqualTo(2.8);
    }
}
