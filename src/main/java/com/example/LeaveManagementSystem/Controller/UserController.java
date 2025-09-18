package com.example.LeaveManagementSystem.Controller;

import com.example.LeaveManagementSystem.Entity.LeaveRequestDTO;
import com.example.LeaveManagementSystem.Entity.Users;
import com.example.LeaveManagementSystem.Service.LeaveRequestService;
import com.example.LeaveManagementSystem.Service.LeaveService;
import com.example.LeaveManagementSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@PreAuthorize("hasRole('EMPLOYEE')")
@RestController
@RequestMapping("/employee")
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    LeaveService leaveService;

    @Autowired
    LeaveRequestService leaveRequestService;

    @GetMapping("/login")
    public ResponseEntity<String> getLogin() {
        return leaveService.login();
    }

    @PostMapping("/updateProfile")
    public String updateProfile(@RequestBody Users users) {
        return userService.updateProfile(users);
    }

    @PostMapping("/applyLeave")
    public ResponseEntity<String> applyLeave(@RequestBody LeaveRequestDTO leaveRequestDTO) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
       return leaveRequestService.applyLeave(leaveRequestDTO, username);
    }

    @GetMapping("/viewExistLeave")
    public ResponseEntity<?> viewExistLeave() {
        return leaveRequestService.viewExistLeave();
    }

    @PutMapping("/editLeave/{id}")
        public ResponseEntity<?> editLeave(@PathVariable long id, @RequestBody LeaveRequestDTO updateLeave) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return leaveRequestService.editLeave(id, username, updateLeave);
    }

    @DeleteMapping("/deleteLeave/{id}")
    public ResponseEntity<?> deleteLeave(@PathVariable long id) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return leaveRequestService.deleteLeave(id, username);
    }


}
