package gruppeO.backend.registration;

import java.time.LocalDate;

import gruppeO.backend.benutzerverwaltung.Role;

public record RegisterUserDto(

		String username,
		String email,
		String password, 
		String firstName,
		String lastName,
		// LocalDate birthDate,
		String birthDate,
		String profilePictureFile,
		String userRole) {	
}
