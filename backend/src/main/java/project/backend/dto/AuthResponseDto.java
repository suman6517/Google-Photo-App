package project.backend.dto;

public record AuthResponseDto(
        String accessToken,
        String refreshToken ,
        UserResponseDto userResponse
)
{

}
