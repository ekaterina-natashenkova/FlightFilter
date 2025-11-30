package com.gridnine.testing;

import java.util.ArrayList;
import java.util.List;

/**
 * Фильтр «Прибытие до вылета» - Исключает перелёты с сегментами, где дата прилёта раньше даты вылета
 */
public class ArrivalBeforeDepartureFilter implements FlightFilter {

    @Override
    public List<Flight> filter(List<Flight> flights) {
        List<Flight> result = new ArrayList<>();
        for (Flight flight : flights) {
            boolean isValid = true;
            for (Segment segment : flight.getSegments()) {
                if (segment.getArrivalDate().isBefore(segment.getDepartureDate())) {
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
