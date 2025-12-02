package models;

import java.time.LocalDate;

public class Teacher {
    private int id;
    private String lastName;
    private String firstName;
    private LocalDate birthDate;
    private String email;
    private String phone;
    private String specialty;

    public Teacher(int id, String lastName, String firstName, LocalDate birthDate,
                   String email, String phone, String specialty) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.email = email;
        this.phone = phone;
        this.specialty = specialty;
    }

    public int getId() { return id; }
    public String getSpecialty() { return specialty; }
}

