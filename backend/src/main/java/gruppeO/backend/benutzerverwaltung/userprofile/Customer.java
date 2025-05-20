package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.User;
import jakarta.persistence.Entity;

//Vererbung: Mit User über Fremdschlüssel verbunden
@Entity
public class Customer extends User {

    public Customer() {}

}
