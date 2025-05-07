package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.User;

import java.util.List;

public class CalculateRating {

    public CalculateRating() {

    }

    public double calculateMeanRating(List<User> users) {
        if (users.size() > 0) {
            double sumOfRatings = 0;
            for (User user : users) {
               sumOfRatings += user.getRating();
            }
            return sumOfRatings / users.size();
        }
        return 0;
    }

    public double calculateRating(User user) {
        return user.getRating();
    }
}
