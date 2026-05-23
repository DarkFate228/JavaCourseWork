package ru.coursework.montecarlo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GefFigureTest {
    @Test
    void exactAreaForDefaultCoordinatesIsCalculatedCorrectly() {
        GefFigure figure = defaultFigure();

        assertEquals(5.3 - Math.PI, figure.exactArea(), 1e-9);
    }

    @Test
    void containsReturnsTrueForPointInsideGefArea() {
        GefFigure figure = defaultFigure();

        assertTrue(figure.contains(new Point(1.0, 1.2)));
    }

    @Test
    void containsReturnsFalseForPointInsideCutCircularSegment() {
        GefFigure figure = defaultFigure();

        assertFalse(figure.contains(new Point(3.5, 1.0)));
    }

    @Test
    void constructorRejectsWrongCircleData() {
        assertThrows(IllegalArgumentException.class, () -> {
            new GefFigure(
                    new Point(0.0, 1.3),
                    new Point(4.0, 2.0),
                    new Point(3.0, 0.0),
                    new Point(4.0, 0.0)
            );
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
