package gruppeO.backend.benutzerverwaltung;

import java.util.ArrayList;
import java.util.List;

public class CalculateRating {

    public CalculateRating() {

    }

    public List<Integer> getAllRatingsPerPerson(User user) {
        List<Integer> ratingsPerPerson = new ArrayList<>();
        for (Bewertung bewertung : user.getBewertungen()) {
            ratingsPerPerson.add(bewertung.getWert());
        }
        return ratingsPerPerson;
    }

    public List<Integer> getCustomerRatings(User user) {
        List<Integer> ratingsPerCustomer = new ArrayList<>();
        for (Bewertung bewertung : user.getBewertungen()) {
            if (user.getRole() == Role.CUSTOMER) {
                ratingsPerCustomer.add(bewertung.getWert());
            }
        }
        return ratingsPerCustomer;
    }

    public List<Integer> getDriverRatings(User user) {
        List<Integer> ratingsPerDriver = new ArrayList<>();
        for (Bewertung bewertung : user.getBewertungen()) {
            if (user.getRole() == Role.DRIVER) {
                ratingsPerDriver.add(bewertung.getWert());
            }
        }
        return ratingsPerDriver;
    }

    public double calculateMeanRating(User user, Role role) {
        if (user.getRole() != role) {
            return 0;
        }

        List<Bewertung> bewertungen = user.getBewertungen();
        if (bewertungen.isEmpty()) {
            return 0;
        }

        double sum = 0;

        for (Bewertung bewertung : bewertungen) {
            sum += bewertung.getWert();
        }
        return sum / bewertungen.size();
    }

    public double calculateCustomerRatings(User user) {
        return calculateMeanRating(user, Role.CUSTOMER);
    }

    public double calculateMeanRatingDriver(User user) {
        return calculateMeanRating(user, Role.DRIVER);
    }


}
