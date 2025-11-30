package com.gridnine.testing;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Фильтр «Превышено время на земле» - Исключает перелёты, где общее время на земле превышает 2 часа
 */
public class GroundTimeExceedsFilter implements FlightFilter {

    private static final long MAX_GROUND_TIME_HOURS = 2;

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            List<Segment> segments = flight.getSegments();
            if (segments.size() <= 1) {
                result.add(flight);
                continue;
            }
            long totalGroundTime = 0;
            for (int i = 0; i < segments.size() - 1; i++) {
                Segment current = segments.get(i);
                Segment next = segments.get(i + 1);
                Duration groundTime = Duration.between(current.getArrivalDate(), next.getDepartureDate());
                if (!groundTime.isNegative()) {
                    totalGroundTime += groundTime.toHours();
                }
            }
            if (totalGroundTime <= MAX_GROUND_TIME_HOURS) {
                result.add(flight);
            }
        }
        return result;
    }

}
