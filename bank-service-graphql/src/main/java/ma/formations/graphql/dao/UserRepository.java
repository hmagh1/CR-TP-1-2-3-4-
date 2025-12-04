package ma.formations.graphql.dao;

import ma.formations.graphql.service.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
