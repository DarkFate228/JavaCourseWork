package ru.coursework.montecarlo;

import org.junit.jupiter.api.Test;

import java.util.SplittableRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonteCarloEstimatorTest {
    @Test
    void runExperimentReturnsValidResult() {
        GefFigure figure = defaultFigure();
        MonteCarloEstimator estimator = new MonteCarloEstimator();

        ExperimentResult result = estimator.runExperiment(figure, 10_000L, new SplittableRandom(123L));

        assertEquals(10_000L, result.getIterations());
        assertTrue(result.getPointsInside() >= 0L);
        assertTrue(result.getPointsInside() <= result.getIterations());
        assertTrue(result.getEstimatedArea() > 0.0);
        assertTrue(result.getRelativeErrorPercent() >= 0.0);
        assertTrue(result.getDurationMillis() >= 1L);
    }

    @Test
    void runExperimentRejectsNonPositiveIterations() {
        GefFigure figure = defaultFigure();
        MonteCarloEstimator estimator = new MonteCarloEstimator();

        assertThrows(IllegalArgumentException.class, () -> {
            estimator.runExperiment(figure, 0L, new SplittableRandom(123L));
        });
    }

    private static GefFigure defaultFigure() {
        return new GefFigure(
                new Point(0.0, 1.3),
                new Point(4.0, 2.0),
                new Point(2.0, 0.0),
                new Point(4.0, 0.0)
        );
    }

}
