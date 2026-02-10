package com.gridnine.testing;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Flight> flights = FlightBuilder.createFlights();
        System.out.println("Тестовые данные");
        System.out.println(flights);

        System.out.println("1. вылет до текущего момента времени");
        FlightFilterProcessor processor1 = new FlightFilterProcessor(FlightBuilder.createFlights());
        processor1.excludeDeparturesBeforePresentTime();
        System.out.println(processor1.getFlights());

        System.out.println("2. имеются сегменты с датой прилёта раньше даты вылета");
        FlightFilterProcessor processor2 = new FlightFilterProcessor(FlightBuilder.createFlights());
        processor2.excludeArrivalsBeforeDepartures();
        System.out.println(processor2.getFlights());

        System.out.println("3. общее время, проведённое на земле превышает два часа");
        FlightFilterProcessor processor3 = new FlightFilterProcessor(FlightBuilder.createFlights());
        processor3.excludeInterFlightTimeMoreThan(2);
        System.out.println(processor3.getFlights());

        System.out.println("Комбинация трёх фильтров");
        FlightFilterProcessor processor4 = new FlightFilterProcessor(FlightBuilder.createFlights());

        processor4.excludeDeparturesBeforePresentTime()
                .excludeArrivalsBeforeDepartures()
                .excludeInterFlightTimeMoreThan(2);

        System.out.println(processor4.getFlights());
    }
}
