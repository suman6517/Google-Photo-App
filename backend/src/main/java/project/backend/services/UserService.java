package project.backend.services;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import project.backend.dto.UserResponseDto;
import project.backend.entity.User;
import project.backend.exception.UnauthorizedException;
import project.backend.repository.UserRepository;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService
{
    private final UserRepository userRepository;


    public UserResponseDto getUserResponseByEmail(String email)
    {
        return toUserResponse(getByEmail(email));
    }

    public User getByEmail(String email)
    {
        return userRepository.findByEmail(email.toLowerCase())
                .orElseThrow(() -> new UnauthorizedException("User Not Found"));
    }

    public Optional<String> findByEmailById(UUID userId)
    {
        return userRepository.findById(userId).map(User::getEmail);
    }

    public boolean existById(UUID userId)
    {
        return userRepository.existsById(userId);
    }
    public UserResponseDto toUserResponse(User user) {
        return new UserResponseDto(user.getId(), user.getEmail(), user.getDisplayName());
    }
}
