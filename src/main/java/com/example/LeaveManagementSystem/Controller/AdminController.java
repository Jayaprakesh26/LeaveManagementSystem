package com.example.LeaveManagementSystem.Controller;

import com.example.LeaveManagementSystem.Entity.LeaveRequests;
import com.example.LeaveManagementSystem.Entity.LeaveType;
import com.example.LeaveManagementSystem.Entity.Users;
import com.example.LeaveManagementSystem.Service.LeaveRequestService;
import com.example.LeaveManagementSystem.Service.LeaveService;
import com.example.LeaveManagementSystem.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    LeaveService leaveService;

    @Autowired
    UserService userService;

    @Autowired
    LeaveRequestService leaveRequestService;

    //Employee Page

    @GetMapping("/emp/EmpDetails")
    public List<Users> EmpDetails() {
        return userService.EmpDetails();
    }

    @PostMapping("/emp/AddEmp")
    public String addEmp(@RequestBody Users user1) {
        return userService.addEmp(user1);
    }

    @PutMapping("/emp/UpdateEmp")
    public String updateEmp(@RequestBody Users users2) {
        return userService.updateEmp(users2);
    }

    @DeleteMapping("/emp/DeleteEmp/{id}")
    public String deleteEmp(@PathVariable long id) {
        return userService.deleteEmp(id);
    }

    //Leave Type Page

    @GetMapping("/leave/leaveTypes")
    public List<LeaveType> leaveTypes() {
        return leaveService.getleaveTypes();
    }

    @PostMapping("/leave/AddLeaveType")
    public String addLeaveTypes(@RequestBody LeaveType leaveType) {
        leaveService.addLeaveTypes(leaveType);
        return "LeaveType Added Successfully";
    }

    @PutMapping("/leave/EditLeaveType")
    public String EditLeave(@RequestBody LeaveType leaveType) {
        return leaveService.EditLeave(leaveType);
    }

    @DeleteMapping("/leave/DeleteLeaveType/{id}")
    public String deleteLeave(@PathVariable long id) {
        return leaveService.deleteLeave(id);
    }

    //Leave Request page

    @GetMapping("/leaveRequest/AllRequest")
    public List<LeaveRequests> allRequest() {
        return leaveRequestService.allRequest();
    }

    @PutMapping("/leaveRequest/approve/{id}")
    public LeaveRequests approveRequest(@PathVariable long id) {
        return leaveRequestService.approveRequest(id);
    }

    @PutMapping("/leaveRequest/reject/{id}")
    public LeaveRequests rejectRequest(@PathVariable long id) {
        return leaveRequestService.rejectRequest(id);
    }

}
