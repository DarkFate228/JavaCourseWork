package ru.coursework.montecarlo;

/** Результат одного вычислительного эксперимента. */
public final class ExperimentResult {
    private final long iterations;
    private final long pointsInside;
    private final double exactArea;
    private final double estimatedArea;
    private final double relativeErrorPercent;
    private final long durationMillis;

    public ExperimentResult(long iterations,
                            long pointsInside,
                            double exactArea,
                            double estimatedArea,
                            double relativeErrorPercent,
                            long durationMillis) {
        this.iterations = iterations;
        this.pointsInside = pointsInside;
        this.exactArea = exactArea;
        this.estimatedArea = estimatedArea;
        this.relativeErrorPercent = relativeErrorPercent;
        this.durationMillis = durationMillis;
    }

    public long getIterations() {
        return iterations;
    }

    public long getPointsInside() {
        return pointsInside;
    }

    public double getExactArea() {
        return exactArea;
    }

    public double getEstimatedArea() {
        return estimatedArea;
    }

    public double getRelativeErrorPercent() {
        return relativeErrorPercent;
    }

    public long getDurationMillis() {
        return durationMillis;
    }
}
