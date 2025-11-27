package org.sawaklaudia.entities;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_credential")
@Entity
public class UserCredential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_credential_id")
    private Long id;

    @Column(name = "username")
    private String username;

    @Column(name = "password_hash")
    private String password_hash;

    @OneToOne(mappedBy = "userCredential", cascade = CascadeType.ALL)
    private Person person;

    @OneToOne(mappedBy = "userCredential", cascade = CascadeType.ALL)
    private AccountDetails accountDetails;
}
