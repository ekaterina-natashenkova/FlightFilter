package com.gridnine.testing;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        // Получаем тестовые данные
        List<Flight> flights = FlightBuilder.createFlights();

        System.out.println("=== ИСХОДНЫЙ СПИСОК ПЕРЕЛЁТОВ ===");
        printFlights(flights);

        // Создаём фильтры
        FlightFilter departureFilter = new DepartureBeforeNowFilter();
        FlightFilter arrivalFilter = new ArrivalBeforeDepartureFilter();
        FlightFilter groundTimeFilter = new GroundTimeExceedsFilter();

        // Применяем фильтры
        System.out.println("\n=== ФИЛЬТР 1: Без вылетов в прошлом ===");
        List<Flight> filtered1 = departureFilter.filter(flights);
        printFlights(filtered1);

        System.out.println("\n=== ФИЛЬТР 2: Без прилёта до вылета ===");
        List<Flight> filtered2 = arrivalFilter.filter(flights);
        printFlights(filtered2);

        System.out.println("\n=== ФИЛЬТР 3: Без долгих ожиданий (>2 часов) ===");
        List<Flight> filtered3 = groundTimeFilter.filter(flights);
        printFlights(filtered3);
    }

    private static void printFlights(List<Flight> flights) {
        if (flights.isEmpty()) {
            System.out.println("Нет перелётов");
            return;
        }

        for (int i = 0; i < flights.size(); i++) {
            System.out.println((i + 1) + ". " + flights.get(i));
        }
        System.out.println("Всего: " + flights.size() + " перелёт(ов)");
    }

}