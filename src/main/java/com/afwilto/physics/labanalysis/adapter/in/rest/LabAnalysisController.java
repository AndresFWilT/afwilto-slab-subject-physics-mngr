package com.afwilto.physics.labanalysis.adapter.in.rest;

import com.afwilto.physics.labanalysis.adapter.in.rest.dto.*;
import com.afwilto.physics.labanalysis.application.port.in.*;
import com.afwilto.physics.labanalysis.domain.model.*;
import com.afwilto.physics.labanalysis.domain.service.UnitConversionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

@RestController
@RequestMapping("/api/v1/lab")
public class LabAnalysisController {

    private final AnalyzeMeasurementsUseCase analyzeMeasurements;
    private final ConvertUnitsUseCase        convertUnits;
    private final PropagateErrorUseCase      propagateError;
    private final ComputeRegressionUseCase   computeRegression;
    private final UnitConversionService      unitConversionService;

    public LabAnalysisController(
            AnalyzeMeasurementsUseCase analyzeMeasurements,
            ConvertUnitsUseCase convertUnits,
            PropagateErrorUseCase propagateError,
            ComputeRegressionUseCase computeRegression,
            UnitConversionService unitConversionService
    ) {
        this.analyzeMeasurements  = analyzeMeasurements;
        this.convertUnits         = convertUnits;
        this.propagateError       = propagateError;
        this.computeRegression    = computeRegression;
        this.unitConversionService = unitConversionService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<ApiResponse<ErrorAnalysisResult>> analyze(
            @Valid @RequestBody AnalyzeMeasurementsRequest req
    ) {
        double[][] matrix = toMatrix(req.measurements());
        var measurements  = new MeasurementSet(matrix);
        var result        = analyzeMeasurements.execute(measurements, req.scaleError(), req.significantFigures());
        return ResponseEntity.ok(ApiResponse.of(result));
    }

    @PostMapping("/convert")
    public ResponseEntity<ApiResponse<Map<String, double[][]>>> convert(
            @Valid @RequestBody ConvertUnitsRequest req
    ) {
        double[][] matrix    = toMatrix(req.measurements());
        var conversion       = new UnitConversion(req.fromUnit(), req.toUnit(), 0);
        double[][] converted = convertUnits.execute(matrix, conversion);
        return ResponseEntity.ok(ApiResponse.of(Map.of("measurements", converted)));
    }

    @PostMapping("/propagate")
    public ResponseEntity<ApiResponse<Map<String, List<PropagatedValue>>>> propagate(
            @Valid @RequestBody PropagateErrorRequest req
    ) {
        double[] x = req.xValues().stream().mapToDouble(Double::doubleValue).toArray();
        double[] y = req.yValues().stream().mapToDouble(Double::doubleValue).toArray();
        var results = propagateError.execute(x, y, req.xError(), req.yError(), req.operation(), req.resolvedSignificantFigures());
        return ResponseEntity.ok(ApiResponse.of(Map.of("results", results)));
    }

    @PostMapping("/regression")
    public ResponseEntity<ApiResponse<RegressionResult>> regression(
            @Valid @RequestBody ComputeRegressionRequest req
    ) {
        var points = req.dataPoints().stream()
                .map(dp -> new DataPoint(dp.x(), dp.y()))
                .toList();
        var result = computeRegression.execute(points, req.linearizationExponent(), req.significantFigures());
        return ResponseEntity.ok(ApiResponse.of(result));
    }

    @GetMapping("/units")
    public ResponseEntity<ApiResponse<List<Map<String, Object>>>> units() {
        return ResponseEntity.ok(ApiResponse.of(unitConversionService.availableUnits()));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "up"));
    }

    // ── Helpers ──────────────────────────────────────────────────────────────

    private static double[][] toMatrix(List<List<Double>> rows) {
        return rows.stream()
                .map(row -> row.stream().mapToDouble(Double::doubleValue).toArray())
                .toArray(double[][]::new);
    }
}
