package com.example.LeaveManagementSystem.Repository;

import com.example.LeaveManagementSystem.Entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LeaveRepo extends JpaRepository<LeaveType, Long> {

}
