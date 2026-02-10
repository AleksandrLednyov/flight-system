package com.gridnine.testing;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class FlightFilterProcessor {

    private List<Flight> flights;

    public FlightFilterProcessor(List<Flight> flights) {
        this.flights = flights;
    }

    public List<Flight> getFlights() {
        return flights;
    }

    //    Фильтр, исключающий перелёты со временем вылета до текущего момента времени
    public FlightFilterProcessor excludeDeparturesBeforePresentTime() {
        flights = flights.stream()
                .filter(flight -> {
                    List<Segment> segments = flight.getSegments();
                    List<Segment> correctSegments = segments.stream()
                            .filter(segment ->
                                    LocalDateTime.now().isBefore(segment.getDepartureDate()))
                            .toList();
                    return segments.size() == correctSegments.size();
                })
                .toList();
        return this;
    }

    //    Фильтр, исключающий перелёты, в сегментах которых дата прилёта раньше даты вылета
    public FlightFilterProcessor excludeArrivalsBeforeDepartures() {
        flights = flights.stream()
                .filter(flight -> {
                    List<Segment> segments = flight.getSegments();
                    List<Segment> correctSegments = segments.stream()
                            .filter(segment ->
                                    segment.getDepartureDate().isBefore(segment.getArrivalDate())
                            )
                            .toList();
                    return segments.size() == correctSegments.size();
                })
                .toList();
        return this;
    }

    //    Фильтр, исключающий перелёты, в которых общее время, проведённое на земле, превышает заданное количество часов
    public FlightFilterProcessor excludeInterFlightTimeMoreThan(int hours) {
        flights = flights.stream()
                .filter(flight -> {
                    List<LocalDateTime> timeStamps = new ArrayList<>();
                    List<Long> groundHours = new ArrayList<>();

                    flight.getSegments().forEach(segment -> {
                        timeStamps.add(segment.getDepartureDate());
                        timeStamps.add(segment.getArrivalDate());
                    });

                    for (int i = 2; i < timeStamps.size(); i += 2) {
                        groundHours.add(ChronoUnit.HOURS.between(timeStamps.get(i - 1), timeStamps.get(i)));
                    }

                    int totalGroundHours = groundHours.stream().mapToInt(Long::intValue).sum();
                    return totalGroundHours <= hours;
                }).toList();
        return this;
    }
}
