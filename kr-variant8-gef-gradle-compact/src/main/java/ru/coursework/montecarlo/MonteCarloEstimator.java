package ru.coursework.montecarlo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.SplittableRandom;
import java.util.logging.Logger;

/** Вычисление площади фигуры методом Монте-Карло. */
public final class MonteCarloEstimator {
    private static final Logger LOGGER = Logger.getLogger(MonteCarloEstimator.class.getName());

    /** Шесть экспериментов: 10^2, 10^3, ..., 10^7. */
    public static final long[] DEFAULT_ITERATIONS = {
            100L,
            1_000L,
            10_000L,
            100_000L,
            1_000_000L,
            10_000_000L
    };

    public ExperimentResult runExperiment(Figure figure, long iterations, SplittableRandom random) {
        if (iterations <= 0) {
            throw new IllegalArgumentException("Количество точек должно быть положительным");
        }

        RectangleBounds bounds = figure.bounds();
        long pointsInside = 0L;
        long start = System.nanoTime();

        for (long i = 0; i < iterations; i++) {
            Point point = bounds.randomPoint(random);
            if (figure.contains(point)) {
                pointsInside++;
            }
        }

        long elapsedNanos = System.nanoTime() - start;
        double exactArea = figure.exactArea();
        double estimatedArea = bounds.area() * pointsInside / (double) iterations;
        double errorPercent = Math.abs(estimatedArea - exactArea) / exactArea * 100.0;
        long durationMillis = Math.max(1L, elapsedNanos / 1_000_000L);

        return new ExperimentResult(
                iterations,
                pointsInside,
                exactArea,
                estimatedArea,
                errorPercent,
                durationMillis
        );
    }

    public List<ExperimentResult> runSeries(Figure figure, long[] iterationValues, long seed) {
        List<ExperimentResult> results = new ArrayList<>();
        for (long iterations : iterationValues) {
            LOGGER.info("Начало эксперимента, N=" + iterations);
            ExperimentResult result = runExperiment(figure, iterations, new SplittableRandom(seed + iterations));
            results.add(result);
            LOGGER.info("Завершение эксперимента, N=" + iterations);
        }
        return Collections.unmodifiableList(results);
    }
}
