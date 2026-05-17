package kbtu.kz.user_service.dto;

public record AddRoleRequest(
        String email,
        String role,
        String username
) {
}
