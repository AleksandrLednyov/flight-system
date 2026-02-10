package com.gridnine.testing;

import org.junit.Assert;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FlightFilterProcessorTest {

    @Test
    public void excludeDeparturesBeforePresentTimeTest() {
        // given
        List<Flight> testSet = getTestSet();
        FlightFilterProcessor processor = new FlightFilterProcessor(testSet);
        // when-then
        Assert.assertEquals(
                        "[[2026-02-13T11:54|2026-02-13T13:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T14:54|2026-02-13T16:54], [2026-02-13T11:54|2026-02-13T05:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T16:54|2026-02-13T17:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T14:54|2026-02-13T15:54] [2026-02-13T17:54|2026-02-13T18:54]]",
                processor.excludeDeparturesBeforePresentTime().getFlights().toString()
        );
    }

    @Test
    public void excludeArrivalsBeforeDeparturesTest() {
        // given
        List<Flight> testSet = getTestSet();
        FlightFilterProcessor processor = new FlightFilterProcessor(testSet);
        // when-then
        Assert.assertEquals(
                "[[2026-02-13T11:54|2026-02-13T13:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T14:54|2026-02-13T16:54], [2026-02-07T11:54|2026-02-13T11:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T16:54|2026-02-13T17:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T14:54|2026-02-13T15:54] [2026-02-13T17:54|2026-02-13T18:54]]",
                processor.excludeArrivalsBeforeDepartures().getFlights().toString()
        );
    }

    @Test
    public void excludeInterFlightTimeMoreThan() {
        // given
        List<Flight> testSet = getTestSet();
        FlightFilterProcessor processor = new FlightFilterProcessor(testSet);
        // when-then
        Assert.assertEquals(
                "[[2026-02-13T11:54|2026-02-13T13:54], [2026-02-13T11:54|2026-02-13T13:54] [2026-02-13T14:54|2026-02-13T16:54], [2026-02-07T11:54|2026-02-13T11:54], [2026-02-13T11:54|2026-02-13T05:54]]",
                processor.excludeInterFlightTimeMoreThan(2).getFlights().toString()
        );
    }

    private List<Flight> getTestSet() {
        LocalDateTime threeDaysFromNow = LocalDateTime.now().plusDays(3);
        return Arrays.asList(
                //A normal flight with two hour duration
                createFlight(LocalDateTime.of(2026, 2, 13, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 13, 54)),
                //A normal multi segment flight
                createFlight(LocalDateTime.of(2026, 2, 13, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 13, 54),
                        LocalDateTime.of(2026, 2, 13, 14, 54),
                        LocalDateTime.of(2026, 2, 13, 16, 54)),
                //A flight departing in the past
                createFlight(LocalDateTime.of(2026, 2, 7, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 11, 54)),
                //A flight that departs before it arrives
                createFlight(LocalDateTime.of(2026, 2, 13, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 5, 54)),
                //A flight with more than two hours ground time
                createFlight(LocalDateTime.of(2026, 2, 13, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 13, 54),
                        LocalDateTime.of(2026, 2, 13, 16, 54),
                        LocalDateTime.of(2026, 2, 13, 17, 54)),
                //Another flight with more than two hours ground time
                createFlight(LocalDateTime.of(2026, 2, 13, 11, 54),
                        LocalDateTime.of(2026, 2, 13, 13, 54),
                        LocalDateTime.of(2026, 2, 13, 14, 54),
                        LocalDateTime.of(2026, 2, 13, 15, 54),
                        LocalDateTime.of(2026, 2, 13, 17, 54),
                        LocalDateTime.of(2026, 2, 13, 18, 54)));
    }

    private Flight createFlight(final LocalDateTime... dates) {
        if ((dates.length % 2) != 0) {
            throw new IllegalArgumentException(
                    "you must pass an even number of dates");
        }
        List<Segment> segments = new ArrayList<>(dates.length / 2);
        for (int i = 0; i < (dates.length - 1); i += 2) {
            segments.add(new Segment(dates[i], dates[i + 1]));
        }
        return new Flight(segments);
    }
}
