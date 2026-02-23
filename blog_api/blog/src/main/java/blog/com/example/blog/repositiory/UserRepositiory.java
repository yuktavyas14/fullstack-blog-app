package blog.com.example.blog.repositiory;

import blog.com.example.blog.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface UserRepositiory extends JpaRepository<User,Long> {
}
