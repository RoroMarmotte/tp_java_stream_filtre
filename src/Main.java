import exo.Partie1;
import exo.Partie2;
import exo.Partie3;
import exo.Partie4;

import factory.TripFactory;
import models.Trip;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // appeler les méthodes des exos ici
        // pour tester si ça marche bien, générer une liste de 10 éléments et afficher le résultat
        List<Trip> trips = TripFactory.generateTrips(100);

        Partie1 partie1 = new Partie1();
        Partie2 partie2 = new Partie2();
        Partie3 partie3 = new Partie3();
        Partie4 partie4 = new Partie4();

        System.out.println("nb total de trajet : " + trips.size());
        System.out.println("partie 1");
        System.out.println("trajet longs et chers : " + partie1.longAndExpensiveTrips(trips).size());
        System.out.println("bad trip : " + partie1.badTrips(trips).size());
        System.out.println("récents : " + partie1.recentTrips(trips).size());

        System.out.println("partie 2");
        System.out.println("nb trajets par ville : " + partie2.countByCity(trips));
        System.out.println("revenu par chauffeur : ");
        partie2.revenueByDriver(trips).forEach((driver, revenu) ->
                System.out.println(driver + " = " + String.format("%.2f", revenu))
        );
        System.out.println("durée moyenne par ville : ");
        partie2.avgDurationByCity(trips).forEach((ville, duree) ->
                System.out.println(ville + " = " + String.format("%.2f", duree))
        );

        System.out.println("partie 3");
        System.out.println("top 10 trajets les plus chers : ");
        partie3.top10ExpensiveTrips(trips).forEach(trip ->
                System.out.println("prix = " + String.format("%.2f", trip.price()) + " | note = " + String.format("%.2f",trip.rating()) + " | ville = " + trip.city())
        );
        partie3.bestTrip(trips).ifPresent(trip ->
                System.out.println("meilleur trajet : note = " + String.format("%.2f", trip.rating()) + " | prix = " + String.format("%.2f", trip.price()) + " | ville = " + trip.city())
        );

        System.out.println("partie 4");
        System.out.println("revenu total sequential : " + String.format("%.2f", partie4.totalRevenueSequential(trips)));
        System.out.println("revenu total parallel : " + String.format("%.2f", partie4.totalRevenueParallel(trips)));
        System.out.println("nb trajets par ville parallel : " + partie4.countByCityParallel(trips));
        System.out.println("trajets premium parallel : " + partie4.premiumTripsParallel(trips).size());
    }
}