package org.example.tp6spring.inter;

import org.example.tp6spring.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {


}
