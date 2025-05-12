package gruppeO.backend.registration;


import gruppeO.backend.benutzerverwaltung.Role;

public record RegisterUserDto(

		String username,
		String email,
		String password, 
		String firstName,
		String lastName,
		String birthDate,
		String profilePictureFile,
		String userRole) {	
}
