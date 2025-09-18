package com.example.LeaveManagementSystem.Service;
import com.example.LeaveManagementSystem.Entity.LeaveRequestDTO;
import com.example.LeaveManagementSystem.Entity.LeaveRequests;
import com.example.LeaveManagementSystem.Entity.LeaveStatus;
import com.example.LeaveManagementSystem.Repository.LeaveReqRepo;
import com.example.LeaveManagementSystem.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveRequestService {

    @Autowired
    LeaveReqRepo leaveReqRepo;

    @Autowired
    UserRepo userRepo;



    public List<LeaveRequests> allRequest() {
        return leaveReqRepo.findAll();
    }

    public LeaveRequests approveRequest(long id) {
        LeaveRequests leaveRequests = leaveReqRepo.findById(id).orElseThrow(() -> new RuntimeException("Leave request with ID " + id + " not found."));
        if (leaveRequests.getStatus() != LeaveStatus.PENDING) {
                throw new RuntimeException("Cannot approve a leave request that is not in PENDING status.");
        }
         leaveRequests.setStatus(LeaveStatus.APPROVED);
        return leaveReqRepo.save(leaveRequests);
   }

 public LeaveRequests rejectRequest(long id) {
       LeaveRequests leaveRequests1 = leaveReqRepo.findById(id).orElseThrow(() -> new RuntimeException("Leave request with ID " + id + " not found."));
        if (leaveRequests1.getStatus() != LeaveStatus.PENDING) {
            throw new RuntimeException("Cannot reject a leave request that is not in PENDING status.");
        }
        leaveRequests1.setStatus(LeaveStatus.REJECTED);
       return leaveReqRepo.save(leaveRequests1);
   }

    public ResponseEntity<?> viewExistLeave() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        List<LeaveRequests> leaves = leaveReqRepo.findByEmployeeName(username);

        if (leaves.isEmpty()) {
            return ResponseEntity.ok("You have not applied leave");
        }
        return ResponseEntity.ok(leaves);
    }


    public ResponseEntity<?> editLeave(long id, String username, LeaveRequestDTO updateLeave) {
        Optional<LeaveRequests> optionalLeave = leaveReqRepo.findById(id);
        if(optionalLeave.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("You have not applied any leave");
        }

        LeaveRequests leave = optionalLeave.get();

        if (!leave.getEmployeeName().equals(username)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You cannot edit someone else's leave request");
        }

        if (!leave.getStatus().equals(LeaveStatus.PENDING)) {
            return ResponseEntity.badRequest().body("Leave request cannot be edited as it is already "+ leave.getStatus());
        }

        leave.setLeaveType(updateLeave.getLeaveType());
        leave.setStartDate(updateLeave.getStartDate());
        leave.setEndDate(updateLeave.getEndDate());
        leave.setReason(updateLeave.getReason());

        leaveReqRepo.save(leave);
        return ResponseEntity.ok("Leave request updated successfully");
    }

    public ResponseEntity<?> deleteLeave(long id, String username) {
        Optional<LeaveRequests> optionalLeaveRequests = leaveReqRepo.findById(id);

        if (optionalLeaveRequests.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("You have not applied any leave");
        }

        LeaveRequests requests = optionalLeaveRequests.get();

        if (requests.getStatus().equals(LeaveStatus.APPROVED) || requests.getStatus().equals(LeaveStatus.REJECTED)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Leave request cannot be edited as it is already "+ requests.getStatus());
        }

        if (!requests.getEmployeeName().equals(username)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("You cannot edit someone else's leave request");
        }

        leaveReqRepo.delete(requests);
        return ResponseEntity.ok("Your Leave Request Deleted");

    }

    public ResponseEntity<String> applyLeave(LeaveRequestDTO leaveRequestDTO, String username) {
        LeaveRequests leave = new LeaveRequests();

        leave.setEmployeeName(username);
        leave.setLeaveType(leaveRequestDTO.getLeaveType());
        leave.setStartDate(leaveRequestDTO.getStartDate());
        leave.setEndDate(leaveRequestDTO.getEndDate());
        leave.setReason(leaveRequestDTO.getReason());
        leave.setStatus(LeaveStatus.PENDING);

        leaveReqRepo.save(leave);

        return ResponseEntity.ok("Leave applied successfully for "+ username);
    }
}
