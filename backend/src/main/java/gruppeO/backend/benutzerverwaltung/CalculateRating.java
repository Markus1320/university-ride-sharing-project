package gruppeO.backend.benutzerverwaltung;



import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CalculateRating {
    private final UserRepository userRepository;
    private final BewertungRepository bewertungRepository;

    public CalculateRating( UserRepository userRepository, BewertungRepository bewertungRepository) {
        this.userRepository = userRepository;
        this.bewertungRepository = bewertungRepository;
    }



    public void addRating(long id, int Rating) {
      Optional<User> userR=userRepository.findById(id);
      if(userR.isPresent()) {
          User user=userR.get();

          Bewertung bewertung = new Bewertung();
          bewertung.setWert(Rating);
          if (user.getRole() == Role.CUSTOMER) {
              bewertung.setKunde(user);
          } else {
              bewertung.setFahrer(user);
          }
          this.bewertungRepository.save(bewertung);
          updateRating(id);
      }else {
          throw new IllegalArgumentException("User konnnte nicht gefunden werden.");
      }
    }

    public void updateRating(long id){
        User user=userRepository.findById(id).get();
        List <Bewertung> userBewertung;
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

}

