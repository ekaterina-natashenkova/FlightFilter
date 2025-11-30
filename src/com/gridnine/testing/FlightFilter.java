package com.gridnine.testing;

import java.util.List;

/**
 * Интерфейс для фильтрации перелётов.
 * Каждое правило фильтрации реализует этот интерфейс.
 */
public interface FlightFilter {

    List<Flight> filter(List<Flight> flights);

}
