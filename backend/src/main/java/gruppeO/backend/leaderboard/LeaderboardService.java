package gruppeO.backend.leaderboard;

import gruppeO.backend.benutzerverwaltung.User;
import gruppeO.backend.benutzerverwaltung.UserDTO;
import gruppeO.backend.benutzerverwaltung.UserService;
import gruppeO.backend.benutzerverwaltung.UserRepository;
import gruppeO.backend.benutzerverwaltung.Role;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LeaderboardService {

    private final LeaderboardRepository leaderboardRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    public LeaderboardService(LeaderboardRepository leaderboardRepository, UserService userService, UserRepository userRepository) {
        this.leaderboardRepository = leaderboardRepository;
        this.userService = userService;
        this.userRepository = userRepository;
    }

    public List<LeaderboardDTO> getLeaderboard() {
        List<User> allUsers = userRepository.findAll();
        List<LeaderboardDTO> leaderboard = new ArrayList<>();

        for (User user : allUsers) {
            if (user.getRole() == Role.DRIVER) {
                UserDTO userDTO = userService.toDTO(user);
                LeaderboardDTO dto = new LeaderboardDTO(
                        userDTO,
                        user.getDistanceDriver(),
                        user.getRating(),
                        user.getTotalDriveTime(),
                        user.getTotalRides(),
                        user.getAccount().getBalance().doubleValue()
                );
                leaderboard.add(dto);
            }
        }
        return leaderboard;
    }
}