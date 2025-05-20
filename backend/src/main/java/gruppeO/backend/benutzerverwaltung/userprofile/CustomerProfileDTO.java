package gruppeO.backend.benutzerverwaltung.userprofile;

import gruppeO.backend.benutzerverwaltung.UserDTO;


//DTO, Data Transfer Objects: Zur datenübergabe zwischen Schichten
public class CustomerProfileDTO extends UserDTO {

    //Konstruktor
    public CustomerProfileDTO(Customer customer) {
        super(customer); //Ruft Konstruktor der Elternkasse auf, also von UserDto
    }

}
