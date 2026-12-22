package com.pomato.entity;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table( name ="users")
public class Users {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_id", nullable = false, updatable = false, unique = true)
    private UUID userId;
    @Column(name="first_name", nullable = false)
    private String firstName;
    @Column(name="last_name")
    private String lastName;
    @Column(name="email", nullable = false, unique = true)
    private String email;
    @Column(name="password", nullable = false)
    private String password;
    @Column (name="dob", nullable = false)
   private LocalDate DateOfBirth;
    @Column(name="phone_no", nullable = false, unique = true)
   private String phoneNo;
    //@Enumerated(EnumType.STRING)
    //@Column(name="role", nullable = false)
//    private UserRoles role;
//    @Column(name="enabled", nullable = false)
//    @Builder.Default
//    private Boolean enabled= true;
//    @Column(name="email_verified", nullable = false)
//    @Builder.Default
//    private Boolean emailVerified =false;
//



}
