package com.example.LeaveManagementSystem;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHasher {
    public static void main(String[] args) {
        //$2a$12$aqqDCIzvdZrefKynwQJs3.ddgTsGBpmLzoZVRgy5bImdwBT6EC9JG
        String pwd = "1111";
        BCryptPasswordEncoder encoder =  new BCryptPasswordEncoder(12);
        String p1 = encoder.encode(pwd);
        System.out.println(p1);
    }
}
