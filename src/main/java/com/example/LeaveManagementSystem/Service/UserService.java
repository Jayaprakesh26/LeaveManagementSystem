package com.example.LeaveManagementSystem.Service;

import com.example.LeaveManagementSystem.Controller.UserPrincipal;
import com.example.LeaveManagementSystem.Entity.Users;
import com.example.LeaveManagementSystem.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    UserRepo userRepo;

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users users = userRepo.getByName(username);
        if (users == null) {
            throw new UsernameNotFoundException("User name Entered not found");
        }
        else
            return new UserPrincipal(users);
    }

    public List<Users> EmpDetails() {
        return userRepo.findAll();
    }

    public String addEmp(Users user1) {
        user1.setPassword(encoder.encode(user1.getPassword()));
        userRepo.save(user1);
        return "Employee added successfully";
    }

    public String updateEmp(Users users2) {
        if (userRepo.existsById(users2.getId())) {
            users2.setPassword(encoder.encode(users2.getPassword()));
            userRepo.save(users2);
            return "Employee "+users2.getId()+" details updated";
        }
        else return "Employee "+users2.getId()+" details not found";
    }

    public String deleteEmp(long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return "Employee "+id+" details deleted";
        }
        else return "Employee "+id+" details not found";
    }

    public String updateProfile(Users users) {
            if (userRepo.existsById(users.getId())) {
                users.setPassword(encoder.encode(users.getPassword()));
                userRepo.save(users);
                return "ID NO: "+ users.getId()+ " Details updated";
            }
            else return "ID NO: "+ users.getId()+ " not found";
    }
}
