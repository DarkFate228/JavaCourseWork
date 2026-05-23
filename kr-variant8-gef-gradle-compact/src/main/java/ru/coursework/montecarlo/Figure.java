package ru.coursework.montecarlo;

/**
 * Геометрическая фигура, площадь которой можно оценить методом Монте-Карло.
 * Comparable используется для сравнения фигур по точной площади.
 */
public interface Figure extends Comparable<Figure> {
    String getName();

    boolean contains(Point point);

    double exactArea();

    RectangleBounds bounds();

    @Override
    default int compareTo(Figure other) {
        return Double.compare(this.exactArea(), other.exactArea());
    }
}
