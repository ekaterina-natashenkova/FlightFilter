package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Тестирование без подключения зависимости для использования JUnit
 * в методах "private static boolean ...()" подготавливаем тестовые значения для проверки фильтров
 * в конструкции if-else проверяем что результат соответствует ожиданиям - логическая переменная принимает значение true
 */

public class FlightFilterTest {

    public static void main(String[] args) {

        boolean allTestsPassed = true;

        // Тест 1: Фильтр вылетов до текущего времени
        if (!testDepartureFilter()) {
            System.out.println("ТЕСТ 1 НЕ ПРОЙДЕН: DepartureBeforeNowFilter");
            allTestsPassed = false;
        } else {
            System.out.println("ТЕСТ 1 ПРОЙДЕН: DepartureBeforeNowFilter");
        }

        // Тест 2: Фильтр прилёта до вылета
        if (!testArrivalFilter()) {
            System.out.println("ТЕСТ 2 НЕ ПРОЙДЕН: ArrivalBeforeDepartureFilter");
            allTestsPassed = false;
        } else {
            System.out.println("ТЕСТ 2 ПРОЙДЕН: ArrivalBeforeDepartureFilter");
        }

        // Тест 3: Фильтр времени на земле
        if (!testGroundTimeFilter()) {
            System.out.println("ТЕСТ 3 НЕ ПРОЙДЕН: GroundTimeExceedsFilter");
            allTestsPassed = false;
        } else {
            System.out.println("ТЕСТ 3 ПРОЙДЕН: GroundTimeExceedsFilter");
        }

        System.out.println("\nРЕЗУЛЬТАТ ТЕСТИРОВАНИЯ:");
        if (allTestsPassed) {
            System.out.println("ВСЕ ТЕСТЫ ПРОЙДЕНЫ!");
        } else {
            System.out.println("НЕКОТОРЫЕ ТЕСТЫ НЕ ПРОЙДЕНЫ");
        }
    }

    private static boolean testDepartureFilter() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime past = now.minusHours(1);

        // Создаем тестовые перелёты
        Flight pastFlight = new Flight(List.of(new Segment(past, now.plusHours(2))));
        Flight futureFlight = new Flight(List.of(new Segment(now.plusHours(1), now.plusHours(3))));

        List<Flight> flights = List.of(pastFlight, futureFlight);

        DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();
        List<Flight> result = filter.filter(flights);

        // Должен остаться только futureFlight
        return result.size() == 1 && result.contains(futureFlight);
    }

    private static boolean testArrivalFilter() {
        LocalDateTime now = LocalDateTime.now();

        Flight normalFlight = new Flight(List.of(new Segment(now, now.plusHours(2))));
        Flight invalidFlight = new Flight(List.of(new Segment(now, now.minusHours(1)))); // прилёт до вылета

        List<Flight> flights = List.of(normalFlight, invalidFlight);

        ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();
        List<Flight> result = filter.filter(flights);

        return result.size() == 1 && result.contains(normalFlight);
    }

    private static boolean testGroundTimeFilter() {
        LocalDateTime now = LocalDateTime.now();

        // Перелёт с 1 часом на земле (должен пройти)
        Flight shortWait = new Flight(List.of(
                new Segment(now, now.plusHours(1)),
                new Segment(now.plusHours(2), now.plusHours(3)) // 1 час ожидания
        ));

        // Перелёт с 3 часами на земле (должен быть отфильтрован)
        Flight longWait = new Flight(List.of(
                new Segment(now, now.plusHours(1)),
                new Segment(now.plusHours(4), now.plusHours(5)) // 3 часа ожидания
        ));

        List<Flight> flights = List.of(shortWait, longWait);

        GroundTimeExceedsFilter filter = new GroundTimeExceedsFilter();
        List<Flight> result = filter.filter(flights);

        return result.size() == 1 && result.contains(shortWait);
    }

}
