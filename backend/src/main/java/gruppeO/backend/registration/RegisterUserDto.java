package gruppeO.backend.registration;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterUserDto(
		
		@NotBlank(message="Der Username darf nicht leer sein!")
		@Size(min=3, max=12, message="Der Username muss zwischen 3 und 12 Zeichen lang sein!")
		@Pattern(regexp="^[A-Za-z0-9]+$", message="Bitte benutze nur Buchstaben oder Zahlen für den Username!")
		String username,

		@Email(message="Keine gültige E-Mail-Adresse")
		@NotNull(message="Bitte gib eine E-Mail-Adresse an!")
		String email,

		@NotNull(message="Das Passwort darf nicht leer sein!")
		@Size(min=6, message="Das Passwort soll aus mindestens 6 Zeichen bestehen!")
		String password, 
		
		@NotBlank(message="Bitte geben Sie einen Vornamen an!")
		@Size(max=120, message="Der Voranme ist zu lang!")
		String firstName,

		@NotBlank(message="Bitte geben Sie einen Nachnamen an!")
		@Size(max=120, message="Der Nachname ist zu lang!")
		String lastName,

		@NotNull(message="Bitte gib ein Geburtsdatum an!")
		String birthDate,

		@Size(max=2_000_000_000, message="Die Dateigröße des Profilbildes ist zu groß!")
		String profilePictureFile,
		
		@NotBlank(message="Keine Rolle angegeben!")
		String userRole,

		String carClass) {	
}
