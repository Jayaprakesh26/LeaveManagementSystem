package com.example.LeaveManagementSystem.Repository;

import com.example.LeaveManagementSystem.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users, Long> {
    Users getByName(String name);
}
