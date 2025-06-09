package gruppeO.backend.benutzerverwaltung;



import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class CalculateRating {
    private final UserRepository userRepository;
    private final BewertungRepository bewertungRepository;

    public CalculateRating( UserRepository userRepository, BewertungRepository bewertungRepository) {
        this.userRepository = userRepository;
        this.bewertungRepository = bewertungRepository;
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

    public void addRating(long id, int Rating) {
      User user=userRepository.findById(id).get();
      Bewertung bewertung=new Bewertung();
      bewertung.setWert(Rating);
      if(user.getRole() == Role.CUSTOMER) {
          bewertung.setKunde(user);
      }
      else{
          bewertung.setFahrer(user);
      }
      this.bewertungRepository.save(bewertung);
      updateRating(id);


    }

    public void updateRating(long id){
        User user=userRepository.findById(id).get();
        List <Bewertung> userBewertung=new ArrayList<>();
        if(user.getRole() == Role.CUSTOMER) {
            userBewertung=bewertungRepository.findAllBykunde_Id(id);
        }
        else{
            userBewertung=bewertungRepository.findAllByfahrer_Id(id);
        }
        double sum=0;

        if(userBewertung.isEmpty()){
            user.setRating(0);
        }
        else {
            for (Bewertung bewertung : userBewertung) {
                sum += bewertung.getWert();
            }
            sum = sum / userBewertung.size();

            user.setRating(sum);
        }
        userRepository.save(user);
        System.out.println(sum);
    }

/*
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

*/
}

