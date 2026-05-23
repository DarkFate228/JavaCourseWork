package ru.coursework.montecarlo;

import java.util.SplittableRandom;

/** Прямоугольник, внутри которого генерируются случайные точки. */
public final class RectangleBounds {
    private final double minX;
    private final double maxX;
    private final double minY;
    private final double maxY;

    public RectangleBounds(double minX, double maxX, double minY, double maxY) {
        if (maxX <= minX) {
            throw new IllegalArgumentException("Правая граница должна быть больше левой");
        }
        if (maxY <= minY) {
            throw new IllegalArgumentException("Верхняя граница должна быть больше нижней");
        }
        this.minX = minX;
        this.maxX = maxX;
        this.minY = minY;
        this.maxY = maxY;
    }

    public double getMinX() {
        return minX;
    }

    public double getMaxX() {
        return maxX;
    }

    public double getMinY() {
        return minY;
    }

    public double getMaxY() {
        return maxY;
    }

    public double width() {
        return maxX - minX;
    }

    public double height() {
        return maxY - minY;
    }

    public double area() {
        return width() * height();
    }

    public Point randomPoint(SplittableRandom random) {
        double x = minX + random.nextDouble() * width();
        double y = minY + random.nextDouble() * height();
        return new Point(x, y);
    }
}
