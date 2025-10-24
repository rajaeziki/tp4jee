package org.example.tp4jee.Repository; // note lowercase

import org.example.tp4jee.entities.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends CrudRepository<User, Long> {
}
