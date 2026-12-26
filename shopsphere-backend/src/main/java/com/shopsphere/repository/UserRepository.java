package com.shopsphere.repository;//tells this interface belong to repository package

import com.shopsphere.entity.User;//now repository know which entity it will manage
import org.springframework.data.jpa.repository.JpaRepository;/* this import the spring Data JPA interface
   that provide readymade database operations */

//here we using CRUD operation no need to write manually : spring JPA provide them
public interface UserRepository extends JpaRepository<User,Long>{/*it means UserRepository inherit
the methods declared by the repository layer*/


}
