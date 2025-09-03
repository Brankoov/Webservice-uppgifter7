package se.brankoov.WebService_Uppgifter_Lektion_7.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=100) private String firstName;
    @Column(nullable=false, length=100) private String lastName;
    @Column(nullable=false, unique=true, length=255) private String email;

    public Student() {}
    public Student(String f, String l, String e){ this.firstName=f; this.lastName=l; this.email=e; }

    public Long getId(){ return id; }
    public String getFirstName(){ return firstName; }
    public void setFirstName(String v){ this.firstName=v; }
    public String getLastName(){ return lastName; }
    public void setLastName(String v){ this.lastName=v; }
    public String getEmail(){ return email; }
    public void setEmail(String v){ this.email=v; }
}