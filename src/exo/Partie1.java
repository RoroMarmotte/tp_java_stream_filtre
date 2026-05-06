package exo;

import models.Trip;
import java.time.LocalDate;
import java.util.List;
import java.util.function.Predicate;

public class Partie1 {

    private final Predicate<Trip> isLongAndExpensive =
            trip -> trip.distanceKm() > 10 && trip.price() > 20;

    private final Predicate<Trip> isBadTrip =
            trip -> trip.rating() < 3;

    private final Predicate<Trip> isRecentTrip =
            trip -> {
                LocalDate tripDate = trip.startTime().toLocalDate();
                LocalDate today = LocalDate.now();
                LocalDate yesterday = today.minusDays(1);

                return tripDate.isEqual(today) || tripDate.isEqual(yesterday);
            };

    public List longAndExpensiveTrips(List trips) {
        // distance > 10km et prix > 20€
        return (List) trips.stream()
                .map(trip -> (Trip) trip)
                .filter(isLongAndExpensive)
                .toList();
    }

    public List badTrips(List trips) {
        return (List) trips.stream()
                .map(trip -> (Trip) trip)
                .filter(isBadTrip)
                .toList();

    }

    public List recentTrips(List trips) {
        // aujourd’hui ou hier
        return (List) trips.stream()
                .map(trip -> (Trip) trip)
                .filter(isRecentTrip)
                .toList();
    }
}