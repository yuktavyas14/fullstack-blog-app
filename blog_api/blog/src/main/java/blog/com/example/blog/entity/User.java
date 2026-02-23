package blog.com.example.blog.entity;


import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name="user")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String password;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;


}

