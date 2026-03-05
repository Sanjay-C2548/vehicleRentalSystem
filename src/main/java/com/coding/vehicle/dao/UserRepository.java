package com.coding.vehicle.dao;

import com.coding.vehicle.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUserNameAndPhno(String userName,String phno);
    User findByUserNameAndPassword(String userName,String password);
    User findByUserId(int userId);
}
