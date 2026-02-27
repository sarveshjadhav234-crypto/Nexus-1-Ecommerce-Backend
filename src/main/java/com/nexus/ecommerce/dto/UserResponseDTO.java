package com.nexus.ecommerce.dto;

import java.util.Set;

import lombok.Data;

@Data
public class UserResponseDTO {
	private Long id;
    private String username;
    private String email;
    private Set<String> roles;
}
