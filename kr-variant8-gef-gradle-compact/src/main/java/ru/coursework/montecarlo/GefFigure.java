package ru.coursework.montecarlo;

import java.util.Locale;

/**
 * Фигура gef для варианта 8.
 *
 * Граница фигуры состоит из отрезков g-e, g-f и дуги e-f окружности с центром o.
 * В реализации фигура рассматривается как часть треугольника g-e-f, лежащая вне
 * круга с центром o и радиусом o-e.
 */
public final class GefFigure implements Figure {
    private static final double EPS = 1e-9;

    private final Point g;
    private final Point e;
    private final Point f;
    private final Point o;
    private final double radius;
    private final RectangleBounds bounds;

    public GefFigure(Point g, Point e, Point f, Point o) {
        this.g = g;
        this.e = e;
        this.f = f;
        this.o = o;

        if (triangleArea(g, e, f) <= EPS) {
            throw new IllegalArgumentException("Точки g, e и f не должны лежать на одной прямой");
        }

        this.radius = distance(o, e);
        double radiusToF = distance(o, f);
        if (Math.abs(radius - radiusToF) > 1e-6) {
            throw new IllegalArgumentException("Точки e и f должны лежать на одной окружности с центром o");
        }

        this.bounds = calculateBounds();
    }

    @Override
    public String getName() {
        return "gef";
    }

    @Override
    public boolean contains(Point point) {
        return isInsideTriangle(point, g, e, f)
                && distanceSquared(point, o) >= radius * radius - EPS;
    }

    @Override
    public double exactArea() {
        double area = triangleArea(g, e, f) - circularSegmentArea();
        if (area <= 0.0) {
            throw new IllegalStateException(String.format(Locale.US,
                    "Некорректные координаты: площадь фигуры равна %.6f", area));
        }
        return area;
    }

    @Override
    public RectangleBounds bounds() {
        return bounds;
    }

    public Point getG() {
        return g;
    }

    public Point getE() {
        return e;
    }

    public Point getF() {
        return f;
    }

    public Point getO() {
        return o;
    }

    public double getRadius() {
        return radius;
    }

    private RectangleBounds calculateBounds() {
        double minX = Math.min(g.getX(), Math.min(e.getX(), f.getX()));
        double maxX = Math.max(g.getX(), Math.max(e.getX(), f.getX()));
        double minY = Math.min(g.getY(), Math.min(e.getY(), f.getY()));
        double maxY = Math.max(g.getY(), Math.max(e.getY(), f.getY()));
        return new RectangleBounds(minX, maxX, minY, maxY);
    }

    /** Площадь кругового сегмента между хордой e-f и малой дугой e-f. */
    private double circularSegmentArea() {
        double ux = e.getX() - o.getX();
        double uy = e.getY() - o.getY();
        double vx = f.getX() - o.getX();
        double vy = f.getY() - o.getY();

        double dot = ux * vx + uy * vy;
        double cos = clamp(dot / (radius * radius), -1.0, 1.0);
        double theta = Math.acos(cos);

        return 0.5 * radius * radius * (theta - Math.sin(theta));
    }

    private static boolean isInsideTriangle(Point point, Point a, Point b, Point c) {
        double c1 = cross(a, b, point);
        double c2 = cross(b, c, point);
        double c3 = cross(c, a, point);

        boolean hasNegative = c1 < -EPS || c2 < -EPS || c3 < -EPS;
        boolean hasPositive = c1 > EPS || c2 > EPS || c3 > EPS;
        return !(hasNegative && hasPositive);
    }

    private static double triangleArea(Point a, Point b, Point c) {
        return Math.abs(cross(a, b, c)) / 2.0;
    }

    private static double cross(Point a, Point b, Point c) {
        return (b.getX() - a.getX()) * (c.getY() - a.getY())
                - (b.getY() - a.getY()) * (c.getX() - a.getX());
    }

    private static double distance(Point a, Point b) {
        return Math.sqrt(distanceSquared(a, b));
    }

    private static double distanceSquared(Point a, Point b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return dx * dx + dy * dy;
    }

    private static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}
