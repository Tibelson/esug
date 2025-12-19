package com.esug_attendance.esug.Auth.DTO;

import com.esug_attendance.esug.Entity.Role;

public class RegisterRequest {
    private String universityId;
    private String password;
    private Role role;

    public String getUniversityId() {
        return universityId;
    }

    public void setUniversityId(String universityId) {
        this.universityId = universityId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
