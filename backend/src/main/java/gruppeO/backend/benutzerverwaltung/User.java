package gruppeO.backend.benutzerverwaltung;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;

	private String userName;

	private String firstName;

	private String lastName;

	private String emailAdress;

	public void setUserName(String name) {
		this.userName = name;
	}
}
