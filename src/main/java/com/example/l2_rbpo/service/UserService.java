package com.example.l2_rbpo.service;

import com.example.l2_rbpo.dto.UserCreateRequest;
import com.example.l2_rbpo.dto.UserPatchRequest;
import com.example.l2_rbpo.entity.Team;
import com.example.l2_rbpo.entity.User;
import com.example.l2_rbpo.entity.UserRole;
import com.example.l2_rbpo.repository.TeamRepository;
import com.example.l2_rbpo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepository;
    private final TeamRepository teamRepository;
    private final PasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService(
            UserRepository userRepository,
            TeamRepository teamRepository
    ) {
        this.userRepository = userRepository;
        this.teamRepository = teamRepository;
    }

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User findById(Long id) {
        return getUser(id);
    }

    public User create(UserCreateRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Username is already taken"
            );
        }

        User user = new User();
        user.setUsername(request.username());
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setDisplayName(request.displayName());
        user.setRole(UserRole.USER);

        return userRepository.save(user);
    }

    public User update(Long id, UserPatchRequest request) {
        User user = getUser(id);

        if (request.username() != null) {
            if (!user.getUsername().equals(request.username())
                    && userRepository.existsByUsername(request.username())) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Username is already taken"
                );
            }
            user.setUsername(request.username());
        }

        if (request.password() != null) {
            user.setPasswordHash(passwordEncoder.encode(request.password()));
        }

        if (request.displayName() != null) {
            user.setDisplayName(request.displayName());
        }

        return userRepository.save(user);
    }

    public void delete(Long id) {
        User user = getUser(id);

        if (teamRepository.existsByCaptainId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Cannot delete a team captain. "
                            + "Assign another captain first"
            );
        }

        for (Team team : teamRepository.findByMembersId(id)) {
            team.getMembers().removeIf(member -> member.getId().equals(id));
        }

        userRepository.delete(user);
    }

    private User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));
    }
}