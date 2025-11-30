package com.gridnine.testing;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Фильтр «Вылет до настоящего момента» - Исключает перелёты с вылетом до текущего момента времени
 */
public class DepartureBeforeNowFilter implements FlightFilter {

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        for (Flight flight : flights) {
            boolean isValid = true;
            for (Segment segment : flight.getSegments()) {
                if (segment.getDepartureDate().isBefore(now)) {
                    isValid = false;
                    break;
                }
            }
            if (isValid) {
                result.add(flight);
            }
        }
        return result;
    }

}
