package com.example.LeaveManagementSystem.Repository;

import com.example.LeaveManagementSystem.Entity.LeaveRequests;
import com.example.LeaveManagementSystem.Entity.LeaveStatus;
import com.example.LeaveManagementSystem.Entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveReqRepo extends JpaRepository<LeaveRequests, Long> {
    List<LeaveRequests> findByEmployeeName(String employeeName);
}
