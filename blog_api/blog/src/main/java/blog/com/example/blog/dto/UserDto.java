package blog.com.example.blog.dto;

//import blog.com.example.blog.entity.Role;
import blog.com.example.blog.entity.Role;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.*;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDto implements Serializable {

    private Long id;

    private String userName;
    private String password;
    private String email;

   @Enumerated(EnumType.STRING)
   private Role role;
}
