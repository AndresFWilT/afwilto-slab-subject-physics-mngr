package com.afwilto.physics.labanalysis.adapter;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class LabAnalysisControllerTest {

    @Autowired MockMvc mvc;

    @Test void analyzeReturns200WithCorrectStructure() throws Exception {
        String body = """
                {"measurements":[[1.0,1.1,0.9],[2.0,2.2,1.8]],"scaleError":0.01,"significantFigures":4}
                """;
        mvc.perform(post("/api/v1/lab/analyze")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.points").isArray())
                .andExpect(jsonPath("$.data.points[0].mean").exists())
                .andExpect(jsonPath("$.data.points[0].absoluteError").exists());
    }

    @Test void regressionReturns200WithAllFields() throws Exception {
        String body = """
                {"dataPoints":[{"x":1.0,"y":2.0},{"x":2.0,"y":4.0},{"x":3.0,"y":6.0}],
                 "linearizationExponent":1,"significantFigures":4}
                """;
        mvc.perform(post("/api/v1/lab/regression")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.regression.slope").exists())
                .andExpect(jsonPath("$.data.regression.intercept").exists())
                .andExpect(jsonPath("$.data.regression.correlationCoefficient").exists())
                .andExpect(jsonPath("$.data.table").isArray());
    }

    @Test void analyzeReturns400ForEmptyMeasurements() throws Exception {
        String body = """
                {"measurements":[],"scaleError":0.01,"significantFigures":4}
                """;
        mvc.perform(post("/api/v1/lab/analyze")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().is4xxClientError());
    }

    @Test void unitsReturnsDistanceAndTimeGroups() throws Exception {
        mvc.perform(get("/api/v1/lab/units"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data").isArray());
    }

    @Test void propagateMultiplyReturnsCorrectValues() throws Exception {
        String body = """
                {"xValues":[5.0],"yValues":[2.0],"xError":0.1,"yError":0.05,
                 "operation":"MULTIPLY","significantFigures":4}
                """;
        mvc.perform(post("/api/v1/lab/propagate")
                        .contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.results[0].value").value(10.0))
                .andExpect(jsonPath("$.data.results[0].uncertainty").value(0.75));
    }
}
