package ru.coursework.montecarlo;

import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Scanner;
import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

/** Точка входа в приложение. */
public final class App {
    private static final Logger LOGGER = Logger.getLogger(App.class.getName());

    private App() {
    }

    public static void main(String[] args) {
        configureUtf8Console();
        configureLogging();

        try (Scanner scanner = new Scanner(System.in)) {
            GefFigure figure = readGefFigure(scanner);
            LOGGER.info("Создана фигура: " + figure.getName());

            System.out.printf("%nТочная площадь фигуры %s: %.6f%n", figure.getName(), figure.exactArea());
            printComparisonExample(figure);

            MonteCarloEstimator estimator = new MonteCarloEstimator();
            List<ExperimentResult> results = estimator.runSeries(
                    figure,
                    MonteCarloEstimator.DEFAULT_ITERATIONS,
                    20260428L
            );
            printResults(results);
        } catch (RuntimeException exception) {
            LOGGER.log(Level.SEVERE, "Ошибка выполнения приложения", exception);
            System.err.println("Ошибка: " + exception.getMessage());
        }
    }

    private static GefFigure readGefFigure(Scanner scanner) {
        System.out.println("Введите координаты точек фигуры gef.");
        System.out.println("Формат ввода: x y, например: 0 1.3");
        System.out.println("Можно нажать Enter, чтобы использовать демонстрационные значения.");

        Point g = readPoint(scanner, "g", new Point(0.0, 1.3));
        Point e = readPoint(scanner, "e", new Point(4.0, 2.0));
        Point f = readPoint(scanner, "f", new Point(2.0, 0.0));
        Point o = readPoint(scanner, "o", new Point(4.0, 0.0));

        return new GefFigure(g, e, f, o);
    }

    private static Point readPoint(Scanner scanner, String name, Point defaultPoint) {
        while (true) {
            System.out.print(name + " " + defaultPoint + ": ");
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                return defaultPoint;
            }

            String normalized = line.replace(',', '.');
            String[] parts = normalized.split("\\s+");
            if (parts.length != 2) {
                System.out.println("Ошибка: нужно ввести два числа через пробел.");
                continue;
            }

            try {
                double x = Double.parseDouble(parts[0]);
                double y = Double.parseDouble(parts[1]);
                return new Point(x, y);
            } catch (NumberFormatException exception) {
                System.out.println("Ошибка: координаты должны быть числами.");
            }
        }
    }

    private static void configureUtf8Console() {
        try {
            System.setOut(new PrintStream(System.out, true, "UTF-8"));
            System.setErr(new PrintStream(System.err, true, "UTF-8"));
        } catch (UnsupportedEncodingException exception) {
            throw new IllegalStateException("UTF-8 не поддерживается", exception);
        }
    }

    private static void configureLogging() {
        Logger rootLogger = Logger.getLogger("");
        for (Handler handler : rootLogger.getHandlers()) {
            rootLogger.removeHandler(handler);
        }

        ConsoleHandler consoleHandler = new ConsoleHandler();
        consoleHandler.setLevel(Level.INFO);
        rootLogger.addHandler(consoleHandler);
        rootLogger.setLevel(Level.INFO);
    }

    private static void printComparisonExample(Figure figure) {
        int comparison = figure.compareTo(figure);
        System.out.println("Проверка сравнения площадей через Comparable: figure.compareTo(figure) = " + comparison);
    }

    private static void printResults(List<ExperimentResult> results) {
        System.out.println();
        System.out.println("Результаты метода Монте-Карло");
        System.out.printf("%12s | %12s | %16s | %16s | %14s | %12s%n",
                "N", "M", "S точная", "S Монте-Карло", "Ошибка, %", "Время, мс");
        System.out.println("-------------+--------------+------------------+------------------+----------------+-------------");

        for (ExperimentResult result : results) {
            System.out.printf("%12d | %12d | %16.6f | %16.6f | %14.6f | %12d%n",
                    result.getIterations(),
                    result.getPointsInside(),
                    result.getExactArea(),
                    result.getEstimatedArea(),
                    result.getRelativeErrorPercent(),
                    result.getDurationMillis());
        }
    }
}
