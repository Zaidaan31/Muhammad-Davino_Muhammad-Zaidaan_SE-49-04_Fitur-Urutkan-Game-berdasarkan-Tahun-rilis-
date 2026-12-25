
package com.videogamesales.model;

public class BenchmarkResult {

    private String algorithm;
    private String scenario;
    private int inputSize;
    private long comparisonCount;
    private double executionTime;

    public BenchmarkResult(
            String algorithm,
            String scenario,
            int inputSize,
            long comparisonCount,
            double executionTime) {

        this.algorithm = algorithm;
        this.scenario = scenario;
        this.inputSize = inputSize;
        this.comparisonCount = comparisonCount;
        this.executionTime = executionTime;
    }

    public String getAlgorithm() {
        return algorithm;
    }

    public String getScenario() {
        return scenario;
    }

    public int getInputSize() {
        return inputSize;
    }

    public long getComparisonCount() {
        return comparisonCount;
    }

    public double getExecutionTime() {
        return executionTime;
    }
}
