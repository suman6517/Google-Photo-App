package project.backend.dto;

import java.util.UUID;

public record UserResponseDto (
        UUID userId,
        String email,
        String displayName
)
{

}
