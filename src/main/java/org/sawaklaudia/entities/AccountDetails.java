package org.sawaklaudia.entities;

import jakarta.persistence.*;
import lombok.*;
import org.sawaklaudia.springsecurity.Role;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "account_details")
@Entity
public class AccountDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_details_id")
    private Long id;
    @Column(name = "role")
    private Enum<Role> role;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_credential_id")
    private UserCredential userCredential;
}
