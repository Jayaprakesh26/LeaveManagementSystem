package com.example.LeaveManagementSystem.Service;

import com.example.LeaveManagementSystem.Entity.*;
import com.example.LeaveManagementSystem.Repository.LeaveRepo;
import com.example.LeaveManagementSystem.Repository.LeaveReqRepo;
import com.example.LeaveManagementSystem.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {

    @Autowired
    LeaveRepo leaveRepo;

    @Autowired
    UserRepo userRepo;

    @Autowired
    LeaveReqRepo leaveReqRepo;

    public ResponseEntity<String> login() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return ResponseEntity.ok("Welcome, " + username + "! You have successfully logged in.");
    }

    public void addLeaveTypes(LeaveType leaveType) {
        leaveRepo.save(leaveType);
    }


    public List<LeaveType> getleaveTypes() {
        return leaveRepo.findAll();
    }

    public String EditLeave(LeaveType leaveType) {
        if (leaveRepo.existsById(leaveType.getId())) {
            leaveRepo.save(leaveType);
            return leaveType.getName()+" updated";
        }
        else return leaveType.getName()+" not found";
    }

    public String deleteLeave(long id) {
        if (leaveRepo.existsById(id)) {
            leaveRepo.deleteById(id);
            return "No "+id+" Leave ID deleted";
        }
        else return "No: "+id+" Leave ID not found";
    }

}
