package com.bikeshowroom.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String username;
    private String role;

    // Explicit default constructor for Lombok fallback
    public JwtResponse() {}

    // Explicit setters for Lombok fallback
    public void setToken(String token) { this.token = token; }
    public void setUsername(String username) { this.username = username; }
    public void setRole(String role) { this.role = role; }
}
