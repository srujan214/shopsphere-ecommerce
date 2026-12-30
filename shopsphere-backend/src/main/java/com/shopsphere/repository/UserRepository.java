package com.shopsphere.repository;//tells this interface belong to repository package

import com.shopsphere.entity.User;//now repository know which entity it will manage
import org.springframework.data.jpa.repository.JpaRepository;/* this import the spring Data JPA interface
   that provide readymade database operations */
import java.util.Optional;

//here we using CRUD operation no need to write manually : spring JPA provide them
public interface UserRepository extends JpaRepository<User,Long>{/*it means UserRepository inherit
the methods declared by the repository layer*/

 boolean existsByEmail(String email);//boolean retuern true or false
    //existByEmail : spring data JPA understand this method name and generate the database query
    //string email : receives the email to check
    //existsByEmail is derived query method provide by spring JPA

 //used during login to retrieve the actual user object
 Optional<User> findByEmail(String email);
}
